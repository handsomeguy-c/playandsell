package cn.bugstack.service.award.distribute;

import cn.bugstack.model.entity.award.DistributeAwardEntity;


public interface IDistributeAward {

    void giveOutPrizes(DistributeAwardEntity distributeAwardEntity);

}
