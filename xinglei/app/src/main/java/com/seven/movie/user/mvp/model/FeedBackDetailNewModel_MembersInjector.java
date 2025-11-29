package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackDetailNewModel_MembersInjector implements MembersInjector<FeedBackDetailNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackDetailNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackDetailNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackDetailNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackDetailNewModel feedBackDetailNewModel) {
        injectMGson(feedBackDetailNewModel, this.mGsonProvider.get());
        injectMApplication(feedBackDetailNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackDetailNewModel feedBackDetailNewModel, Gson gson) {
        feedBackDetailNewModel.mGson = gson;
    }

    public static void injectMApplication(FeedBackDetailNewModel feedBackDetailNewModel, Application application) {
        feedBackDetailNewModel.mApplication = application;
    }
}
