package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.GameCenterNewMainModule;
import com.seven.movie.agent.mvp.contract.GameCenterNewMainContract;
import com.seven.movie.agent.mvp.ui.activity.GameCenterNewMainActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewMainModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface GameCenterNewMainComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewMainComponent build();

        @BindsInstance
        Builder view(GameCenterNewMainContract.View view);
    }

    void inject(GameCenterNewMainActivity gameCenterNewMainActivity);
}
