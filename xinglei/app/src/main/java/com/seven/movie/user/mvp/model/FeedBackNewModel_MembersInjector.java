package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackNewModel_MembersInjector implements MembersInjector<FeedBackNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackNewModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackNewModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackNewModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackNewModel feedBackNewModel) {
        HBaseModel_MembersInjector.injectMGson(feedBackNewModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackNewModel, this.mApplicationProvider.get());
        injectMGson(feedBackNewModel, this.mGsonProvider.get());
        injectMApplication(feedBackNewModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackNewModel feedBackNewModel, Gson gson) {
        feedBackNewModel.mGson = gson;
    }

    public static void injectMApplication(FeedBackNewModel feedBackNewModel, Application application) {
        feedBackNewModel.mApplication = application;
    }
}
