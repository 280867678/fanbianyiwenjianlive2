package com.seven.movie.agent.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.UniversalPromotionMainContract;
import com.seven.movie.common.model.HBaseModel;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class UniversalPromotionMainModel extends HBaseModel implements UniversalPromotionMainContract.Model {
    @Inject
    public UniversalPromotionMainModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
