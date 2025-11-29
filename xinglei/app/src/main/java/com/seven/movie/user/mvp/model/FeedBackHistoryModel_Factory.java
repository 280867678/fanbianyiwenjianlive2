package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackHistoryModel_Factory implements Factory<FeedBackHistoryModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackHistoryModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackHistoryModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackHistoryModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackHistoryModel feedBackHistoryModel = new FeedBackHistoryModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(feedBackHistoryModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackHistoryModel, provider3.get());
        FeedBackHistoryModel_MembersInjector.injectMGson(feedBackHistoryModel, provider2.get());
        FeedBackHistoryModel_MembersInjector.injectMApplication(feedBackHistoryModel, provider3.get());
        return feedBackHistoryModel;
    }

    public static FeedBackHistoryModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackHistoryModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackHistoryModel newFeedBackHistoryModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackHistoryModel(iRepositoryManager);
    }
}
