package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

class LVideoPageView$11 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ AnimatorSet val$hideSet;

    LVideoPageView$11(LVideoPageView lVideoPageView, AnimatorSet animatorSet) {
        this.this$0 = lVideoPageView;
        this.val$hideSet = animatorSet;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.val$hideSet.start();
    }
}
