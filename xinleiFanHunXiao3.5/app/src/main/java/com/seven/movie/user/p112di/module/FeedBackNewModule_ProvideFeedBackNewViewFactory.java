package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackNewContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackNewModule_ProvideFeedBackNewViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackNewModule_ProvideFeedBackNewViewFactory implements Factory<FeedBackNewContract.View> {
    private final FeedBackNewModule module;

    public FeedBackNewModule_ProvideFeedBackNewViewFactory(FeedBackNewModule feedBackNewModule) {
        this.module = feedBackNewModule;
    }

    @Override // javax.inject.Provider
    public FeedBackNewContract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackNewContract.View provideInstance(FeedBackNewModule feedBackNewModule) {
        return proxyProvideFeedBackNewView(feedBackNewModule);
    }

    public static FeedBackNewModule_ProvideFeedBackNewViewFactory create(FeedBackNewModule feedBackNewModule) {
        return new FeedBackNewModule_ProvideFeedBackNewViewFactory(feedBackNewModule);
    }

    public static FeedBackNewContract.View proxyProvideFeedBackNewView(FeedBackNewModule feedBackNewModule) {
        return (FeedBackNewContract.View) Preconditions.checkNotNull(feedBackNewModule.provideFeedBackNewView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
