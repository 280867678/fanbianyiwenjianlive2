package com.seven.movie.game.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class SearchGameModel_MembersInjector implements MembersInjector<SearchGameModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SearchGameModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SearchGameModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SearchGameModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SearchGameModel searchGameModel) {
        injectMGson(searchGameModel, this.mGsonProvider.get());
        injectMApplication(searchGameModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SearchGameModel searchGameModel, Gson gson) {
        searchGameModel.mGson = gson;
    }

    public static void injectMApplication(SearchGameModel searchGameModel, Application application) {
        searchGameModel.mApplication = application;
    }
}
