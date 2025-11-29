package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchHotModel_Factory implements Factory<SearchHotModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchHotModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchHotModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchHotModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchHotModel = new SearchHotModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchHotModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchHotModel, (Application) provider3.get());
        return searchHotModel;
    }

    public static SearchHotModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchHotModel_Factory(provider, provider2, provider3);
    }

    public static SearchHotModel newSearchHotModel(IRepositoryManager iRepositoryManager) {
        return new SearchHotModel(iRepositoryManager);
    }
}
