package com.seven.movie.player.mvp.ui.widget;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/player/mvp/ui/widget/TVCastView$initView$1", "Landroid/view/View$OnTouchListener;", "onTouch", "", "v", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TVCastView$initView$1 implements OnTouchListener {
    final /* synthetic */ TVCastView this$0;

    TVCastView$initView$1(TVCastView tVCastView) {
        this.this$0 = tVCastView;
    }

    public boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
        TVCastView.access$startDismissControlViewTimer(this.this$0);
        TVCastView.access$onClickUiToggle(this.this$0);
        return true;
    }
}
