package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;

class LVideoPageView$10 implements AnimatorListener {
    final /* synthetic */ LVideoPageView this$0;

    public void onAnimationCancel(Animator animator) {
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onAnimationStart(Animator animator) {
    }

    LVideoPageView$10(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public void onAnimationEnd(Animator animator) {
        this.this$0.imgThumb.setAlpha(1.0f);
        this.this$0.imgThumb.setVisibility(8);
    }
}
