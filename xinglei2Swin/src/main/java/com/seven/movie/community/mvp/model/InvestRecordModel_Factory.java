package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class InvestRecordModel_Factory implements Factory<InvestRecordModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public InvestRecordModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public InvestRecordModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static InvestRecordModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel investRecordModel = new InvestRecordModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(investRecordModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(investRecordModel, (Application) provider3.get());
        InvestRecordModel_MembersInjector.injectMGson(investRecordModel, (Gson) provider2.get());
        InvestRecordModel_MembersInjector.injectMApplication(investRecordModel, (Application) provider3.get());
        return investRecordModel;
    }

    public static InvestRecordModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new InvestRecordModel_Factory(provider, provider2, provider3);
    }

    public static InvestRecordModel newInvestRecordModel(IRepositoryManager iRepositoryManager) {
        return new InvestRecordModel(iRepositoryManager);
    }
}
