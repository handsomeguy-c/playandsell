package cn.bugstack.service.activity.quota.rule;


public interface IActionChainArmory {

    IActionChain next();

    IActionChain appendNext(IActionChain next);

}
