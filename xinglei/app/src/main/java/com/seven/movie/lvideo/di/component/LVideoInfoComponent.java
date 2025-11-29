package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.lvideo.di.module.LVideoInfoModule;
import com.seven.movie.lvideo.mvp.contract.LVideoInfoContract;
import com.seven.movie.lvideo.mvp.ui.activity.LVideoInfoActivity;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {LVideoInfoModule.class})
/* loaded from: classes13.dex */
public interface LVideoInfoComponent {

    @Component.Builder
    /* loaded from: classes13.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LVideoInfoComponent build();

        @BindsInstance
        Builder view(LVideoInfoContract.View view);
    }

    void inject(LVideoInfoActivity lVideoInfoActivity);
}
