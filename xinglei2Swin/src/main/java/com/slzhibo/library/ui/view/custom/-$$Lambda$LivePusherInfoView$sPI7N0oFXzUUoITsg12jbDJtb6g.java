package com.slzhibo.library.ui.view.custom;

import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import com.slzhibo.library.utils.SwipeAnimationController;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$LivePusherInfoView$sPI7N0oFXzUUoITsg12jbDJtb6g implements OnTouchListener {
    private final /* synthetic */ SwipeAnimationController f$0;

    public /* synthetic */ -$$Lambda$LivePusherInfoView$sPI7N0oFXzUUoITsg12jbDJtb6g(SwipeAnimationController swipeAnimationController) {
        this.f$0 = swipeAnimationController;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return LivePusherInfoView.lambda$setRootView$13(this.f$0, view, motionEvent);
    }
}
