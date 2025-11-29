package com.seven.movie.live.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract.Model;
import javax.inject.Inject;

@ActivityScope
public class ChargeSuccessOrderModel extends HBaseModel implements Model {
    @Inject
    public ChargeSuccessOrderModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
