package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackOrderModel_Factory implements Factory<FeedBackOrderModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackOrderModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackOrderModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackOrderModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackOrderModel feedBackOrderModel = new FeedBackOrderModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(feedBackOrderModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackOrderModel, provider3.get());
        FeedBackOrderModel_MembersInjector.injectMGson(feedBackOrderModel, provider2.get());
        FeedBackOrderModel_MembersInjector.injectMApplication(feedBackOrderModel, provider3.get());
        return feedBackOrderModel;
    }

    public static FeedBackOrderModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackOrderModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackOrderModel newFeedBackOrderModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackOrderModel(iRepositoryManager);
    }
}
