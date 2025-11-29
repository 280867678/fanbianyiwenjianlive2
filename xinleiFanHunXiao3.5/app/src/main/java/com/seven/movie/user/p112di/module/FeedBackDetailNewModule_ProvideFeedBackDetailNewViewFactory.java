package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory implements Factory<FeedBackDetailNewContract.View> {
    private final FeedBackDetailNewModule module;

    public FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory(FeedBackDetailNewModule feedBackDetailNewModule) {
        this.module = feedBackDetailNewModule;
    }

    @Override // javax.inject.Provider
    public FeedBackDetailNewContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackDetailNewContract.View provideInstance(FeedBackDetailNewModule feedBackDetailNewModule) {
        return proxyProvideFeedBackDetailNewView(feedBackDetailNewModule);
    }

    public static FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory create(FeedBackDetailNewModule feedBackDetailNewModule) {
        return new FeedBackDetailNewModule_ProvideFeedBackDetailNewViewFactory(feedBackDetailNewModule);
    }

    public static FeedBackDetailNewContract.View proxyProvideFeedBackDetailNewView(FeedBackDetailNewModule feedBackDetailNewModule) {
        return (FeedBackDetailNewContract.View) Preconditions.checkNotNull(feedBackDetailNewModule.provideFeedBackDetailNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
