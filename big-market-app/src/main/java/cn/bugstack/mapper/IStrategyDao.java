package cn.bugstack.mapper;

import cn.bugstack.model.po.Strategy;
import cn.bugstack.model.po.StrategyAward;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface IStrategyDao {

    List<Strategy> queryStrategyList();

    Strategy queryStrategyByStrategyId(Long strategyId);

}
