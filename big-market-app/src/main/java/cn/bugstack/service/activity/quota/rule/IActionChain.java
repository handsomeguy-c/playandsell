package cn.bugstack.service.activity.quota.rule;

import cn.bugstack.model.entity.activity.ActivityCountEntity;
import cn.bugstack.model.entity.activity.ActivityEntity;
import cn.bugstack.model.entity.activity.ActivitySkuEntity;


public interface IActionChain extends IActionChainArmory {

    boolean action(ActivitySkuEntity activitySkuEntity, ActivityEntity activityEntity, ActivityCountEntity activityCountEntity);

}
