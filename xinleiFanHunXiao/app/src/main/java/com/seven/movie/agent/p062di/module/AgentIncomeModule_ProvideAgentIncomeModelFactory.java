package com.seven.movie.agent.p062di.module;

import com.seven.movie.agent.mvp.contract.AgentIncomeContract;
import com.seven.movie.agent.mvp.model.AgentIncomeModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.agent.di.module.AgentIncomeModule_ProvideAgentIncomeModelFactory */
/* loaded from: classes9.dex */
public final class AgentIncomeModule_ProvideAgentIncomeModelFactory implements Factory<AgentIncomeContract.Model> {
    private final Provider<AgentIncomeModel> modelProvider;
    private final AgentIncomeModule module;

    public AgentIncomeModule_ProvideAgentIncomeModelFactory(AgentIncomeModule agentIncomeModule, Provider<AgentIncomeModel> provider) {
        this.module = agentIncomeModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public AgentIncomeContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static AgentIncomeContract.Model provideInstance(AgentIncomeModule agentIncomeModule, Provider<AgentIncomeModel> provider) {
        return proxyProvideAgentIncomeModel(agentIncomeModule, provider.get());
    }

    public static AgentIncomeModule_ProvideAgentIncomeModelFactory create(AgentIncomeModule agentIncomeModule, Provider<AgentIncomeModel> provider) {
        return new AgentIncomeModule_ProvideAgentIncomeModelFactory(agentIncomeModule, provider);
    }

    public static AgentIncomeContract.Model proxyProvideAgentIncomeModel(AgentIncomeModule agentIncomeModule, AgentIncomeModel agentIncomeModel) {
        return (AgentIncomeContract.Model) Preconditions.checkNotNull(agentIncomeModule.provideAgentIncomeModel(agentIncomeModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
