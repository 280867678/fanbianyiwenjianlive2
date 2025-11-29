package com.seven.movie.search.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SearchResultNewModel_MembersInjector implements MembersInjector<SearchResultNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchResultNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchResultNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchResultNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchResultNewModel searchResultNewModel) {
        injectMGson(searchResultNewModel, this.mGsonProvider.get());
        injectMApplication(searchResultNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchResultNewModel searchResultNewModel, Gson gson) {
        searchResultNewModel.mGson = gson;
    }

    public static void injectMApplication(SearchResultNewModel searchResultNewModel, Application application) {
        searchResultNewModel.mApplication = application;
    }
}
