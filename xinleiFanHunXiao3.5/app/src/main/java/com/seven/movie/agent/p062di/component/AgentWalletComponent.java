package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.p063ui.activity.AgentWalletActivity;
import com.seven.movie.agent.p062di.module.AgentWalletModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AgentWalletModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.AgentWalletComponent */
/* loaded from: classes9.dex */
public interface AgentWalletComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.AgentWalletComponent$Builder */
    /* loaded from: classes9.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentWalletComponent build();

        @BindsInstance
        Builder view(AgentWalletContract.View view);
    }

    void inject(AgentWalletActivity agentWalletActivity);
}
