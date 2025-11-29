package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class UpLongVideoModel_MembersInjector implements MembersInjector<UpLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public UpLongVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<UpLongVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new UpLongVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(UpLongVideoModel upLongVideoModel) {
        injectMGson(upLongVideoModel, this.mGsonProvider.get());
        injectMApplication(upLongVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(UpLongVideoModel upLongVideoModel, Gson gson) {
        upLongVideoModel.mGson = gson;
    }

    public static void injectMApplication(UpLongVideoModel upLongVideoModel, Application application) {
        upLongVideoModel.mApplication = application;
    }
}
