package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SelectPayModel_Factory implements Factory<SelectPayModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SelectPayModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SelectPayModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SelectPayModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel selectPayModel = new SelectPayModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(selectPayModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(selectPayModel, (Application) provider3.get());
        return selectPayModel;
    }

    public static SelectPayModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SelectPayModel_Factory(provider, provider2, provider3);
    }

    public static SelectPayModel newSelectPayModel(IRepositoryManager iRepositoryManager) {
        return new SelectPayModel(iRepositoryManager);
    }
}
