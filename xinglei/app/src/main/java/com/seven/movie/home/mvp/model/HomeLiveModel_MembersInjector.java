package com.seven.movie.home.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes12.dex */
public final class HomeLiveModel_MembersInjector implements MembersInjector<HomeLiveModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HomeLiveModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HomeLiveModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HomeLiveModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HomeLiveModel homeLiveModel) {
        injectMGson(homeLiveModel, this.mGsonProvider.get());
        injectMApplication(homeLiveModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(HomeLiveModel homeLiveModel, Gson gson) {
        homeLiveModel.mGson = gson;
    }

    public static void injectMApplication(HomeLiveModel homeLiveModel, Application application) {
        homeLiveModel.mApplication = application;
    }
}
