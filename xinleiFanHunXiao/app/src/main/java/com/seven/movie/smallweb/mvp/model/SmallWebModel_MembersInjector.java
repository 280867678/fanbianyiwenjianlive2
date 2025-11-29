package com.seven.movie.smallweb.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class SmallWebModel_MembersInjector implements MembersInjector<SmallWebModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public SmallWebModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<SmallWebModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new SmallWebModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(SmallWebModel smallWebModel) {
        injectMGson(smallWebModel, this.mGsonProvider.get());
        injectMApplication(smallWebModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(SmallWebModel smallWebModel, Gson gson) {
        smallWebModel.mGson = gson;
    }

    public static void injectMApplication(SmallWebModel smallWebModel, Application application) {
        smallWebModel.mApplication = application;
    }
}
