package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes2.dex */
public final class CashInOderModel_Factory implements Factory<CashInOderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CashInOderModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public CashInOderModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CashInOderModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        CashInOderModel cashInOderModel = new CashInOderModel(provider.get());
        CashInOderModel_MembersInjector.injectMGson(cashInOderModel, provider2.get());
        CashInOderModel_MembersInjector.injectMApplication(cashInOderModel, provider3.get());
        return cashInOderModel;
    }

    public static CashInOderModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CashInOderModel_Factory(provider, provider2, provider3);
    }

    public static CashInOderModel newCashInOderModel(IRepositoryManager iRepositoryManager) {
        return new CashInOderModel(iRepositoryManager);
    }
}
