package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HomeContentModel_Factory implements Factory<HomeContentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public HomeContentModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public HomeContentModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static HomeContentModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HomeContentModel homeContentModel = new HomeContentModel((IRepositoryManager) provider.get());
        HomeContentModel_MembersInjector.injectMGson(homeContentModel, (Gson) provider2.get());
        HomeContentModel_MembersInjector.injectMApplication(homeContentModel, (Application) provider3.get());
        return homeContentModel;
    }

    public static HomeContentModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new HomeContentModel_Factory(provider, provider2, provider3);
    }

    public static HomeContentModel newHomeContentModel(IRepositoryManager iRepositoryManager) {
        return new HomeContentModel(iRepositoryManager);
    }
}
