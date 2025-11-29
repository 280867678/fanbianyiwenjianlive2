package com.slzhibo.library.ui.view.widget.pop.util.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;

public class RotationConfig extends BaseAnimationConfig<RotationConfig> {
    float from;
    float to;

    /* access modifiers changed from: package-private */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public void resetInternal() {
        this.to = 0.0f;
        this.from = 0.0f;
        pivot(0.5f, 0.5f);
    }

    public RotationConfig() {
        super(false, false);
        resetInternal();
    }

    RotationConfig(boolean z, boolean z2) {
        super(z, z2);
        resetInternal();
    }

    public RotationConfig from(float f) {
        this.from = f;
        return this;
    }

    public RotationConfig to(float f) {
        this.to = f;
        return this;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animation buildAnimation(boolean z) {
        RotateAnimation rotateAnimation = new RotateAnimation(this.from, this.to, 1, this.pivotX, 1, this.pivotY);
        deploy(rotateAnimation);
        return rotateAnimation;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.widget.pop.util.animation.BaseAnimationConfig
    public Animator buildAnimator(boolean z) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat((Object) null, View.ROTATION, this.from, this.to);
        ofFloat.addListener(new AnimatorListenerAdapter() {
            /* class com.slzhibo.library.ui.view.widget.pop.util.animation.RotationConfig.AnonymousClass1 */

            public void onAnimationStart(Animator animator) {
                Object target = ((ObjectAnimator) animator).getTarget();
                if (target instanceof View) {
                    View view = (View) target;
                    view.setPivotX(((float) view.getWidth()) * RotationConfig.this.pivotX);
                    view.setPivotY(((float) view.getHeight()) * RotationConfig.this.pivotY);
                }
            }
        });
        deploy(ofFloat);
        return ofFloat;
    }
}
