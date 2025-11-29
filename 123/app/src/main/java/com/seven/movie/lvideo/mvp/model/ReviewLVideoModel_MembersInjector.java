package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import dagger.MembersInjector;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ReviewLVideoModel_MembersInjector implements MembersInjector<ReviewLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;

    public ReviewLVideoModel_MembersInjector(Provider<Gson> provider, Provider<Application> provider2) {
        this.mGsonProvider = provider;
        this.mApplicationProvider = provider2;
    }

    public static MembersInjector<ReviewLVideoModel> create(Provider<Gson> provider, Provider<Application> provider2) {
        return new ReviewLVideoModel_MembersInjector(provider, provider2);
    }

    public void injectMembers(ReviewLVideoModel reviewLVideoModel) {
        injectMGson(reviewLVideoModel, this.mGsonProvider.get());
        injectMApplication(reviewLVideoModel, this.mApplicationProvider.get());
    }

    public static void injectMGson(ReviewLVideoModel reviewLVideoModel, Gson gson) {
        reviewLVideoModel.mGson = gson;
    }

    public static void injectMApplication(ReviewLVideoModel reviewLVideoModel, Application application) {
        reviewLVideoModel.mApplication = application;
    }
}
