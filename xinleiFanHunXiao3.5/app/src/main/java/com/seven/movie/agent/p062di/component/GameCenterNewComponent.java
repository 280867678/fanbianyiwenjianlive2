package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.contract.GameCenterNewContract;
import com.seven.movie.agent.mvp.p063ui.fragment.GameCenterNewFragment;
import com.seven.movie.agent.p062di.module.GameCenterNewModule;
import dagger.BindsInstance;
import dagger.Component;

@FragmentScope
@Component(dependencies = {AppComponent.class}, modules = {GameCenterNewModule.class})
/* renamed from: com.seven.movie.agent.di.component.GameCenterNewComponent */
/* loaded from: classes9.dex */
public interface GameCenterNewComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.GameCenterNewComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        GameCenterNewComponent build();

        @BindsInstance
        Builder view(GameCenterNewContract.View view);
    }

    void inject(GameCenterNewFragment gameCenterNewFragment);
}
