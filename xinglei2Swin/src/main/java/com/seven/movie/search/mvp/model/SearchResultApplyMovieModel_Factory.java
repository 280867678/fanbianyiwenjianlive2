package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class SearchResultApplyMovieModel_Factory implements Factory<SearchResultApplyMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public SearchResultApplyMovieModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    public SearchResultApplyMovieModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static SearchResultApplyMovieModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        HBaseModel searchResultApplyMovieModel = new SearchResultApplyMovieModel((IRepositoryManager) provider.get());
        HBaseModel_MembersInjector.injectMGson(searchResultApplyMovieModel, (Gson) provider2.get());
        HBaseModel_MembersInjector.injectMApplication(searchResultApplyMovieModel, (Application) provider3.get());
        SearchResultApplyMovieModel_MembersInjector.injectMGson(searchResultApplyMovieModel, (Gson) provider2.get());
        SearchResultApplyMovieModel_MembersInjector.injectMApplication(searchResultApplyMovieModel, (Application) provider3.get());
        return searchResultApplyMovieModel;
    }

    public static SearchResultApplyMovieModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new SearchResultApplyMovieModel_Factory(provider, provider2, provider3);
    }

    public static SearchResultApplyMovieModel newSearchResultApplyMovieModel(IRepositoryManager iRepositoryManager) {
        return new SearchResultApplyMovieModel(iRepositoryManager);
    }
}
