package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackOrder2Model_MembersInjector implements MembersInjector<FeedBackOrder2Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public FeedBackOrder2Model_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<FeedBackOrder2Model> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new FeedBackOrder2Model_MembersInjector(provider, provider2);
    }

    public void injectMembers(FeedBackOrder2Model feedBackOrder2Model) {
        HBaseModel_MembersInjector.injectMGson(feedBackOrder2Model, this.mGsonProvider.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackOrder2Model, this.mApplicationProvider.get());
        injectMGson(feedBackOrder2Model, this.mGsonProvider.get());
        injectMApplication(feedBackOrder2Model, this.mApplicationProvider.get());
    }

    public static void injectMGson(FeedBackOrder2Model feedBackOrder2Model, Gson gson) {
        feedBackOrder2Model.mGson = gson;
    }

    public static void injectMApplication(FeedBackOrder2Model feedBackOrder2Model, Application application) {
        feedBackOrder2Model.mApplication = application;
    }
}
