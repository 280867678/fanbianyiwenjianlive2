package com.seven.movie.lvideo.di.component;

import com.jess.arms.di.component.AppComponent;
import com.seven.movie.lvideo.di.module.ReviewLVideoModule;
import dagger.internal.Preconditions;

public final class DaggerReviewLVideoComponent$Builder {
    private AppComponent appComponent;
    private ReviewLVideoModule reviewLVideoModule;

    private DaggerReviewLVideoComponent$Builder() {
    }

    public ReviewLVideoComponent build() {
        String str = " must be set";
        StringBuilder stringBuilder;
        if (this.reviewLVideoModule == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(ReviewLVideoModule.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        } else if (this.appComponent != null) {
            return new DaggerReviewLVideoComponent(this, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(AppComponent.class.getCanonicalName());
            stringBuilder.append(str);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public DaggerReviewLVideoComponent$Builder reviewLVideoModule(ReviewLVideoModule reviewLVideoModule) {
        this.reviewLVideoModule = (ReviewLVideoModule) Preconditions.checkNotNull(reviewLVideoModule);
        return this;
    }

    public DaggerReviewLVideoComponent$Builder appComponent(AppComponent appComponent) {
        this.appComponent = (AppComponent) Preconditions.checkNotNull(appComponent);
        return this;
    }
}
