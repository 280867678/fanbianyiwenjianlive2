package com.seven.movie.agent.di.component;

import com.jess.arms.di.component.AppComponent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.di.module.AgentMakeMoneyIntroModule;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.agent.mvp.ui.activity.AgentMakeMoneyIntroActivity;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AgentMakeMoneyIntroModule.class})
@ActivityScope
/* loaded from: classes8.dex */
public interface AgentMakeMoneyIntroComponent {

    @Component.Builder
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentMakeMoneyIntroComponent build();

        @BindsInstance
        Builder view(AgentMakeMoneyIntroContract.View view);
    }

    void inject(AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity);
}
