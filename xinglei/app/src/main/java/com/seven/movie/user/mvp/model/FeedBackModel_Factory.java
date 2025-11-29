package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackModel_Factory implements Factory<FeedBackModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackModel feedBackModel = new FeedBackModel(provider.get());
        FeedBackModel_MembersInjector.injectMGson(feedBackModel, provider2.get());
        FeedBackModel_MembersInjector.injectMApplication(feedBackModel, provider3.get());
        return feedBackModel;
    }

    public static FeedBackModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackModel newFeedBackModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackModel(iRepositoryManager);
    }
}
