package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.AgentWalletModule;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AgentWalletModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface AgentWalletComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentWalletComponent build();

        @BindsInstance
        Builder view(AgentWalletContract.View view);
    }

    void inject(AgentWalletActivity agentWalletActivity);
}
