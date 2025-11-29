package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

class LVideoPageView$14 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;
    final /* synthetic */ boolean val$isNotice;
    final /* synthetic */ View val$view;

    LVideoPageView$14(LVideoPageView lVideoPageView, boolean z, View view) {
        this.this$0 = lVideoPageView;
        this.val$isNotice = z;
        this.val$view = view;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        if (this.val$isNotice != null) {
            this.val$view.setVisibility(4);
            this.this$0.playNoticeAction = false;
        }
    }
}
