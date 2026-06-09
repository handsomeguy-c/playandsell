package cn.bugstack.mapper;

import cn.bugstack.model.po.RaffleActivity;
import cn.bugstack.model.po.RaffleActivityAccount;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;


@Mapper
public interface IRaffleActivityDao {

    RaffleActivity queryRaffleActivityByActivityId(Long activityId);

    Long queryStrategyIdByActivityId(Long activityId);

    Long queryActivityIdByStrategyId(Long strategyId);

}
