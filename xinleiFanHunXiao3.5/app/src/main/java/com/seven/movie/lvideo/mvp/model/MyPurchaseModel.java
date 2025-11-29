package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.lvideo.mvp.contract.MyPurchaseContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class MyPurchaseModel extends HBaseModel implements MyPurchaseContract.Model {
    @Inject
    public MyPurchaseModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
