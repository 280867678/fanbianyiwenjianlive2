package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.ReviewLongVideoContract;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* renamed from: com.seven.movie.lvideo.di.module.ReviewLongVideoModule_ProvideReviewLongVideoViewFactory */
/* loaded from: classes14.dex */
public final class ReviewLongVideoModule_ProvideReviewLongVideoViewFactory implements Factory<ReviewLongVideoContract.View> {
    private final ReviewLongVideoModule module;

    public ReviewLongVideoModule_ProvideReviewLongVideoViewFactory(ReviewLongVideoModule reviewLongVideoModule) {
        this.module = reviewLongVideoModule;
    }

    @Override // javax.inject.Provider
    public ReviewLongVideoContract.View get() {
        return provideInstance(this.module);
    }

    public static ReviewLongVideoContract.View provideInstance(ReviewLongVideoModule reviewLongVideoModule) {
        return proxyProvideReviewLongVideoView(reviewLongVideoModule);
    }

    public static ReviewLongVideoModule_ProvideReviewLongVideoViewFactory create(ReviewLongVideoModule reviewLongVideoModule) {
        return new ReviewLongVideoModule_ProvideReviewLongVideoViewFactory(reviewLongVideoModule);
    }

    public static ReviewLongVideoContract.View proxyProvideReviewLongVideoView(ReviewLongVideoModule reviewLongVideoModule) {
        return (ReviewLongVideoContract.View) Preconditions.checkNotNull(reviewLongVideoModule.provideReviewLongVideoView(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
