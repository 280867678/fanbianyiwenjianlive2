package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import com.seven.movie.user.mvp.model.FeedBackOrderModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.user.di.module.FeedBackOrderModule_ProvideFeedBackOrderModelFactory */
/* loaded from: classes6.dex */
public final class FeedBackOrderModule_ProvideFeedBackOrderModelFactory implements Factory<FeedBackOrderContract.Model> {
    private final Provider<FeedBackOrderModel> modelProvider;
    private final FeedBackOrderModule module;

    public FeedBackOrderModule_ProvideFeedBackOrderModelFactory(FeedBackOrderModule feedBackOrderModule, Provider<FeedBackOrderModel> provider) {
        this.module = feedBackOrderModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public FeedBackOrderContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static FeedBackOrderContract.Model provideInstance(FeedBackOrderModule feedBackOrderModule, Provider<FeedBackOrderModel> provider) {
        return proxyProvideFeedBackOrderModel(feedBackOrderModule, provider.get());
    }

    public static FeedBackOrderModule_ProvideFeedBackOrderModelFactory create(FeedBackOrderModule feedBackOrderModule, Provider<FeedBackOrderModel> provider) {
        return new FeedBackOrderModule_ProvideFeedBackOrderModelFactory(feedBackOrderModule, provider);
    }

    public static FeedBackOrderContract.Model proxyProvideFeedBackOrderModel(FeedBackOrderModule feedBackOrderModule, FeedBackOrderModel feedBackOrderModel) {
        return (FeedBackOrderContract.Model) Preconditions.checkNotNull(feedBackOrderModule.provideFeedBackOrderModel(feedBackOrderModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
