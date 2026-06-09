package cn.bugstack.service.strategy.rule.tree.factory.engine;

import cn.bugstack.service.strategy.rule.tree.factory.DefaultTreeFactory;

import java.util.Date;


public interface IDecisionTreeEngine {

    DefaultTreeFactory.StrategyAwardVO process(String userId, Long strategyId, Integer awardId, Date endDateTime);

}
