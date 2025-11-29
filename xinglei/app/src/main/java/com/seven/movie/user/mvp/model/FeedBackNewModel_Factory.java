package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackNewModel_Factory implements Factory<FeedBackNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackNewModel feedBackNewModel = new FeedBackNewModel(provider.get());
        HBaseModel_MembersInjector.injectMGson(feedBackNewModel, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackNewModel, provider3.get());
        FeedBackNewModel_MembersInjector.injectMGson(feedBackNewModel, provider2.get());
        FeedBackNewModel_MembersInjector.injectMApplication(feedBackNewModel, provider3.get());
        return feedBackNewModel;
    }

    public static FeedBackNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackNewModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackNewModel newFeedBackNewModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackNewModel(iRepositoryManager);
    }
}
