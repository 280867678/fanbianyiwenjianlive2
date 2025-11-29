package com.seven.movie.lvideo.mvp.ui.activity;

import com.seven.movie.lvideo.mvp.ui.widget.UpLoadVideoView.UpLoadVideoListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "isShowVideo"}, k = 3, mv = {1, 4, 0})
final class UploadLVideoActivity$initView$2 implements UpLoadVideoListener {
    final /* synthetic */ UploadLVideoActivity this$0;

    UploadLVideoActivity$initView$2(UploadLVideoActivity uploadLVideoActivity) {
        this.this$0 = uploadLVideoActivity;
    }

    public final void isShowVideo(boolean z) {
        this.this$0.hasVideo = z;
        this.this$0.setSubmitInfo();
    }
}
