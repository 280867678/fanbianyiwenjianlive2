package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.GameCenterListModule;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterListFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterListModule.class})
/* loaded from: classes8.dex */
public interface GameCenterListComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterListComponent build();

        @BindsInstance
        Builder view(GameCenterListContract.View view);
    }

    void inject(GameCenterListFragment gameCenterListFragment);
}
