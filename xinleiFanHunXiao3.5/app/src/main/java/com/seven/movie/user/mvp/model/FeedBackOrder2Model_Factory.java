package com.seven.movie.user.mvp.model;

import android.app.Application;
import com.google.gson.Gson;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes6.dex */
public final class FeedBackOrder2Model_Factory implements Factory<FeedBackOrder2Model> {
    private final Provider<Application> mApplicationProvider;
    private final Provider<Gson> mGsonProvider;
    private final Provider<IRepositoryManager> repositoryManagerProvider;

    public FeedBackOrder2Model_Factory(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        this.repositoryManagerProvider = provider;
        this.mGsonProvider = provider2;
        this.mApplicationProvider = provider3;
    }

    @Override // javax.inject.Provider
    public FeedBackOrder2Model get() {
        return provideInstance(this.repositoryManagerProvider, this.mGsonProvider, this.mApplicationProvider);
    }

    public static FeedBackOrder2Model provideInstance(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        FeedBackOrder2Model feedBackOrder2Model = new FeedBackOrder2Model(provider.get());
        HBaseModel_MembersInjector.injectMGson(feedBackOrder2Model, provider2.get());
        HBaseModel_MembersInjector.injectMApplication(feedBackOrder2Model, provider3.get());
        FeedBackOrder2Model_MembersInjector.injectMGson(feedBackOrder2Model, provider2.get());
        FeedBackOrder2Model_MembersInjector.injectMApplication(feedBackOrder2Model, provider3.get());
        return feedBackOrder2Model;
    }

    public static FeedBackOrder2Model_Factory create(Provider<IRepositoryManager> provider, Provider<Gson> provider2, Provider<Application> provider3) {
        return new FeedBackOrder2Model_Factory(provider, provider2, provider3);
    }

    public static FeedBackOrder2Model newFeedBackOrder2Model(IRepositoryManager iRepositoryManager) {
        return new FeedBackOrder2Model(iRepositoryManager);
    }
}
