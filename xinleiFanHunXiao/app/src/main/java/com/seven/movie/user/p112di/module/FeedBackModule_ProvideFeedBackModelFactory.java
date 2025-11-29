package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackContract;
import com.seven.movie.user.mvp.model.FeedBackModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackModule_ProvideFeedBackModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackModule_ProvideFeedBackModelFactory implements Factory<FeedBackContract.Model> {
    private final Provider<FeedBackModel> modelProvider;
    private final FeedBackModule module;

    public FeedBackModule_ProvideFeedBackModelFactory(FeedBackModule feedBackModule, Provider<FeedBackModel> provider) {
        this.module = feedBackModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackContract.Model provideInstance(FeedBackModule feedBackModule, Provider<FeedBackModel> provider) {
        return proxyProvideFeedBackModel(feedBackModule, provider.get());
    }

    public static FeedBackModule_ProvideFeedBackModelFactory create(FeedBackModule feedBackModule, Provider<FeedBackModel> provider) {
        return new FeedBackModule_ProvideFeedBackModelFactory(feedBackModule, provider);
    }

    public static FeedBackContract.Model proxyProvideFeedBackModel(FeedBackModule feedBackModule, FeedBackModel feedBackModel) {
        return (FeedBackContract.Model) Preconditions.checkNotNull(feedBackModule.provideFeedBackModel(feedBackModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
