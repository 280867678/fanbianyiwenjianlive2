package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.GameCenterNewMainModule;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract$View;
import com.seven.movie.agent.mvp.ui.activity.GameCenterNewMainActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewMainModule.class})
public interface GameCenterNewMainComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewMainComponent build();

        @BindsInstance
        Builder view(GameCenterNewMainContract$View gameCenterNewMainContract$View);
    }

    void inject(GameCenterNewMainActivity gameCenterNewMainActivity);
}
