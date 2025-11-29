package com.seven.movie.lvideo.mvp.ui.activity;

import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "currentPosition", "<anonymous parameter 3>", "onProgress"}, k = 3, mv = {1, 4, 0})
final class VideoCutActivity$initRangeSeekBarListener$2 implements GSYVideoProgressListener {
    final /* synthetic */ VideoCutActivity this$0;

    VideoCutActivity$initRangeSeekBarListener$2(VideoCutActivity videoCutActivity) {
        this.this$0 = videoCutActivity;
    }

    public final void onProgress(int i, int i2, int i3, int i4) {
        if (i3 / 1000 >= ((int) this.this$0.mEndTime) / 1000) {
            i = this.this$0;
            i.videoSeekTo(i.mStartTime);
        }
    }
}
