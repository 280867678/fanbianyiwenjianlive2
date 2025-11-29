package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackHistoryModel_MembersInjector implements MembersInjector<FeedBackHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackHistoryModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackHistoryModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackHistoryModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackHistoryModel feedBackHistoryModel) {
        HBaseModel_MembersInjector.injectMGson(feedBackHistoryModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackHistoryModel, this.mApplicationProvider.get());
        injectMGson(feedBackHistoryModel, this.mGsonProvider.get());
        injectMApplication(feedBackHistoryModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackHistoryModel feedBackHistoryModel, Gson gson) {
        feedBackHistoryModel.mGson = gson;
    }

    public static void injectMApplication(FeedBackHistoryModel feedBackHistoryModel, Application application) {
        feedBackHistoryModel.mApplication = application;
    }
}
