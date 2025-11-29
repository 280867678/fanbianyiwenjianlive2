package com.seven.movie.lvideo.mvp.ui.activity;

import com.video.editor.MovieCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/VideoCutActivity$onClipMp4$1", "Lcom/video/editor/MovieCallback;", "onError", "", "errorCode", "", "errorMsg", "", "onProgress", "progress", "onSuccess", "moviePath", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoCutActivity$onClipMp4$1 implements MovieCallback {
    final /* synthetic */ VideoCutActivity this$0;

    public void onError(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
    }

    public void onProgress(int i) {
    }

    VideoCutActivity$onClipMp4$1(VideoCutActivity videoCutActivity) {
        this.this$0 = videoCutActivity;
    }

    public void onSuccess(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "moviePath");
        this.this$0.mLoadingDialog.hiddenDialog();
        this.this$0.cutNormalVideo(str);
    }
}
