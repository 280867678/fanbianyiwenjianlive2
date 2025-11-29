package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressCollectModel_MembersInjector implements MembersInjector<ActressCollectModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ActressCollectModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ActressCollectModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ActressCollectModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ActressCollectModel actressCollectModel) {
        injectMGson(actressCollectModel, this.mGsonProvider.get());
        injectMApplication(actressCollectModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ActressCollectModel actressCollectModel, Gson gson) {
        actressCollectModel.mGson = gson;
    }

    public static void injectMApplication(ActressCollectModel actressCollectModel, Application application) {
        actressCollectModel.mApplication = application;
    }
}
