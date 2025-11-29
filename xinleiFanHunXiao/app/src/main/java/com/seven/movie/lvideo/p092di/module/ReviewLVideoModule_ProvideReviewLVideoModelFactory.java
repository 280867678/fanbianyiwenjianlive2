package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract;
import com.seven.movie.lvideo.mvp.model.ReviewLVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.ReviewLVideoModule_ProvideReviewLVideoModelFactory */
/* loaded from: classes14.dex */
public final class ReviewLVideoModule_ProvideReviewLVideoModelFactory implements Factory<ReviewLVideoContract.Model> {
    private final Provider<ReviewLVideoModel> modelProvider;
    private final ReviewLVideoModule module;

    public ReviewLVideoModule_ProvideReviewLVideoModelFactory(ReviewLVideoModule reviewLVideoModule, Provider<ReviewLVideoModel> provider) {
        this.module = reviewLVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ReviewLVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ReviewLVideoContract.Model provideInstance(ReviewLVideoModule reviewLVideoModule, Provider<ReviewLVideoModel> provider) {
        return proxyProvideReviewLVideoModel(reviewLVideoModule, provider.get());
    }

    public static ReviewLVideoModule_ProvideReviewLVideoModelFactory create(ReviewLVideoModule reviewLVideoModule, Provider<ReviewLVideoModel> provider) {
        return new ReviewLVideoModule_ProvideReviewLVideoModelFactory(reviewLVideoModule, provider);
    }

    public static ReviewLVideoContract.Model proxyProvideReviewLVideoModel(ReviewLVideoModule reviewLVideoModule, ReviewLVideoModel reviewLVideoModel) {
        return (ReviewLVideoContract.Model) Preconditions.checkNotNull(reviewLVideoModule.provideReviewLVideoModel(reviewLVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
