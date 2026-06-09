package cn.bugstack.mapper;

import cn.bugstack.model.po.DailyBehaviorRebate;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface IDailyBehaviorRebateDao {

    List<DailyBehaviorRebate> queryDailyBehaviorRebateByBehaviorType(String behaviorType);

}
