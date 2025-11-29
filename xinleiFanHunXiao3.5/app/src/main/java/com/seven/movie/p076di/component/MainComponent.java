package com.seven.movie.p076di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.mvp.p094ui.activity.MainActivity;
import com.seven.movie.p076di.module.MainModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MainModule.class})
@ActivityScope
/* renamed from: com.seven.movie.di.component.MainComponent */
/* loaded from: classes11.dex */
public interface MainComponent {
    void inject(MainActivity mainActivity);
}
