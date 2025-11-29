package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.pay.mvp.contract.ChargeRecordContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class ChargeRecordModel extends HBaseModel implements ChargeRecordContract.Model {
    @Inject
    public ChargeRecordModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
