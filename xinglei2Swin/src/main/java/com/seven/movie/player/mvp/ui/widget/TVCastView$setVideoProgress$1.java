package com.seven.movie.player.mvp.ui.widget;

import android.widget.SeekBar;
import android.widget.TextView;
import com.seven.movie.player.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class TVCastView$setVideoProgress$1 implements Runnable {
    final /* synthetic */ int $currentTime;
    final /* synthetic */ int $progress;
    final /* synthetic */ int $totalTime;
    final /* synthetic */ TVCastView this$0;

    TVCastView$setVideoProgress$1(TVCastView tVCastView, int i, int i2, int i3) {
        this.this$0 = tVCastView;
        this.$progress = i;
        this.$currentTime = i2;
        this.$totalTime = i3;
    }

    public final void run() {
        if (this.$progress >= 0) {
            SeekBar seekBar = (SeekBar) this.this$0._$_findCachedViewById(R.id.sbProgress);
            Intrinsics.checkNotNullExpressionValue(seekBar, "sbProgress");
            seekBar.setProgress(this.$progress);
        }
        Object stringForTime = CommonUtil.stringForTime(this.$currentTime * 1000);
        int i = this.$totalTime;
        int i2 = this.$currentTime;
        if (1 <= i2) {
            if (i >= i2) {
                TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvCurrent);
                Intrinsics.checkNotNullExpressionValue(textView, "tvCurrent");
                textView.setText(stringForTime);
            }
        }
        Object stringForTime2 = CommonUtil.stringForTime(this.$totalTime * 1000);
        i2 = this.$totalTime;
        if (i2 > 1 && i2 > this.$currentTime) {
            TextView textView2 = (TextView) this.this$0._$_findCachedViewById(R.id.tvTotal);
            Intrinsics.checkNotNullExpressionValue(textView2, "tvTotal");
            textView2.setText(stringForTime2);
        }
        Tree tag = Timber.tag("Cast");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("progress: ");
        stringBuilder.append(this.$progress);
        stringBuilder.append(" , currentTimeShow: ");
        stringBuilder.append(stringForTime);
        stringBuilder.append(" , totalTimeShow:");
        stringBuilder.append(stringForTime2);
        tag.i(stringBuilder.toString(), new Object[0]);
    }
}
