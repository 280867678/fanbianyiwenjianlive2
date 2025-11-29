package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HomeModel_Factory implements Factory<HomeModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public HomeModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public HomeModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static HomeModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel homeModel = new HomeModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(homeModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(homeModel, (Application) provider3.get());
        return homeModel;
    }

    public static HomeModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new HomeModel_Factory(provider, provider2, provider3);
    }

    public static HomeModel newHomeModel(IRepositoryManager iRepositoryManager) {
        return new HomeModel(iRepositoryManager);
    }
}
