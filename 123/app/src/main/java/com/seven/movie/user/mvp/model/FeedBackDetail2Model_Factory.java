package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackDetail2Model_Factory implements Factory<FeedBackDetail2Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackDetail2Model_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackDetail2Model get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackDetail2Model provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackDetail2Model feedBackDetail2Model = new FeedBackDetail2Model(provider.get());
        HBaseModel_MembersInjector.injectMGson(feedBackDetail2Model, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackDetail2Model, provider3.get());
        FeedBackDetail2Model_MembersInjector.injectMGson(feedBackDetail2Model, provider2.get());
        FeedBackDetail2Model_MembersInjector.injectMApplication(feedBackDetail2Model, provider3.get());
        return feedBackDetail2Model;
    }

    public static FeedBackDetail2Model_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackDetail2Model_Factory(provider, provider2, provider3);
    }

    public static FeedBackDetail2Model newFeedBackDetail2Model(IRepositoryManager iRepositoryManager) {
        return new FeedBackDetail2Model(iRepositoryManager);
    }
}
