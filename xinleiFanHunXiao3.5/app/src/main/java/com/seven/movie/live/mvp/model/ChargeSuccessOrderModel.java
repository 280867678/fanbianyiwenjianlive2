package com.seven.movie.live.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.live.mvp.contract.ChargeSuccessOrderContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes13.dex */
public class ChargeSuccessOrderModel extends HBaseModel implements ChargeSuccessOrderContract.Model {
    @Inject
    public ChargeSuccessOrderModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
