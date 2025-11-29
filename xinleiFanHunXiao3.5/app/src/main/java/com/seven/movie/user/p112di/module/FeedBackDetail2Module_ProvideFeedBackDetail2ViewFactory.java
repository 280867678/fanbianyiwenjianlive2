package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackDetail2Contract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory implements Factory<FeedBackDetail2Contract.View> {
    private final FeedBackDetail2Module module;

    public FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory(FeedBackDetail2Module feedBackDetail2Module) {
        this.module = feedBackDetail2Module;
    }

    @Override // javax.inject.Provider
    public FeedBackDetail2Contract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackDetail2Contract.View provideInstance(FeedBackDetail2Module feedBackDetail2Module) {
        return proxyProvideFeedBackDetail2View(feedBackDetail2Module);
    }

    public static FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory create(FeedBackDetail2Module feedBackDetail2Module) {
        return new FeedBackDetail2Module_ProvideFeedBackDetail2ViewFactory(feedBackDetail2Module);
    }

    public static FeedBackDetail2Contract.View proxyProvideFeedBackDetail2View(FeedBackDetail2Module feedBackDetail2Module) {
        return (FeedBackDetail2Contract.View) Preconditions.checkNotNull(feedBackDetail2Module.provideFeedBackDetail2View(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
