package com.transitionseverywhere.utils;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

@TargetApi(14)
public abstract class BasePointFAnimator extends ValueAnimator implements AnimatorUpdateListener {
    private PointFProperty mPointFProperty;
    private WeakReference mTarget;
    private PointF mTempPointF = new PointF();

    protected abstract void applyAnimatedFraction(PointF pointF, float f);

    protected BasePointFAnimator(Object obj, PointFProperty pointFProperty) {
        this.mTarget = new WeakReference(obj);
        this.mPointFProperty = pointFProperty;
        setFloatValues(new float[]{0.0f, 1.0f});
        addUpdateListener(this);
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.mTarget.get();
        if (obj == null) {
            cancel();
            return;
        }
        applyAnimatedFraction(this.mTempPointF, valueAnimator.getAnimatedFraction());
        this.mPointFProperty.set(obj, this.mTempPointF);
    }
}
