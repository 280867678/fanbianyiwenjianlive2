package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.LVHotTopContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.LVHotTopActivity;
import com.seven.movie.lvideo.p092di.module.LVHotTopModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LVHotTopModule.class})
@ActivityScope
/* renamed from: com.seven.movie.lvideo.di.component.LVHotTopComponent */
/* loaded from: classes14.dex */
public interface LVHotTopComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVHotTopComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVHotTopComponent build();

        @BindsInstance
        Builder view(LVHotTopContract.View view);
    }

    void inject(LVHotTopActivity lVHotTopActivity);
}
