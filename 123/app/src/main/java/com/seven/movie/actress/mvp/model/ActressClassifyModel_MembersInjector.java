package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressClassifyModel_MembersInjector implements MembersInjector<ActressClassifyModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ActressClassifyModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ActressClassifyModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ActressClassifyModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ActressClassifyModel actressClassifyModel) {
        injectMGson(actressClassifyModel, this.mGsonProvider.get());
        injectMApplication(actressClassifyModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ActressClassifyModel actressClassifyModel, Gson gson) {
        actressClassifyModel.mGson = gson;
    }

    public static void injectMApplication(ActressClassifyModel actressClassifyModel, Application application) {
        actressClassifyModel.mApplication = application;
    }
}
