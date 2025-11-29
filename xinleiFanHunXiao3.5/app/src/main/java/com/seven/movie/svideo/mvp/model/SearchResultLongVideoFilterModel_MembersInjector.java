package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes4.dex */
public final class SearchResultLongVideoFilterModel_MembersInjector implements MembersInjector<SearchResultLongVideoFilterModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultLongVideoFilterModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultLongVideoFilterModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultLongVideoFilterModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultLongVideoFilterModel searchResultLongVideoFilterModel) {
        injectMGson(searchResultLongVideoFilterModel, this.mGsonProvider.get());
        injectMApplication(searchResultLongVideoFilterModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultLongVideoFilterModel searchResultLongVideoFilterModel, Gson gson) {
        searchResultLongVideoFilterModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultLongVideoFilterModel searchResultLongVideoFilterModel, Application application) {
        searchResultLongVideoFilterModel.mApplication = application;
    }
}
