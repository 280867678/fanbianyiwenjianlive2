package com.seven.movie.lvideo.di.module;

import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReviewLVideoContract$View;
import com.seven.movie.lvideo.mvp.model.ReviewLVideoModel;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0003H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/seven/movie/lvideo/di/module/ReviewLVideoModule;", "", "view", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;", "(Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$View;)V", "provideReviewLVideoModel", "Lcom/seven/movie/lvideo/mvp/contract/ReviewLVideoContract$Model;", "model", "Lcom/seven/movie/lvideo/mvp/model/ReviewLVideoModel;", "provideReviewLVideoView", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Module
public final class ReviewLVideoModule {
    private final ReviewLVideoContract$View view;

    @ActivityScope
    @NotNull
    @Provides
    public final ReviewLVideoContract$Model provideReviewLVideoModel(@NotNull ReviewLVideoModel reviewLVideoModel) {
        Intrinsics.checkNotNullParameter(reviewLVideoModel, "model");
        return reviewLVideoModel;
    }

    public ReviewLVideoModule(@NotNull ReviewLVideoContract$View reviewLVideoContract$View) {
        Intrinsics.checkNotNullParameter(reviewLVideoContract$View, "view");
        this.view = reviewLVideoContract$View;
    }

    @ActivityScope
    @NotNull
    @Provides
    public final ReviewLVideoContract$View provideReviewLVideoView() {
        return this.view;
    }
}
