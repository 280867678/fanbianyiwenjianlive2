package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import com.seven.movie.user.mvp.model.FeedBackDetailModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetailModule_ProvideFeedBackDetailModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetailModule_ProvideFeedBackDetailModelFactory implements Factory<FeedBackDetailContract.Model> {
    private final Provider<FeedBackDetailModel> modelProvider;
    private final FeedBackDetailModule module;

    public FeedBackDetailModule_ProvideFeedBackDetailModelFactory(FeedBackDetailModule feedBackDetailModule, Provider<FeedBackDetailModel> provider) {
        this.module = feedBackDetailModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackDetailContract.Model provideInstance(FeedBackDetailModule feedBackDetailModule, Provider<FeedBackDetailModel> provider) {
        return proxyProvideFeedBackDetailModel(feedBackDetailModule, provider.get());
    }

    public static FeedBackDetailModule_ProvideFeedBackDetailModelFactory create(FeedBackDetailModule feedBackDetailModule, Provider<FeedBackDetailModel> provider) {
        return new FeedBackDetailModule_ProvideFeedBackDetailModelFactory(feedBackDetailModule, provider);
    }

    public static FeedBackDetailContract.Model proxyProvideFeedBackDetailModel(FeedBackDetailModule feedBackDetailModule, FeedBackDetailModel feedBackDetailModel) {
        return (FeedBackDetailContract.Model) Preconditions.checkNotNull(feedBackDetailModule.provideFeedBackDetailModel(feedBackDetailModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
