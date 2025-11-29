package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.AgentIncomeContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.agent.di.module.AgentIncomeModule_ProvideAgentIncomeViewFactory */
/* loaded from: classes9.dex */
public final class AgentIncomeModule_ProvideAgentIncomeViewFactory implements Factory<AgentIncomeContract.View> {
    private final AgentIncomeModule module;

    public AgentIncomeModule_ProvideAgentIncomeViewFactory(AgentIncomeModule agentIncomeModule) {
        this.module = agentIncomeModule;
    }

    @Override // javax.inject.Provider
    public AgentIncomeContract.View get() {
        return provideInstance(this.module);
    }

    public static AgentIncomeContract.View provideInstance(AgentIncomeModule agentIncomeModule) {
        return proxyProvideAgentIncomeView(agentIncomeModule);
    }

    public static AgentIncomeModule_ProvideAgentIncomeViewFactory create(AgentIncomeModule agentIncomeModule) {
        return new AgentIncomeModule_ProvideAgentIncomeViewFactory(agentIncomeModule);
    }

    public static AgentIncomeContract.View proxyProvideAgentIncomeView(AgentIncomeModule agentIncomeModule) {
        return (AgentIncomeContract.View) Preconditions.checkNotNull(agentIncomeModule.provideAgentIncomeView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
