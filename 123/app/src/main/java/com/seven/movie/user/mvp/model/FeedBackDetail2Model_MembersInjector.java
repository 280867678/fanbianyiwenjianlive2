package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackDetail2Model_MembersInjector implements MembersInjector<FeedBackDetail2Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackDetail2Model_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackDetail2Model> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackDetail2Model_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackDetail2Model feedBackDetail2Model) {
        HBaseModel_MembersInjector.injectMGson(feedBackDetail2Model, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackDetail2Model, this.mApplicationProvider.get());
        injectMGson(feedBackDetail2Model, this.mGsonProvider.get());
        injectMApplication(feedBackDetail2Model, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackDetail2Model feedBackDetail2Model, Gson gson) {
        feedBackDetail2Model.mGson = gson;
    }

    public static void injectMApplication(FeedBackDetail2Model feedBackDetail2Model, Application application) {
        feedBackDetail2Model.mApplication = application;
    }
}
