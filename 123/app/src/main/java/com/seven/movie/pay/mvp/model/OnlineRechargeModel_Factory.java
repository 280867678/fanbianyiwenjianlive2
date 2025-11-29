package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class OnlineRechargeModel_Factory implements Factory<OnlineRechargeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public OnlineRechargeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public OnlineRechargeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static OnlineRechargeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        OnlineRechargeModel onlineRechargeModel = new OnlineRechargeModel(provider.get());
        OnlineRechargeModel_MembersInjector.injectMGson(onlineRechargeModel, provider2.get());
        OnlineRechargeModel_MembersInjector.injectMApplication(onlineRechargeModel, provider3.get());
        return onlineRechargeModel;
    }

    public static OnlineRechargeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new OnlineRechargeModel_Factory(provider, provider2, provider3);
    }

    public static OnlineRechargeModel newOnlineRechargeModel(IRepositoryManager iRepositoryManager) {
        return new OnlineRechargeModel(iRepositoryManager);
    }
}
