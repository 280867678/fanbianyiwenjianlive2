package com.seven.movie.splash.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.splash.di.module.SplashModule;
import com.seven.movie.splash.mvp.ui.activity.SplashActivity2;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SplashModule.class})
@ActivityScope
/* loaded from: classes4.dex */
public interface SplashComponent {
    void inject(SplashActivity2 splashActivity2);
}
