package com.seven.movie.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.di.module.MainModule;
import com.seven.movie.mvp.ui.activity.MainActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {MainModule.class})
@ActivityScope
/* loaded from: classes10.dex */
public interface MainComponent {
    void inject(MainActivity mainActivity);
}
