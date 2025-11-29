package com.seven.movie.lvideo.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes14.dex */
public final class ReviewLVideoModel_Factory implements Factory<ReviewLVideoModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public ReviewLVideoModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public ReviewLVideoModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static ReviewLVideoModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        ReviewLVideoModel reviewLVideoModel = new ReviewLVideoModel(provider.get());
        ReviewLVideoModel_MembersInjector.injectMGson(reviewLVideoModel, provider2.get());
        ReviewLVideoModel_MembersInjector.injectMApplication(reviewLVideoModel, provider3.get());
        return reviewLVideoModel;
    }

    public static ReviewLVideoModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new ReviewLVideoModel_Factory(provider, provider2, provider3);
    }

    public static ReviewLVideoModel newReviewLVideoModel(IRepositoryManager iRepositoryManager) {
        return new ReviewLVideoModel(iRepositoryManager);
    }
}
