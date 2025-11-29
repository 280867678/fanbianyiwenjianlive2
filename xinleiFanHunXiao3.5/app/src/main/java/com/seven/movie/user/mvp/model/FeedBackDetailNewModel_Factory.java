package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackDetailNewModel_Factory implements Factory<FeedBackDetailNewModel> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackDetailNewModel_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailNewModel get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackDetailNewModel provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackDetailNewModel feedBackDetailNewModel = new FeedBackDetailNewModel(provider.get());
        FeedBackDetailNewModel_MembersInjector.injectMGson(feedBackDetailNewModel, provider2.get());
        FeedBackDetailNewModel_MembersInjector.injectMApplication(feedBackDetailNewModel, provider3.get());
        return feedBackDetailNewModel;
    }

    public static FeedBackDetailNewModel_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackDetailNewModel_Factory(provider, provider2, provider3);
    }

    public static FeedBackDetailNewModel newFeedBackDetailNewModel(IRepositoryManager iRepositoryManager) {
        return new FeedBackDetailNewModel(iRepositoryManager);
    }
}
