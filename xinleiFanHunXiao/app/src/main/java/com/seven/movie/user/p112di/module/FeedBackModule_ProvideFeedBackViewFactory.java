package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackModule_ProvideFeedBackViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackModule_ProvideFeedBackViewFactory implements Factory<FeedBackContract.View> {
    private final FeedBackModule module;

    public FeedBackModule_ProvideFeedBackViewFactory(FeedBackModule feedBackModule) {
        this.module = feedBackModule;
    }

    @Override // javax.inject.Provider
    public FeedBackContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackContract.View provideInstance(FeedBackModule feedBackModule) {
        return proxyProvideFeedBackView(feedBackModule);
    }

    public static FeedBackModule_ProvideFeedBackViewFactory create(FeedBackModule feedBackModule) {
        return new FeedBackModule_ProvideFeedBackViewFactory(feedBackModule);
    }

    public static FeedBackContract.View proxyProvideFeedBackView(FeedBackModule feedBackModule) {
        return (FeedBackContract.View) Preconditions.checkNotNull(feedBackModule.provideFeedBackView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
