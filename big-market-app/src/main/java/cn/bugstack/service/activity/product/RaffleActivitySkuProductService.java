package cn.bugstack.service.activity.product;

import cn.bugstack.model.entity.activity.SkuProductEntity;
import cn.bugstack.service.activity.ActivityDataService;
import cn.bugstack.service.activity.IRaffleActivitySkuProductService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


@Service
public class RaffleActivitySkuProductService implements IRaffleActivitySkuProductService {

    @Resource
    private ActivityDataService repository;

    @Override
    public List<SkuProductEntity> querySkuProductEntityListByActivityId(Long activityId) {
        return repository.querySkuProductEntityListByActivityId(activityId);
    }

}
