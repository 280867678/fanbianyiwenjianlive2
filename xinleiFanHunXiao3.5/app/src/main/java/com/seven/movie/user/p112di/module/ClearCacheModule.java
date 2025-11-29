package com.seven.movie.user.p112di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.contract.ClearCacheContract;
import com.seven.movie.user.mvp.model.ClearCacheModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.user.di.module.ClearCacheModule */
/* loaded from: classes6.dex */
public class ClearCacheModule {
    private ClearCacheContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ClearCacheContract.Model provideClearCacheModel(ClearCacheModel clearCacheModel) {
        return clearCacheModel;
    }

    public ClearCacheModule(ClearCacheContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public ClearCacheContract.View provideClearCacheView() {
        return this.view;
    }
}
