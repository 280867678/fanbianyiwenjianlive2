package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomeContentModel_MembersInjector implements MembersInjector<HomeContentModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HomeContentModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HomeContentModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HomeContentModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HomeContentModel homeContentModel) {
        injectMGson(homeContentModel, (Gson) this.mGsonProvider.get());
        injectMApplication(homeContentModel, (Application) this.mApplicationProvider.get());
    }

    public static void injectMGson(HomeContentModel homeContentModel, Gson gson) {
        homeContentModel.mGson = gson;
    }

    public static void injectMApplication(HomeContentModel homeContentModel, Application application) {
        homeContentModel.mApplication = application;
    }
}
