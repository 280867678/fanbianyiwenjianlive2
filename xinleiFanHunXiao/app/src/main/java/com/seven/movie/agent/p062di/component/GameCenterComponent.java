package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.agent.mvp.p063ui.activity.GameCenterActivity;
import com.seven.movie.agent.p062di.module.GameCenterModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.GameCenterComponent */
/* loaded from: classes8.dex */
public interface GameCenterComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.GameCenterComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterComponent build();

        @BindsInstance
        Builder view(GameCenterContract.View view);
    }

    void inject(GameCenterActivity gameCenterActivity);
}
