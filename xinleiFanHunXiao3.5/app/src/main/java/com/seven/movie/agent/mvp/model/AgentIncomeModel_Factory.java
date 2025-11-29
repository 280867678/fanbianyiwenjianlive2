package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentIncomeModel_Factory implements Factory<AgentIncomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AgentIncomeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AgentIncomeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AgentIncomeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AgentIncomeModel agentIncomeModel = new AgentIncomeModel(provider.get());
        AgentIncomeModel_MembersInjector.injectMGson(agentIncomeModel, provider2.get());
        AgentIncomeModel_MembersInjector.injectMApplication(agentIncomeModel, provider3.get());
        return agentIncomeModel;
    }

    public static AgentIncomeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AgentIncomeModel_Factory(provider, provider2, provider3);
    }

    public static AgentIncomeModel newAgentIncomeModel(IRepositoryManager iRepositoryManager) {
        return new AgentIncomeModel(iRepositoryManager);
    }
}
