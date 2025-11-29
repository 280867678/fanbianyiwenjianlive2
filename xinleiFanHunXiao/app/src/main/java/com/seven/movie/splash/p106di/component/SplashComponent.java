package com.seven.movie.splash.p106di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.splash.mvp.p107ui.activity.SplashActivity2;
import com.seven.movie.splash.p106di.module.SplashModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {SplashModule.class})
@ActivityScope
/* renamed from: com.seven.movie.splash.di.component.SplashComponent */
/* loaded from: classes4.dex */
public interface SplashComponent {
    void inject(SplashActivity2 splashActivity2);
}
