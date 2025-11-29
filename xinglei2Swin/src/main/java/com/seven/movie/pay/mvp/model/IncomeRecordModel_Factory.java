package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class IncomeRecordModel_Factory implements Factory<IncomeRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public IncomeRecordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public IncomeRecordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static IncomeRecordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        IncomeRecordModel incomeRecordModel = new IncomeRecordModel((IRepositoryManager) provider.get());
        IncomeRecordModel_MembersInjector.injectMGson(incomeRecordModel, (Gson) provider2.get());
        IncomeRecordModel_MembersInjector.injectMApplication(incomeRecordModel, (Application) provider3.get());
        return incomeRecordModel;
    }

    public static IncomeRecordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new IncomeRecordModel_Factory(provider, provider2, provider3);
    }

    public static IncomeRecordModel newIncomeRecordModel(IRepositoryManager iRepositoryManager) {
        return new IncomeRecordModel(iRepositoryManager);
    }
}
