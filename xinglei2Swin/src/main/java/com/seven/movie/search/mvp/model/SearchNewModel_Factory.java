package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchNewModel_Factory implements Factory<SearchNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchNewModel = new SearchNewModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchNewModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchNewModel, (Application) provider3.get());
        return searchNewModel;
    }

    public static SearchNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchNewModel_Factory(provider, provider2, provider3);
    }

    public static SearchNewModel newSearchNewModel(IRepositoryManager iRepositoryManager) {
        return new SearchNewModel(iRepositoryManager);
    }
}
