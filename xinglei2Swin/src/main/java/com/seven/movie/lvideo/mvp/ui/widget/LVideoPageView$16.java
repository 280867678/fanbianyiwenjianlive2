package com.seven.movie.lvideo.mvp.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.seven.movie.lvideo.R;

class LVideoPageView$16 extends AnimatorListenerAdapter {
    final /* synthetic */ LVideoPageView this$0;

    LVideoPageView$16(LVideoPageView lVideoPageView) {
        this.this$0 = lVideoPageView;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.this$0.layoutNotice.setAlpha(1.0f);
        this.this$0.layoutNotice.setBackgroundResource(R.drawable.radius10_fff);
        LVideoPageView lVideoPageView = this.this$0;
        LVideoPageView.access$500(lVideoPageView, lVideoPageView.layoutNotice, 0.8f, 1.1f, 800, 0.4f).addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                animator = LVideoPageView$16.this.this$0;
                LVideoPageView.access$600(animator, animator.layoutNotice, 100, true);
            }
        });
    }
}
