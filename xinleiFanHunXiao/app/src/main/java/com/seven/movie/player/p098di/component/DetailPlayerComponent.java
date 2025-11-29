package com.seven.movie.player.p098di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.player.mvp.contract.DetailPlayerContract;
import com.seven.movie.player.mvp.p099ui.activity.DetailPlayerActivity;
import com.seven.movie.player.p098di.module.DetailPlayerModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {DetailPlayerModule.class})
@ActivityScope
/* renamed from: com.seven.movie.player.di.component.DetailPlayerComponent */
/* loaded from: classes2.dex */
public interface DetailPlayerComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.player.di.component.DetailPlayerComponent$Builder */
    /* loaded from: classes2.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        DetailPlayerComponent build();

        @BindsInstance
        Builder view(DetailPlayerContract.View view);
    }

    void inject(DetailPlayerActivity detailPlayerActivity);
}
