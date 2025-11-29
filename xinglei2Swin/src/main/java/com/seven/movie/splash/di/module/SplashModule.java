package com.seven.movie.splash.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.splash.mvp.contract.SplashContract$Model;
import com.seven.movie.splash.mvp.contract.SplashContract$View;
import com.seven.movie.splash.mvp.model.SplashModel;
import dagger.Module;
import dagger.Provides;

@Module
public class SplashModule {
    private SplashContract$View view;

    @ActivityScope
    @Provides
    SplashContract$Model provideSplashModel(SplashModel splashModel) {
        return splashModel;
    }

    public SplashModule(SplashContract$View splashContract$View) {
        this.view = splashContract$View;
    }

    @ActivityScope
    @Provides
    SplashContract$View provideSplashView() {
        return this.view;
    }
}
