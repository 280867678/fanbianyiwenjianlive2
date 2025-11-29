package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$Model;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract$View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/VideoCutPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$Model;Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;)V", "videoUrl", "", "getVideoUrl", "()Ljava/lang/String;", "setVideoUrl", "(Ljava/lang/String;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoCutPresenter extends HLWBasePresenter<VideoCutContract$Model, VideoCutContract$View> {
    @Nullable
    private String videoUrl;

    @Inject
    public VideoCutPresenter(@NotNull VideoCutContract$Model videoCutContract$Model, @NotNull VideoCutContract$View videoCutContract$View) {
        Intrinsics.checkNotNullParameter(videoCutContract$Model, "model");
        Intrinsics.checkNotNullParameter(videoCutContract$View, "rootView");
        super(videoCutContract$Model, videoCutContract$View);
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.videoUrl = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        ((VideoCutContract$View) this.mRootView).setVideoUrl(this.videoUrl);
    }
}
