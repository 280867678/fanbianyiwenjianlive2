package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressInfoModel_MembersInjector implements MembersInjector<ActressInfoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ActressInfoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ActressInfoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ActressInfoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ActressInfoModel actressInfoModel) {
        injectMGson(actressInfoModel, this.mGsonProvider.get());
        injectMApplication(actressInfoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ActressInfoModel actressInfoModel, Gson gson) {
        actressInfoModel.mGson = gson;
    }

    public static void injectMApplication(ActressInfoModel actressInfoModel, Application application) {
        actressInfoModel.mApplication = application;
    }
}
