package com.seven.movie.user.p112di.module;

import com.seven.movie.user.mvp.contract.FeedBackOrder2Contract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.user.di.module.FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory */
/* loaded from: classes6.dex */
public final class FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory implements Factory<FeedBackOrder2Contract.View> {
    private final FeedBackOrder2Module module;

    public FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory(FeedBackOrder2Module feedBackOrder2Module) {
        this.module = feedBackOrder2Module;
    }

    @Override // javax.inject.Provider
    public FeedBackOrder2Contract.View get() {
        return provideInstance(this.module);
    }

    public static FeedBackOrder2Contract.View provideInstance(FeedBackOrder2Module feedBackOrder2Module) {
        return proxyProvideFeedBackOrder2View(feedBackOrder2Module);
    }

    public static FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory create(FeedBackOrder2Module feedBackOrder2Module) {
        return new FeedBackOrder2Module_ProvideFeedBackOrder2ViewFactory(feedBackOrder2Module);
    }

    public static FeedBackOrder2Contract.View proxyProvideFeedBackOrder2View(FeedBackOrder2Module feedBackOrder2Module) {
        return (FeedBackOrder2Contract.View) Preconditions.checkNotNull(feedBackOrder2Module.provideFeedBackOrder2View(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
