package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.di.module.LVHotTopModule;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import com.seven.movie.lvideo.mvp.ui.activity.LVHotTopActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVHotTopModule.class})
@ActivityScope
/* loaded from: classes13.dex */
public interface LVHotTopComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotTopComponent build();

        @BindsInstance
        Builder view(LVHotTopContract.View view);
    }

    void inject(LVHotTopActivity lVHotTopActivity);
}
