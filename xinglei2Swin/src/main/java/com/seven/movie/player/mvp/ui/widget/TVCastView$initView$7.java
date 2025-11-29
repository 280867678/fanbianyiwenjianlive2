package com.seven.movie.player.mvp.ui.widget;

import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;
import com.seven.movie.player.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/player/mvp/ui/widget/TVCastView$initView$7", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "onProgressChanged", "", "seekBar", "Landroid/widget/SeekBar;", "progress", "", "fromUser", "", "onStartTrackingTouch", "onStopTrackingTouch", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TVCastView$initView$7 implements OnSeekBarChangeListener {
    final /* synthetic */ TVCastView this$0;

    TVCastView$initView$7(TVCastView tVCastView) {
        this.this$0 = tVCastView;
    }

    public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
        seekBar = CommonUtil.stringForTime(((i * TVCastView.access$getTotalTime$p(this.this$0)) / 100) * 1000);
        boolean access$getTotalTime$p = TVCastView.access$getTotalTime$p(this.this$0);
        z = TVCastView.access$getCurrentTime$p(this.this$0);
        if (true <= z) {
            if (access$getTotalTime$p >= z) {
                TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tvCurrent);
                Intrinsics.checkNotNullExpressionValue(textView, "tvCurrent");
                textView.setText(seekBar);
            }
        }
    }

    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
        TVCastView.access$setMHadSeekTouch$p(this.this$0, true);
        this.this$0.cancelDismissControlViewTimer();
    }

    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
        seekBar = ((seekBar != null ? seekBar.getProgress() : null) * TVCastView.access$getTotalTime$p(this.this$0)) / 100;
        if (seekBar <= null) {
            TVCastView.access$setMHadSeekTouch$p(this.this$0, false);
            seekBar = this.this$0.getTvCastListener();
            if (seekBar != null) {
                seekBar.rePlay();
            }
        } else if (seekBar >= TVCastView.access$getTotalTime$p(this.this$0)) {
            TVCastView.access$setMHadSeekTouch$p(this.this$0, false);
            seekBar = this.this$0.getTvCastListener();
            if (seekBar != null) {
                seekBar.rePlay();
            }
        } else {
            TVCastView$ITVCastListener tvCastListener = this.this$0.getTvCastListener();
            if (tvCastListener != null) {
                tvCastListener.onSeekTo(seekBar * 1000);
            }
            TVCastView.access$setMHadSeekTouch$p(this.this$0, false);
            TVCastView.access$startDismissControlViewTimer(this.this$0);
        }
    }
}
