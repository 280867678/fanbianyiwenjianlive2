package com.seven.movie.agent.p062di.component;

import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.contract.AgentMakeMoneyIntroContract;
import com.seven.movie.agent.mvp.p063ui.activity.AgentMakeMoneyIntroActivity;
import com.seven.movie.agent.p062di.module.AgentMakeMoneyIntroModule;
import dagger.BindsInstance;
import dagger.Component;

@Component(dependencies = {AppComponent.class}, modules = {AgentMakeMoneyIntroModule.class})
@ActivityScope
/* renamed from: com.seven.movie.agent.di.component.AgentMakeMoneyIntroComponent */
/* loaded from: classes8.dex */
public interface AgentMakeMoneyIntroComponent {

    @Component.Builder
    /* renamed from: com.seven.movie.agent.di.component.AgentMakeMoneyIntroComponent$Builder */
    /* loaded from: classes8.dex */
    public interface Builder {
        Builder appComponent(AppComponent appComponent);

        AgentMakeMoneyIntroComponent build();

        @BindsInstance
        Builder view(AgentMakeMoneyIntroContract.View view);
    }

    void inject(AgentMakeMoneyIntroActivity agentMakeMoneyIntroActivity);
}
