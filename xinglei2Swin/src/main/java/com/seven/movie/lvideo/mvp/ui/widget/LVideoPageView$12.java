package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;

class LVideoPageView$12 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ ImageView val$img;

    LVideoPageView$12(LVideoPageView lVideoPageView, ImageView imageView) {
        this.this$0 = lVideoPageView;
        this.val$img = imageView;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.removeView(this.val$img);
    }
}
