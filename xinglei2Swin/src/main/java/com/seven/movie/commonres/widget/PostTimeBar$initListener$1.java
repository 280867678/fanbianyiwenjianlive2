package com.seven.movie.commonres.widget;

import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/seven/movie/commonres/widget/PostTimeBar$initListener$1", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "onProgressChanged", "", "seekBar", "Landroid/widget/SeekBar;", "progress", "", "fromUser", "", "onStartTrackingTouch", "onStopTrackingTouch", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PostTimeBar$initListener$1 implements OnSeekBarChangeListener {
    final /* synthetic */ PostTimeBar this$0;

    public void onStartTrackingTouch(@Nullable SeekBar seekBar) {
    }

    public void onStopTrackingTouch(@Nullable SeekBar seekBar) {
    }

    PostTimeBar$initListener$1(PostTimeBar postTimeBar) {
        this.this$0 = postTimeBar;
    }

    public void onProgressChanged(@Nullable SeekBar seekBar, int i, boolean z) {
        this.this$0.setProgress(i);
    }
}
