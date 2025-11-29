package com.seven.movie.cachemovie.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes9.dex */
public final class MyCacheModel_MembersInjector implements MembersInjector<MyCacheModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public MyCacheModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<MyCacheModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new MyCacheModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(MyCacheModel myCacheModel) {
        injectMGson(myCacheModel, this.mGsonProvider.get());
        injectMApplication(myCacheModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(MyCacheModel myCacheModel, Gson gson) {
        myCacheModel.mGson = gson;
    }

    public static void injectMApplication(MyCacheModel myCacheModel, Application application) {
        myCacheModel.mApplication = application;
    }
}
