package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchHistoryModel_Factory implements Factory<SearchHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchHistoryModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchHistoryModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchHistoryModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchHistoryModel = new SearchHistoryModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchHistoryModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchHistoryModel, (Application) provider3.get());
        return searchHistoryModel;
    }

    public static SearchHistoryModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchHistoryModel_Factory(provider, provider2, provider3);
    }

    public static SearchHistoryModel newSearchHistoryModel(IRepositoryManager iRepositoryManager) {
        return new SearchHistoryModel(iRepositoryManager);
    }
}
