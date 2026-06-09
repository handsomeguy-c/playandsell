# 增玩法服务平台业务流程

增玩法服务平台围绕用户增长活动构建抽奖、额度、库存、返利、积分和异步发奖链路。当前分支已经将多模块分层整理为 `big-market-app` 下的单体 Spring Boot MVC 应用，便于本地调试和整体理解业务链路。

## 包结构

- `controller`：HTTP 接口入口，承接活动、抽奖、签到、积分兑换等请求。
- `service`：按业务能力组织活动、策略、奖品、返利、积分和任务补偿流程。
- `service.strategy.rule`：抽奖责任链和规则树，负责黑名单、权重、库存、次数解锁等规则判断。
- `mapper`：MyBatis 数据访问接口。
- `model.dto`：HTTP 请求和响应对象。
- `model.entity`、`model.vo`、`model.aggregate`、`model.event`、`model.po`：业务实体、值对象、事务聚合、MQ 事件和数据库对象。
- `listener` 和 `job`：RabbitMQ 消费者与定时补偿任务。
- `common`：通用响应、异常、常量、Redis 封装和 MQ 发布组件。

## 抽奖链路

1. `RaffleActivityController.draw` 校验 `userId` 和 `activityId`。
2. `RaffleActivityPartakeService` 检查活动状态、有效期、用户总/月/日额度，并创建用户抽奖订单。
3. `DefaultRaffleStrategy.performRaffle` 执行策略责任链。
4. 默认随机奖品继续进入规则树，处理次数解锁、奖品库存和兜底奖品。
5. `AwardService.saveUserAwardRecord` 在一个事务内写入中奖记录、本地 MQ 任务，并将抽奖订单标记为已使用。
6. 事务提交后发布发奖消息；如果发送失败，记录在 `task` 中由补偿任务重试。

## 策略与活动装配

1. `RaffleStrategyController.strategyArmory` 将策略奖品、规则模型和概率查找表加载到 Redis。
2. `RaffleActivityController.armory` 加载活动 SKU 数据，并装配活动关联的抽奖策略。
3. Redis key 前缀集中定义在 `Constants.RedisKey` 中。

## 库存扣减

- 奖品库存通过 Redis 原子计数和库存槽位 key 做预扣，再把库存变更写入 Redisson 延迟队列，由 `UpdateAwardStockJob` 同步数据库。
- 活动 SKU 库存也采用 Redis 优先扣减，再由 `UpdateActivitySkuStockJob` 异步同步数据库。
- 当活动 SKU 库存扣到 0 时，发送 `ActivitySkuStockZeroMessageEvent`，由 `ActivitySkuStockZeroCustomer` 将数据库库存清零。

## 返利与积分兑换

- 签到返利从 `RaffleActivityController.calendarSignRebate` 进入，创建返利订单并发布 `send_rebate`。
- `RebateMessageCustomer` 根据返利类型生成活动 SKU 充值订单或积分交易订单。
- 积分兑换从 `RaffleActivityController.creditPayExchangeSku` 进入，先创建未支付活动订单，再创建积分交易订单，最后由 `CreditAdjustSuccessCustomer` 完成发货。

## 发奖与任务补偿

- `SendAwardCustomer` 消费 `send_award` 消息，并委托 `AwardService.distributeAward` 执行发奖。
- 当前已实现的发奖策略是通过 `UserCreditRandomAward` 发放积分奖品。
- `SendMessageTaskJob` 每 5 秒扫描未发送或发送失败的本地任务，并重新发布消息，保证异步链路的最终一致性。
