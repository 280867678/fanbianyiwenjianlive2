package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.GameCenterListContract;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterListFragment;
import com.seven.movie.agent.p062di.module.GameCenterListModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterListModule.class})
/* renamed from: com.seven.movie.agent.di.component.GameCenterListComponent */
/* loaded from: classes8.dex */
public interface GameCenterListComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.GameCenterListComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterListComponent build();

        @BindsInstance
        Builder view(GameCenterListContract.View view);
    }

    void inject(GameCenterListFragment gameCenterListFragment);
}
