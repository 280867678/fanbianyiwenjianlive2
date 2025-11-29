package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ClearCacheModel_MembersInjector implements MembersInjector<ClearCacheModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ClearCacheModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ClearCacheModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ClearCacheModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ClearCacheModel clearCacheModel) {
        injectMGson(clearCacheModel, this.mGsonProvider.get());
        injectMApplication(clearCacheModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ClearCacheModel clearCacheModel, Gson gson) {
        clearCacheModel.mGson = gson;
    }

    public static void injectMApplication(ClearCacheModel clearCacheModel, Application application) {
        clearCacheModel.mApplication = application;
    }
}
