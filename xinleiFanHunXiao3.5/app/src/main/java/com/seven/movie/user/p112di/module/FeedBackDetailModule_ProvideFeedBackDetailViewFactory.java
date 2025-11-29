package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetailContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetailModule_ProvideFeedBackDetailViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetailModule_ProvideFeedBackDetailViewFactory implements Factory<FeedBackDetailContract.View> {
    private final FeedBackDetailModule module;

    public FeedBackDetailModule_ProvideFeedBackDetailViewFactory(FeedBackDetailModule feedBackDetailModule) {
        this.module = feedBackDetailModule;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackDetailContract.View provideInstance(FeedBackDetailModule feedBackDetailModule) {
        return proxyProvideFeedBackDetailView(feedBackDetailModule);
    }

    public static FeedBackDetailModule_ProvideFeedBackDetailViewFactory create(FeedBackDetailModule feedBackDetailModule) {
        return new FeedBackDetailModule_ProvideFeedBackDetailViewFactory(feedBackDetailModule);
    }

    public static FeedBackDetailContract.View proxyProvideFeedBackDetailView(FeedBackDetailModule feedBackDetailModule) {
        return (FeedBackDetailContract.View) Preconditions.checkNotNull(feedBackDetailModule.provideFeedBackDetailView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
