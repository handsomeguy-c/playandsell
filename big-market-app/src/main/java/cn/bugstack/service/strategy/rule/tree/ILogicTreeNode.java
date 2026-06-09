package cn.bugstack.service.strategy.rule.tree;

import cn.bugstack.service.strategy.rule.tree.factory.DefaultTreeFactory;

import java.util.Date;


public interface ILogicTreeNode {

    DefaultTreeFactory.TreeActionEntity logic(String userId, Long strategyId, Integer awardId, String ruleValue, Date endDateTime);

}
