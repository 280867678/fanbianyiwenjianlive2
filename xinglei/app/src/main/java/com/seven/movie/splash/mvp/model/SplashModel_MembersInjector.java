package com.seven.movie.splash.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SplashModel_MembersInjector implements MembersInjector<SplashModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SplashModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SplashModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SplashModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SplashModel splashModel) {
        HBaseModel_MembersInjector.injectMGson(splashModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(splashModel, this.mApplicationProvider.get());
    }
}
