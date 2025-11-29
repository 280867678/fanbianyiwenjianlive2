package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.ReviewLVideoModule_ProvideReviewLVideoViewFactory */
/* loaded from: classes14.dex */
public final class ReviewLVideoModule_ProvideReviewLVideoViewFactory implements Factory<ReviewLVideoContract.View> {
    private final ReviewLVideoModule module;

    public ReviewLVideoModule_ProvideReviewLVideoViewFactory(ReviewLVideoModule reviewLVideoModule) {
        this.module = reviewLVideoModule;
    }

    @Override // javax.inject.Provider
    public ReviewLVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static ReviewLVideoContract.View provideInstance(ReviewLVideoModule reviewLVideoModule) {
        return proxyProvideReviewLVideoView(reviewLVideoModule);
    }

    public static ReviewLVideoModule_ProvideReviewLVideoViewFactory create(ReviewLVideoModule reviewLVideoModule) {
        return new ReviewLVideoModule_ProvideReviewLVideoViewFactory(reviewLVideoModule);
    }

    public static ReviewLVideoContract.View proxyProvideReviewLVideoView(ReviewLVideoModule reviewLVideoModule) {
        return (ReviewLVideoContract.View) Preconditions.checkNotNull(reviewLVideoModule.provideReviewLVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
