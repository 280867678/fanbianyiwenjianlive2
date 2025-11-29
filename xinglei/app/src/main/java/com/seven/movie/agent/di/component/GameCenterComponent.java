package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.GameCenterModule;
import com.seven.movie.agent.mvp.contract.GameCenterContract;
import com.seven.movie.agent.mvp.ui.activity.GameCenterActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface GameCenterComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterComponent build();

        @BindsInstance
        Builder view(GameCenterContract.View view);
    }

    void inject(GameCenterActivity gameCenterActivity);
}
