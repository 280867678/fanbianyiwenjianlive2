package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackOrderModel_MembersInjector implements MembersInjector<FeedBackOrderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackOrderModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackOrderModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackOrderModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackOrderModel feedBackOrderModel) {
        HBaseModel_MembersInjector.injectMGson(feedBackOrderModel, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackOrderModel, this.mApplicationProvider.get());
        injectMGson(feedBackOrderModel, this.mGsonProvider.get());
        injectMApplication(feedBackOrderModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackOrderModel feedBackOrderModel, Gson gson) {
        feedBackOrderModel.mGson = gson;
    }

    public static void injectMApplication(FeedBackOrderModel feedBackOrderModel, Application application) {
        feedBackOrderModel.mApplication = application;
    }
}
