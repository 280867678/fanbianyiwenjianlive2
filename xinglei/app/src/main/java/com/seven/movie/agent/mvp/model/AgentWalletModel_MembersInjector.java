package com.seven.movie.agent.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class AgentWalletModel_MembersInjector implements MembersInjector<AgentWalletModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public AgentWalletModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<AgentWalletModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new AgentWalletModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(AgentWalletModel agentWalletModel) {
        HBaseModel_MembersInjector.injectMGson(agentWalletModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(agentWalletModel, this.mApplicationProvider.get());
    }
}
