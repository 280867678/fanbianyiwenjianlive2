package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class ScanIdentifyCardModel_MembersInjector implements MembersInjector<ScanIdentifyCardModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ScanIdentifyCardModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ScanIdentifyCardModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ScanIdentifyCardModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ScanIdentifyCardModel scanIdentifyCardModel) {
        injectMGson(scanIdentifyCardModel, this.mGsonProvider.get());
        injectMApplication(scanIdentifyCardModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ScanIdentifyCardModel scanIdentifyCardModel, Gson gson) {
        scanIdentifyCardModel.mGson = gson;
    }

    public static void injectMApplication(ScanIdentifyCardModel scanIdentifyCardModel, Application application) {
        scanIdentifyCardModel.mApplication = application;
    }
}
