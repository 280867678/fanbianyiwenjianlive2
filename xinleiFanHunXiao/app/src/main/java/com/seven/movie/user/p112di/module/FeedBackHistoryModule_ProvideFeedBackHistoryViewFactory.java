package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackHistoryContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackHistoryModule_ProvideFeedBackHistoryViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackHistoryModule_ProvideFeedBackHistoryViewFactory implements Factory<FeedBackHistoryContract.View> {
    private final FeedBackHistoryModule module;

    public FeedBackHistoryModule_ProvideFeedBackHistoryViewFactory(FeedBackHistoryModule feedBackHistoryModule) {
        this.module = feedBackHistoryModule;
    }

    @Override // javax.inject.Provider
    public FeedBackHistoryContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackHistoryContract.View provideInstance(FeedBackHistoryModule feedBackHistoryModule) {
        return proxyProvideFeedBackHistoryView(feedBackHistoryModule);
    }

    public static FeedBackHistoryModule_ProvideFeedBackHistoryViewFactory create(FeedBackHistoryModule feedBackHistoryModule) {
        return new FeedBackHistoryModule_ProvideFeedBackHistoryViewFactory(feedBackHistoryModule);
    }

    public static FeedBackHistoryContract.View proxyProvideFeedBackHistoryView(FeedBackHistoryModule feedBackHistoryModule) {
        return (FeedBackHistoryContract.View) Preconditions.checkNotNull(feedBackHistoryModule.provideFeedBackHistoryView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
