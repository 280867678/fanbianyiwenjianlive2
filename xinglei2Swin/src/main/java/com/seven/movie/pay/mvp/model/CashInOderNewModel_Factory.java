package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class CashInOderNewModel_Factory implements Factory<CashInOderNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public CashInOderNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public CashInOderNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static CashInOderNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel cashInOderNewModel = new CashInOderNewModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(cashInOderNewModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(cashInOderNewModel, (Application) provider3.get());
        return cashInOderNewModel;
    }

    public static CashInOderNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new CashInOderNewModel_Factory(provider, provider2, provider3);
    }

    public static CashInOderNewModel newCashInOderNewModel(IRepositoryManager iRepositoryManager) {
        return new CashInOderNewModel(iRepositoryManager);
    }
}
