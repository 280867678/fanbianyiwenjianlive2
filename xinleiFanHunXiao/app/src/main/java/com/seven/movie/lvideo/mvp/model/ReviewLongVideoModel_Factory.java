package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ReviewLongVideoModel_Factory implements Factory<ReviewLongVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ReviewLongVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ReviewLongVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ReviewLongVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ReviewLongVideoModel reviewLongVideoModel = new ReviewLongVideoModel(provider.get());
        ReviewLongVideoModel_MembersInjector.injectMGson(reviewLongVideoModel, provider2.get());
        ReviewLongVideoModel_MembersInjector.injectMApplication(reviewLongVideoModel, provider3.get());
        return reviewLongVideoModel;
    }

    public static ReviewLongVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ReviewLongVideoModel_Factory(provider, provider2, provider3);
    }

    public static ReviewLongVideoModel newReviewLongVideoModel(IRepositoryManager iRepositoryManager) {
        return new ReviewLongVideoModel(iRepositoryManager);
    }
}
