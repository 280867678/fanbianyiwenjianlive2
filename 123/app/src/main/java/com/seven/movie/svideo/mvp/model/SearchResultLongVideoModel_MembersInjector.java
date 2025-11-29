package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SearchResultLongVideoModel_MembersInjector implements MembersInjector<SearchResultLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultLongVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultLongVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultLongVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultLongVideoModel searchResultLongVideoModel) {
        injectMGson(searchResultLongVideoModel, this.mGsonProvider.get());
        injectMApplication(searchResultLongVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultLongVideoModel searchResultLongVideoModel, Gson gson) {
        searchResultLongVideoModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultLongVideoModel searchResultLongVideoModel, Application application) {
        searchResultLongVideoModel.mApplication = application;
    }
}
