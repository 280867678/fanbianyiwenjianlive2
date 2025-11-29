package com.slzhibo.library.ui.view.custom;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuTouchHelper;
import com.slzhibo.library.utils.SwipeAnimationController;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LivePusherInfoView$x4akNRLF0rtGXlqx_GR_kzX4Ajc implements OnTouchListener {
    private final /* synthetic */ SwipeAnimationController f$0;
    private final /* synthetic */ DanmakuTouchHelper f$1;

    public /* synthetic */ -$$Lambda$LivePusherInfoView$x4akNRLF0rtGXlqx_GR_kzX4Ajc(SwipeAnimationController swipeAnimationController, DanmakuTouchHelper danmakuTouchHelper) {
        this.f$0 = swipeAnimationController;
        this.f$1 = danmakuTouchHelper;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return LivePusherInfoView.lambda$mergeTouchListener$14(this.f$0, this.f$1, view, motionEvent);
    }
}
