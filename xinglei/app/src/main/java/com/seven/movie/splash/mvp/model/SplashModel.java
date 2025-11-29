package com.seven.movie.splash.mvp.model;

import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.splash.mvp.contract.SplashContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes5.dex */
public class SplashModel extends HBaseModel implements SplashContract.Model {
    @Inject
    public SplashModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }
}
