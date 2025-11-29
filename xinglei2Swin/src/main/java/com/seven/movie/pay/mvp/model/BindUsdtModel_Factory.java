package com.seven.movie.pay.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class BindUsdtModel_Factory implements Factory<BindUsdtModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public BindUsdtModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public BindUsdtModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static BindUsdtModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel bindUsdtModel = new BindUsdtModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(bindUsdtModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(bindUsdtModel, (Application) provider3.get());
        BindUsdtModel_MembersInjector.injectMGson(bindUsdtModel, (Gson) provider2.get());
        BindUsdtModel_MembersInjector.injectMApplication(bindUsdtModel, (Application) provider3.get());
        return bindUsdtModel;
    }

    public static BindUsdtModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new BindUsdtModel_Factory(provider, provider2, provider3);
    }

    public static BindUsdtModel newBindUsdtModel(IRepositoryManager iRepositoryManager) {
        return new BindUsdtModel(iRepositoryManager);
    }
}
