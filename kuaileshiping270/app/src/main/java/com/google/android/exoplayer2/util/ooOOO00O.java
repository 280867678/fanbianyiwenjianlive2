package com.google.android.exoplayer2.util;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes3.dex */
public abstract class ooOOO00O extends ValueAnimator {
    public final Set<ValueAnimator.AnimatorUpdateListener> OooO0Oo = new CopyOnWriteArraySet();
    public final Set<Animator.AnimatorListener> OooO0o0 = new CopyOnWriteArraySet();

    public void OooO(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.OooO0o0) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(this, z);
            } else {
                animatorListener.onAnimationStart(this);
            }
        }
    }

    public void OooO0o() {
        for (Animator.AnimatorListener animatorListener : this.OooO0o0) {
            animatorListener.onAnimationCancel(this);
        }
    }

    public void OooO0oO(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.OooO0o0) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    public void OooO0oo() {
        for (Animator.AnimatorListener animatorListener : this.OooO0o0) {
            animatorListener.onAnimationRepeat(this);
        }
    }

    public void OooOO0() {
        for (ValueAnimator.AnimatorUpdateListener animatorUpdateListener : this.OooO0Oo) {
            animatorUpdateListener.onAnimationUpdate(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.OooO0o0.add(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooO0Oo.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.OooO0o0.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.OooO0Oo.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.OooO0o0.remove(animatorListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.OooO0Oo.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
