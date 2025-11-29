package com.seven.movie.user.p112di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.user.mvp.p113ui.activity.ClearCacheActivity;
import com.seven.movie.user.p112di.module.ClearCacheModule;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {ClearCacheModule.class})
@ActivityScope
/* renamed from: com.seven.movie.user.di.component.ClearCacheComponent */
/* loaded from: classes5.dex */
public interface ClearCacheComponent {
    void inject(ClearCacheActivity clearCacheActivity);
}
