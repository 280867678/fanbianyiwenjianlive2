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

    void resetInternal() {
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

    protected Animation buildAnimation(boolean z) {
        Animation rotateAnimation = new RotateAnimation(this.from, this.to, 1, this.pivotX, 1, this.pivotY);
        deploy(rotateAnimation);
        return rotateAnimation;
    }

    protected Animator buildAnimator(boolean z) {
        Animator ofFloat = ObjectAnimator.ofFloat(null, View.ROTATION, new float[]{this.from, this.to});
        ofFloat.addListener(new AnimatorListenerAdapter() {
            public void onAnimationStart(Animator animator) {
                animator = ((ObjectAnimator) animator).getTarget();
                if (animator instanceof View) {
                    View view = (View) animator;
                    view.setPivotX(((float) view.getWidth()) * RotationConfig.this.pivotX);
                    view.setPivotY(((float) view.getHeight()) * RotationConfig.this.pivotY);
                }
            }
        });
        deploy(ofFloat);
        return ofFloat;
    }
}
