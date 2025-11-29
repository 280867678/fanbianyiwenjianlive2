package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;

class LVideoPageView$7 implements AnimationListener {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ long val$duration;

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }

    LVideoPageView$7(LVideoPageView lVideoPageView, long j) {
        this.this$0 = lVideoPageView;
        this.val$duration = j;
    }

    public void onAnimationEnd(Animation animation) {
        if (LVideoPageView.access$400(this.this$0) != null) {
            LVideoPageView.access$400(this.this$0).postDelayed(this.this$0.topTipShowRunnable, this.val$duration);
        }
    }
}
