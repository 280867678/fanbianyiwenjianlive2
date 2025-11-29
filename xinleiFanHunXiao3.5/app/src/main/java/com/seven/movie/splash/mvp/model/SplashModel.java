package com.seven.movie.splash.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.splash.mvp.contract.SplashContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes4.dex */
public class SplashModel extends HBaseModel implements SplashContract.Model {
    @Inject
    public SplashModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
