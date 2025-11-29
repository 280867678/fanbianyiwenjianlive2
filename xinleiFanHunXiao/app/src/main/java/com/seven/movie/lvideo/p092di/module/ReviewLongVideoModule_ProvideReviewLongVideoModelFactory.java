package com.seven.movie.lvideo.p092di.module;

import com.seven.movie.lvideo.mvp.contract.ReviewLongVideoContract;
import com.seven.movie.lvideo.mvp.model.ReviewLongVideoModel;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.seven.movie.lvideo.di.module.ReviewLongVideoModule_ProvideReviewLongVideoModelFactory */
/* loaded from: classes14.dex */
public final class ReviewLongVideoModule_ProvideReviewLongVideoModelFactory implements Factory<ReviewLongVideoContract.Model> {
    private final Provider<ReviewLongVideoModel> modelProvider;
    private final ReviewLongVideoModule module;

    public ReviewLongVideoModule_ProvideReviewLongVideoModelFactory(ReviewLongVideoModule reviewLongVideoModule, Provider<ReviewLongVideoModel> provider) {
        this.module = reviewLongVideoModule;
        this.modelProvider = provider;
    }

    @Override // javax.inject.Provider
    public ReviewLongVideoContract.Model get() {
        return provideInstance(this.module, this.modelProvider);
    }

    public static ReviewLongVideoContract.Model provideInstance(ReviewLongVideoModule reviewLongVideoModule, Provider<ReviewLongVideoModel> provider) {
        return proxyProvideReviewLongVideoModel(reviewLongVideoModule, provider.get());
    }

    public static ReviewLongVideoModule_ProvideReviewLongVideoModelFactory create(ReviewLongVideoModule reviewLongVideoModule, Provider<ReviewLongVideoModel> provider) {
        return new ReviewLongVideoModule_ProvideReviewLongVideoModelFactory(reviewLongVideoModule, provider);
    }

    public static ReviewLongVideoContract.Model proxyProvideReviewLongVideoModel(ReviewLongVideoModule reviewLongVideoModule, ReviewLongVideoModel reviewLongVideoModel) {
        return (ReviewLongVideoContract.Model) Preconditions.checkNotNull(reviewLongVideoModule.provideReviewLongVideoModel(reviewLongVideoModel), "Cannot return null from a non-@Nullable @Provides method");
    }
}
