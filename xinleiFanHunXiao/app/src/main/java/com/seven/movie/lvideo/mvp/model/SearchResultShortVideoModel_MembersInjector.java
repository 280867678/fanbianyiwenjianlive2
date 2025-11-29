package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class SearchResultShortVideoModel_MembersInjector implements MembersInjector<SearchResultShortVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultShortVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultShortVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultShortVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultShortVideoModel searchResultShortVideoModel) {
        injectMGson(searchResultShortVideoModel, this.mGsonProvider.get());
        injectMApplication(searchResultShortVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultShortVideoModel searchResultShortVideoModel, Gson gson) {
        searchResultShortVideoModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultShortVideoModel searchResultShortVideoModel, Application application) {
        searchResultShortVideoModel.mApplication = application;
    }
}
