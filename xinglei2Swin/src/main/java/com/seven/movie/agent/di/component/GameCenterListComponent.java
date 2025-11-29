package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.GameCenterListModule;
import com.seven.movie.agent.mvp.contract.GameCenterListContract$View;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterListModule.class})
@FragmentScope
public interface GameCenterListComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterListComponent build();

        @BindsInstance
        Builder view(GameCenterListContract$View gameCenterListContract$View);
    }

    void inject(GameCenterListFragment gameCenterListFragment);
}
