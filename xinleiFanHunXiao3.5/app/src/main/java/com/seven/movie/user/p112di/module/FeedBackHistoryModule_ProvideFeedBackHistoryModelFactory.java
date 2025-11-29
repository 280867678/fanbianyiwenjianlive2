package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackHistoryContract;
import com.seven.movie.user.mvp.model.FeedBackHistoryModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackHistoryModule_ProvideFeedBackHistoryModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackHistoryModule_ProvideFeedBackHistoryModelFactory implements Factory<FeedBackHistoryContract.Model> {
    private final Provider<FeedBackHistoryModel> modelProvider;
    private final FeedBackHistoryModule module;

    public FeedBackHistoryModule_ProvideFeedBackHistoryModelFactory(FeedBackHistoryModule feedBackHistoryModule, Provider<FeedBackHistoryModel> provider) {
        this.module = feedBackHistoryModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackHistoryContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackHistoryContract.Model provideInstance(FeedBackHistoryModule feedBackHistoryModule, Provider<FeedBackHistoryModel> provider) {
        return proxyProvideFeedBackHistoryModel(feedBackHistoryModule, provider.get());
    }

    public static FeedBackHistoryModule_ProvideFeedBackHistoryModelFactory create(FeedBackHistoryModule feedBackHistoryModule, Provider<FeedBackHistoryModel> provider) {
        return new FeedBackHistoryModule_ProvideFeedBackHistoryModelFactory(feedBackHistoryModule, provider);
    }

    public static FeedBackHistoryContract.Model proxyProvideFeedBackHistoryModel(FeedBackHistoryModule feedBackHistoryModule, FeedBackHistoryModel feedBackHistoryModel) {
        return (FeedBackHistoryContract.Model) Preconditions.checkNotNull(feedBackHistoryModule.provideFeedBackHistoryModel(feedBackHistoryModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
