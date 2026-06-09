package cn.bugstack.service.activity.quota.policy;

import cn.bugstack.model.aggregate.activity.CreateQuotaOrderAggregate;


public interface ITradePolicy {

    void trade(CreateQuotaOrderAggregate createQuotaOrderAggregate);

}
