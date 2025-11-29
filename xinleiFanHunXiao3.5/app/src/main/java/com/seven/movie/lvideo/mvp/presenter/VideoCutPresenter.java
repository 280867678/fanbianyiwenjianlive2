package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.lvideo.mvp.contract.VideoCutContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/VideoCutPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$Model;Lcom/seven/movie/lvideo/mvp/contract/VideoCutContract$View;)V", "videoUrl", "", "getVideoUrl", "()Ljava/lang/String;", "setVideoUrl", "(Ljava/lang/String;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes14.dex */
public final class VideoCutPresenter extends HLWBasePresenter<VideoCutContract.Model, VideoCutContract.View> {
    @Nullable
    private String videoUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public VideoCutPresenter(@NotNull VideoCutContract.Model model, @NotNull VideoCutContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        this.videoUrl = intent != null ? intent.getStringExtra(ApiConstant.DATA) : null;
        ((VideoCutContract.View) this.mRootView).setVideoUrl(this.videoUrl);
    }
}
