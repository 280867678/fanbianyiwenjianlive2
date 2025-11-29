package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackDetailModel_Factory implements Factory<FeedBackDetailModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackDetailModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackDetailModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackDetailModel feedBackDetailModel = new FeedBackDetailModel(provider.get());
        FeedBackDetailModel_MembersInjector.injectMGson(feedBackDetailModel, provider2.get());
        FeedBackDetailModel_MembersInjector.injectMApplication(feedBackDetailModel, provider3.get());
        return feedBackDetailModel;
    }

    public static FeedBackDetailModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackDetailModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackDetailModel newFeedBackDetailModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackDetailModel(iRepositoryManager);
    }
}
