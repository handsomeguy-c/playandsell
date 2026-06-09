package cn.bugstack.service.activity.quota.policy.impl;

import cn.bugstack.model.aggregate.activity.CreateQuotaOrderAggregate;
import cn.bugstack.model.vo.activity.OrderStateVO;
import cn.bugstack.service.activity.ActivityDataService;
import cn.bugstack.service.activity.quota.policy.ITradePolicy;
import org.springframework.stereotype.Service;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description 积分兑换，支付类订单
 * @create 2024-06-08 18:12
 */
@Service("credit_pay_trade")
public class CreditPayTradePolicy implements ITradePolicy {

    private final ActivityDataService activityRepository;

    public CreditPayTradePolicy(ActivityDataService activityRepository) {
        this.activityRepository = activityRepository;
    }

    @Override
    public void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate) {
        createQuotaOrderAggregate.setOrderState(OrderStateVO.wait_pay);
        activityRepository.doSaveCreditPayOrder(createQuotaOrderAggregate);
    }

}
