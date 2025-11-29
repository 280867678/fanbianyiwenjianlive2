package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainNewContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class UniversalPromotionMainNewModel extends HBaseModel implements UniversalPromotionMainNewContract.Model {
    @Inject
    public UniversalPromotionMainNewModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
