package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentIncomeModel_MembersInjector implements MembersInjector<AgentIncomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AgentIncomeModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AgentIncomeModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AgentIncomeModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AgentIncomeModel agentIncomeModel) {
        injectMGson(agentIncomeModel, this.mGsonProvider.get());
        injectMApplication(agentIncomeModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(AgentIncomeModel agentIncomeModel, Gson gson) {
        agentIncomeModel.mGson = gson;
    }

    public static void injectMApplication(AgentIncomeModel agentIncomeModel, Application application) {
        agentIncomeModel.mApplication = application;
    }
}
