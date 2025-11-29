package com.seven.movie.lvideo.mvp.ui.activity;

import com.ffmpeg.util.ConcatVideoListener;
import com.ffmpeg.util.ConcatVideoListener.-CC;
import com.ffmpeg.util.entity.VideoInfo;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.view.CutVideoView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/seven/movie/lvideo/mvp/ui/activity/VideoCutActivity$concatVideo$1", "Lcom/ffmpeg/util/ConcatVideoListener;", "onError", "", "p0", "", "onInfo", "Lcom/ffmpeg/util/entity/VideoInfo;", "onSuccess", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VideoCutActivity$concatVideo$1 implements ConcatVideoListener {
    final /* synthetic */ String $moviePath;
    final /* synthetic */ VideoCutActivity this$0;

    public void onError(int i) {
    }

    public /* synthetic */ void onProgress(int i) {
        -CC.$default$onProgress(this, i);
    }

    public void onSuccess(@Nullable String str) {
    }

    VideoCutActivity$concatVideo$1(VideoCutActivity videoCutActivity, String str) {
        this.this$0 = videoCutActivity;
        this.$moviePath = str;
    }

    public void onInfo(@Nullable VideoInfo videoInfo) {
        -CC.$default$onInfo(this, videoInfo);
        this.this$0.videoInfo = videoInfo;
        Integer num = null;
        if ((videoInfo != null ? Integer.valueOf(videoInfo.getRotate()) : null) != null) {
            CutVideoView cutVideoView = (CutVideoView) this.this$0._$_findCachedViewById(R.id.videoView);
            if (videoInfo != null) {
                num = Integer.valueOf(videoInfo.getRotate());
            }
            Intrinsics.checkNotNull(num);
            cutVideoView.setRotate(num.intValue());
        }
        ((CutVideoView) this.this$0._$_findCachedViewById(R.id.videoView)).playUrl(this.$moviePath);
    }
}
