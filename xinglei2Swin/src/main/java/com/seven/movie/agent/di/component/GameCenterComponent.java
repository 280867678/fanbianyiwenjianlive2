package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.GameCenterModule;
import com.seven.movie.agent.mvp.contract.GameCenterContract$View;
import com.seven.movie.agent.mvp.ui.activity.GameCenterActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterModule.class})
public interface GameCenterComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterComponent build();

        @BindsInstance
        Builder view(GameCenterContract$View gameCenterContract$View);
    }

    void inject(GameCenterActivity gameCenterActivity);
}
