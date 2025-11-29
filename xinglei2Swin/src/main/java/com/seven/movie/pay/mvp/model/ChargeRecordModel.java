package com.seven.movie.pay.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract.Model;
import javax.inject.Inject;

@ActivityScope
public class ChargeRecordModel extends HBaseModel implements Model {
    @Inject
    public ChargeRecordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
