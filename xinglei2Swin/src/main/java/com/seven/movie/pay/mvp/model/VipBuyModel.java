package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.pay.mvp.contract.VipBuyContract.Model;
import javax.inject.Inject;

@ActivityScope
public class VipBuyModel extends HBaseModel implements Model {
    @Inject
    public VipBuyModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
