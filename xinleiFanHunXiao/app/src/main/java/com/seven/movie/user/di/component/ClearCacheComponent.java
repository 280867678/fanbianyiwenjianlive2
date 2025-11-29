package com.seven.movie.user.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.user.di.module.ClearCacheModule;
import com.seven.movie.user.mvp.ui.activity.ClearCacheActivity;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ClearCacheModule.class})
@ActivityScope
/* loaded from: classes5.dex */
public interface ClearCacheComponent {
    void inject(ClearCacheActivity clearCacheActivity);
}
