package com.seven.movie.player.p098di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.player.mvp.contract.LongVideoDetailPlayerContract;
import com.seven.movie.player.mvp.p099ui.activity.LongVideoDetailPlayerActivity;
import com.seven.movie.player.p098di.module.LongVideoDetailPlayerModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {LongVideoDetailPlayerModule.class})
@ActivityScope
/* renamed from: com.seven.movie.player.di.component.LongVideoDetailPlayerComponent */
/* loaded from: classes3.dex */
public interface LongVideoDetailPlayerComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.player.di.component.LongVideoDetailPlayerComponent$Builder */
    /* loaded from: classes3.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        LongVideoDetailPlayerComponent build();

        @BindsInstance
        Builder view(LongVideoDetailPlayerContract.View view);
    }

    void inject(LongVideoDetailPlayerActivity longVideoDetailPlayerActivity);
}
