package com.seven.movie.common.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes10.dex */
public final class HBaseModel_MembersInjector implements MembersInjector<HBaseModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public HBaseModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<HBaseModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new HBaseModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(HBaseModel hBaseModel) {
        injectMGson(hBaseModel, this.mGsonProvider.get());
        injectMApplication(hBaseModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(HBaseModel hBaseModel, Gson gson) {
        hBaseModel.mGson = gson;
    }

    public static void injectMApplication(HBaseModel hBaseModel, Application application) {
        hBaseModel.mApplication = application;
    }
}
