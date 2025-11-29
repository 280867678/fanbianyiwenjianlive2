package com.seven.movie.user.di.module;

import com.seven.movie.user.mvp.contract.FeedBackOrderContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes6.dex */
public final class FeedBackOrderModule_ProvideFeedBackOrderViewFactory implements Factory<FeedBackOrderContract.View> {
    private final FeedBackOrderModule module;

    public FeedBackOrderModule_ProvideFeedBackOrderViewFactory(FeedBackOrderModule feedBackOrderModule) {
        this.module = feedBackOrderModule;
    }

    @Override // javax.inject.Provider
    public FeedBackOrderContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackOrderContract.View provideInstance(FeedBackOrderModule feedBackOrderModule) {
        return proxyProvideFeedBackOrderView(feedBackOrderModule);
    }

    public static FeedBackOrderModule_ProvideFeedBackOrderViewFactory create(FeedBackOrderModule feedBackOrderModule) {
        return new FeedBackOrderModule_ProvideFeedBackOrderViewFactory(feedBackOrderModule);
    }

    public static FeedBackOrderContract.View proxyProvideFeedBackOrderView(FeedBackOrderModule feedBackOrderModule) {
        return (FeedBackOrderContract.View) Preconditions.checkNotNull(feedBackOrderModule.provideFeedBackOrderView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
