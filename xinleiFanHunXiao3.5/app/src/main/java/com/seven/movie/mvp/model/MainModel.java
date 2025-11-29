package com.seven.movie.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.mvp.contract.MainContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class MainModel extends HBaseModel implements MainContract.Model {
    @Inject
    public MainModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
