package com.seven.movie.actress.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes8.dex */
public final class ActressInfoNewModel_MembersInjector implements MembersInjector<ActressInfoNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ActressInfoNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ActressInfoNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ActressInfoNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ActressInfoNewModel actressInfoNewModel) {
        injectMGson(actressInfoNewModel, this.mGsonProvider.get());
        injectMApplication(actressInfoNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ActressInfoNewModel actressInfoNewModel, Gson gson) {
        actressInfoNewModel.mGson = gson;
    }

    public static void injectMApplication(ActressInfoNewModel actressInfoNewModel, Application application) {
        actressInfoNewModel.mApplication = application;
    }
}
