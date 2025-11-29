package com.seven.movie.splash.p106di.module;

import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.splash.mvp.contract.SplashContract;
import com.seven.movie.splash.mvp.model.SplashModel;
import dagger.Module;
import dagger.Provides;

@Module
/* renamed from: com.seven.movie.splash.di.module.SplashModule */
/* loaded from: classes4.dex */
public class SplashModule {
    private SplashContract.View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SplashContract.Model provideSplashModel(SplashModel splashModel) {
        return splashModel;
    }

    public SplashModule(SplashContract.View view) {
        this.view = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Provides
    @ActivityScope
    public SplashContract.View provideSplashView() {
        return this.view;
    }
}
