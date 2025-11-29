package com.seven.movie.commonres.widget.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public abstract class CancelAnimatorListenerAdapter extends AnimatorListenerAdapter {
    private boolean mCanceled = false;

    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        this.mCanceled = true;
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }
}
