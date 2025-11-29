package com.seven.movie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MainModel_Factory implements Factory<MainModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public MainModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public MainModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static MainModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel mainModel = new MainModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(mainModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(mainModel, (Application) provider3.get());
        return mainModel;
    }

    public static MainModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new MainModel_Factory(provider, provider2, provider3);
    }

    public static MainModel newMainModel(IRepositoryManager iRepositoryManager) {
        return new MainModel(iRepositoryManager);
    }
}
