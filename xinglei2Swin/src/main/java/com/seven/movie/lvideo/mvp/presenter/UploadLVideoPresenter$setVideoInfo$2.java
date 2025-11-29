package com.seven.movie.lvideo.mvp.presenter;

import com.ffmpeg.util.entity.VideoInfo;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/ffmpeg/util/entity/VideoInfo;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoPresenter$setVideoInfo$2<T> implements Consumer<VideoInfo> {
    final /* synthetic */ String $moviePath;
    final /* synthetic */ UploadLVideoPresenter this$0;

    UploadLVideoPresenter$setVideoInfo$2(UploadLVideoPresenter uploadLVideoPresenter, String str) {
        this.this$0 = uploadLVideoPresenter;
        this.$moviePath = str;
    }

    public final void accept(VideoInfo videoInfo) {
        UploadLVideoPresenter.access$getMRootView$p(this.this$0).hiddenLoading();
        UploadLVideoPresenter.access$getMRootView$p(this.this$0).setSubmitEnable(true);
        UploadLVideoPresenter uploadLVideoPresenter = this.this$0;
        int canDownload = UploadLVideoPresenter.access$getMRootView$p(uploadLVideoPresenter).canDownload();
        String access$getFileName$p = UploadLVideoPresenter.access$getFileName$p(this.this$0);
        String str = this.$moviePath;
        Intrinsics.checkNotNull(str);
        uploadLVideoPresenter.addData(canDownload, access$getFileName$p, str, UploadLVideoPresenter.access$getMRootView$p(this.this$0).getVideoTitle(), UploadLVideoPresenter.access$getMRootView$p(this.this$0).getPrice());
    }
}
