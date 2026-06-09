package cn.bugstack.service.strategy.rule.chain;


public interface ILogicChainArmory {

    ILogicChain next();

    ILogicChain appendNext(ILogicChain next);

}
