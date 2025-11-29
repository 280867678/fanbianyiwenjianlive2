package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class SearchResultUserModel_MembersInjector implements MembersInjector<SearchResultUserModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultUserModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultUserModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultUserModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultUserModel searchResultUserModel) {
        injectMGson(searchResultUserModel, this.mGsonProvider.get());
        injectMApplication(searchResultUserModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultUserModel searchResultUserModel, Gson gson) {
        searchResultUserModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultUserModel searchResultUserModel, Application application) {
        searchResultUserModel.mApplication = application;
    }
}
