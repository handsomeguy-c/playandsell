package cn.bugstack.service.activity.quota;

import cn.bugstack.model.entity.activity.ActivityCountEntity;
import cn.bugstack.model.entity.activity.ActivityEntity;
import cn.bugstack.model.entity.activity.ActivitySkuEntity;
import cn.bugstack.service.activity.ActivityDataService;
import cn.bugstack.service.activity.quota.rule.factory.DefaultActivityChainFactory;


public class RaffleActivityAccountQuotaSupport {

    protected DefaultActivityChainFactory defaultActivityChainFactory;

    protected ActivityDataService activityRepository;

    public RaffleActivityAccountQuotaSupport(ActivityDataService activityRepository, DefaultActivityChainFactory defaultActivityChainFactory) {
        this.activityRepository = activityRepository;
        this.defaultActivityChainFactory = defaultActivityChainFactory;
    }

    public ActivitySkuEntity queryActivitySku(Long sku) {
        return activityRepository.queryActivitySku(sku);
    }

    public ActivityEntity queryRaffleActivityByActivityId(Long activityId) {
        return activityRepository.queryRaffleActivityByActivityId(activityId);
    }

    public ActivityCountEntity queryRaffleActivityCountByActivityCountId(Long activityCountId) {
        return activityRepository.queryRaffleActivityCountByActivityCountId(activityCountId);
    }

}
