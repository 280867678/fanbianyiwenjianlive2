package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SearchResultApplyMovieModel_MembersInjector implements MembersInjector<SearchResultApplyMovieModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultApplyMovieModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultApplyMovieModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultApplyMovieModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultApplyMovieModel searchResultApplyMovieModel) {
        HBaseModel_MembersInjector.injectMGson(searchResultApplyMovieModel, (Gson) this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(searchResultApplyMovieModel, (Application) this.mApplicationProvider.get());
        injectMGson(searchResultApplyMovieModel, (Gson) this.mGsonProvider.get());
        injectMApplication(searchResultApplyMovieModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultApplyMovieModel searchResultApplyMovieModel, Gson gson) {
        searchResultApplyMovieModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultApplyMovieModel searchResultApplyMovieModel, Application application) {
        searchResultApplyMovieModel.mApplication = application;
    }
}
