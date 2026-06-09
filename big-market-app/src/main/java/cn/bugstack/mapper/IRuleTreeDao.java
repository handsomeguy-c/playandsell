package cn.bugstack.mapper;

import cn.bugstack.model.po.RuleTree;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface IRuleTreeDao {

    RuleTree queryRuleTreeByTreeId(String treeId);

}
