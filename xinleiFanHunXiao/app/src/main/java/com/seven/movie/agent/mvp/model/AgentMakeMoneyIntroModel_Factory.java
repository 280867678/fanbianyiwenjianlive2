package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentMakeMoneyIntroModel_Factory implements Factory<AgentMakeMoneyIntroModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AgentMakeMoneyIntroModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public AgentMakeMoneyIntroModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AgentMakeMoneyIntroModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        AgentMakeMoneyIntroModel agentMakeMoneyIntroModel = new AgentMakeMoneyIntroModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(agentMakeMoneyIntroModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(agentMakeMoneyIntroModel, provider3.get());
        return agentMakeMoneyIntroModel;
    }

    public static AgentMakeMoneyIntroModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AgentMakeMoneyIntroModel_Factory(provider, provider2, provider3);
    }

    public static AgentMakeMoneyIntroModel newAgentMakeMoneyIntroModel(IRepositoryManager iRepositoryManager) {
        return new AgentMakeMoneyIntroModel(iRepositoryManager);
    }
}
