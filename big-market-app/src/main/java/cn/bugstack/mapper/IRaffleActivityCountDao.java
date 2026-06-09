package cn.bugstack.mapper;

import cn.bugstack.model.entity.activity.ActivityCountEntity;
import cn.bugstack.model.po.RaffleActivityCount;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface IRaffleActivityCountDao {

    RaffleActivityCount queryRaffleActivityCountByActivityCountId(Long activityCountId);

}
