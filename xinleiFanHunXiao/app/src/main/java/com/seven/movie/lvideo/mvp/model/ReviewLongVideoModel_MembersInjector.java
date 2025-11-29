package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ReviewLongVideoModel_MembersInjector implements MembersInjector<ReviewLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ReviewLongVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ReviewLongVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ReviewLongVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ReviewLongVideoModel reviewLongVideoModel) {
        injectMGson(reviewLongVideoModel, this.mGsonProvider.get());
        injectMApplication(reviewLongVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ReviewLongVideoModel reviewLongVideoModel, Gson gson) {
        reviewLongVideoModel.mGson = gson;
    }

    public static void injectMApplication(ReviewLongVideoModel reviewLongVideoModel, Application application) {
        reviewLongVideoModel.mApplication = application;
    }
}
