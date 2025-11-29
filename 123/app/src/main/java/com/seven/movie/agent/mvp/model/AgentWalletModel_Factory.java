package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentWalletModel_Factory implements Factory<AgentWalletModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AgentWalletModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AgentWalletModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AgentWalletModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AgentWalletModel agentWalletModel = new AgentWalletModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(agentWalletModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(agentWalletModel, provider3.get());
        return agentWalletModel;
    }

    public static AgentWalletModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AgentWalletModel_Factory(provider, provider2, provider3);
    }

    public static AgentWalletModel newAgentWalletModel(IRepositoryManager iRepositoryManager) {
        return new AgentWalletModel(iRepositoryManager);
    }
}
