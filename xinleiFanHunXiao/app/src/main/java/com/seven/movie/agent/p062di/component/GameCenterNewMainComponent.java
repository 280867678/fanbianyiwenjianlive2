package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.agent.mvp.p063ui.activity.GameCenterNewMainActivity;
import com.seven.movie.agent.p062di.module.GameCenterNewMainModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewMainModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.GameCenterNewMainComponent */
/* loaded from: classes8.dex */
public interface GameCenterNewMainComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.GameCenterNewMainComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewMainComponent build();

        @BindsInstance
        Builder view(GameCenterNewMainContract.View view);
    }

    void inject(GameCenterNewMainActivity gameCenterNewMainActivity);
}
