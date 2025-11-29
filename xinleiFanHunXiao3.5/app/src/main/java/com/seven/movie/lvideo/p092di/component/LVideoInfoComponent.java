package com.seven.movie.lvideo.p092di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import com.seven.movie.lvideo.mvp.p093ui.activity.LVideoInfoActivity;
import com.seven.movie.lvideo.p092di.module.LVideoInfoModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoModule.class})
/* renamed from: com.seven.movie.lvideo.di.component.LVideoInfoComponent */
/* loaded from: classes14.dex */
public interface LVideoInfoComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.lvideo.di.component.LVideoInfoComponent$Builder */
    /* loaded from: classes14.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoComponent build();

        @BindsInstance
        Builder view(LVideoInfoContract.View view);
    }

    void inject(LVideoInfoActivity lVideoInfoActivity);
}
