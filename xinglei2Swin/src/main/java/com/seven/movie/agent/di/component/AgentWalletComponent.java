package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.AgentWalletModule;
import com.seven.movie.agent.mvp.contract.AgentWalletContract$View;
import com.seven.movie.agent.mvp.ui.activity.AgentWalletActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {AgentWalletModule.class})
public interface AgentWalletComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentWalletComponent build();

        @BindsInstance
        Builder view(AgentWalletContract$View agentWalletContract$View);
    }

    void inject(AgentWalletActivity agentWalletActivity);
}
