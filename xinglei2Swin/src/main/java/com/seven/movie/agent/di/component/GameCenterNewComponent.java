package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.GameCenterNewModule;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract$View;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewModule.class})
@FragmentScope
public interface GameCenterNewComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewComponent build();

        @BindsInstance
        Builder view(GameCenterNewContract$View gameCenterNewContract$View);
    }

    void inject(GameCenterNewFragment gameCenterNewFragment);
}
