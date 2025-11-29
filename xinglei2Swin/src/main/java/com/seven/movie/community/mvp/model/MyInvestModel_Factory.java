package com.seven.movie.community.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MyInvestModel_Factory implements Factory<MyInvestModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MyInvestModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public MyInvestModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MyInvestModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel myInvestModel = new MyInvestModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(myInvestModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(myInvestModel, (Application) provider3.get());
        MyInvestModel_MembersInjector.injectMGson(myInvestModel, (Gson) provider2.get());
        MyInvestModel_MembersInjector.injectMApplication(myInvestModel, (Application) provider3.get());
        return myInvestModel;
    }

    public static MyInvestModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MyInvestModel_Factory(provider, provider2, provider3);
    }

    public static MyInvestModel newMyInvestModel(IRepositoryManager iRepositoryManager) {
        return new MyInvestModel(iRepositoryManager);
    }
}
