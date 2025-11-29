package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.agent.di.module.GameCenterNewModule;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewModule.class})
/* loaded from: classes8.dex */
public interface GameCenterNewComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewComponent build();

        @BindsInstance
        Builder view(GameCenterNewContract.View view);
    }

    void inject(GameCenterNewFragment gameCenterNewFragment);
}
