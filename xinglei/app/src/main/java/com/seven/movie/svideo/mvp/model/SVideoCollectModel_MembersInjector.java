package com.seven.movie.svideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes5.dex */
public final class SVideoCollectModel_MembersInjector implements MembersInjector<SVideoCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SVideoCollectModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SVideoCollectModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SVideoCollectModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SVideoCollectModel sVideoCollectModel) {
        injectMGson(sVideoCollectModel, this.mGsonProvider.get());
        injectMApplication(sVideoCollectModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SVideoCollectModel sVideoCollectModel, Gson gson) {
        sVideoCollectModel.mGson = gson;
    }

    public static void injectMApplication(SVideoCollectModel sVideoCollectModel, Application application) {
        sVideoCollectModel.mApplication = application;
    }
}
