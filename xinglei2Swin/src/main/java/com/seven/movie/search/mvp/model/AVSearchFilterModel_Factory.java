package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AVSearchFilterModel_Factory implements Factory<AVSearchFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public AVSearchFilterModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public AVSearchFilterModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static AVSearchFilterModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel aVSearchFilterModel = new AVSearchFilterModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(aVSearchFilterModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(aVSearchFilterModel, (Application) provider3.get());
        return aVSearchFilterModel;
    }

    public static AVSearchFilterModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new AVSearchFilterModel_Factory(provider, provider2, provider3);
    }

    public static AVSearchFilterModel newAVSearchFilterModel(IRepositoryManager iRepositoryManager) {
        return new AVSearchFilterModel(iRepositoryManager);
    }
}
