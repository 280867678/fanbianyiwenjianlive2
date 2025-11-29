package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackModel_MembersInjector implements MembersInjector<FeedBackModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackModel feedBackModel) {
        injectMGson(feedBackModel, this.mGsonProvider.get());
        injectMApplication(feedBackModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackModel feedBackModel, Gson gson) {
        feedBackModel.mGson = gson;
    }

    public static void injectMApplication(FeedBackModel feedBackModel, Application application) {
        feedBackModel.mApplication = application;
    }
}
