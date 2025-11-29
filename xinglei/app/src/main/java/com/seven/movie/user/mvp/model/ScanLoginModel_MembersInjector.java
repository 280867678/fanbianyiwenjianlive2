package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ScanLoginModel_MembersInjector implements MembersInjector<ScanLoginModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ScanLoginModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ScanLoginModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ScanLoginModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ScanLoginModel scanLoginModel) {
        injectMGson(scanLoginModel, this.mGsonProvider.get());
        injectMApplication(scanLoginModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ScanLoginModel scanLoginModel, Gson gson) {
        scanLoginModel.mGson = gson;
    }

    public static void injectMApplication(ScanLoginModel scanLoginModel, Application application) {
        scanLoginModel.mApplication = application;
    }
}
