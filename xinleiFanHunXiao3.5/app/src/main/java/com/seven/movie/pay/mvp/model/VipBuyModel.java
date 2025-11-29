package com.seven.movie.pay.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.pay.mvp.contract.VipBuyContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class VipBuyModel extends HBaseModel implements VipBuyContract.Model {
    @Inject
    public VipBuyModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
