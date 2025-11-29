package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.AgentMakeMoneyIntroModule;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract$View;
import com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity;
import dagger.BindsInstance;
import dagger.Component;

@ActivityScope
@Component(dependencies = {AppComponent.class}, modules = {AgentMakeMoneyIntroModule.class})
public interface AgentMakeMoneyIntroComponent {

    @dagger.Component.Builder
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentMakeMoneyIntroComponent build();

        @BindsInstance
        Builder view(AgentMakeMoneyIntroContract$View agentMakeMoneyIntroContract$View);
    }

    void inject(AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity);
}
