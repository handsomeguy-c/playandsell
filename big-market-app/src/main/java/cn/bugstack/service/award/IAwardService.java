package cn.bugstack.service.award;

import cn.bugstack.model.entity.award.DistributeAwardEntity;
import cn.bugstack.model.entity.award.UserAwardRecordEntity;


public interface IAwardService {

    void saveUserAwardRecord(UserAwardRecordEntity userAwardRecordEntity);

    /**
     * 配送发货奖品
     */
    void distributeAward(DistributeAwardEntity distributeAwardEntity);

}
