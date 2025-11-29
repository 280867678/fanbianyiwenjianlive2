package com.seven.movie.lvideo.mvp.view;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;

class LVideoView$3 implements AnimatorListener {
    final /* synthetic */ LVideoView this$0;

    public void onAnimationCancel(Animator animator) {
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onAnimationStart(Animator animator) {
    }

    LVideoView$3(LVideoView lVideoView) {
        this.this$0 = lVideoView;
    }

    public void onAnimationEnd(Animator animator) {
        LVideoView.access$200(this.this$0).setAlpha(1.0f);
        LVideoView.access$300(this.this$0);
    }
}
