package com.bolan9999;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;

/* access modifiers changed from: package-private */
public abstract class DecelerateAnimation {
    protected ValueAnimator animator;

    /* access modifiers changed from: protected */
    public abstract void onEnd();

    /* access modifiers changed from: protected */
    public abstract void onUpdate(float f);

    public DecelerateAnimation(float f, float f2, float f3) {
        float f4 = 0.0f;
        int i = 0;
        while (Math.abs(f2) > 0.1f) {
            f4 += f2;
            f2 *= f3;
            i++;
        }
        this.animator = ValueAnimator.ofFloat(f, f - f4);
        this.animator.setDuration((long) i);
    }

    public DecelerateAnimation(float f, float f2, long j) {
        this.animator = ValueAnimator.ofFloat(f, f2);
        this.animator.setDuration(j);
    }

    public void start() {
        this.animator.setInterpolator(new DecelerateInterpolator(1.5f));
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.bolan9999.DecelerateAnimation.AnonymousClass1 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DecelerateAnimation.this.onUpdate(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.animator.addListener(new Animator.AnimatorListener() {
            /* class com.bolan9999.DecelerateAnimation.AnonymousClass2 */

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                DecelerateAnimation.this.onEnd();
            }
        });
        this.animator.start();
    }

    public void cancel() {
        this.animator.cancel();
    }
}
