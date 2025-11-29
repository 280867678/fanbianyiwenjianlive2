package com.scwang.smartrefresh.layout.header;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;

protected class BezierRadarHeader$AnimatorUpdater implements AnimatorUpdateListener {
    byte propertyName;
    final /* synthetic */ BezierRadarHeader this$0;

    BezierRadarHeader$AnimatorUpdater(BezierRadarHeader bezierRadarHeader, byte b) {
        this.this$0 = bezierRadarHeader;
        this.propertyName = b;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.propertyName;
        if (b == (byte) 0) {
            this.this$0.mRadarScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if ((byte) 1 == b) {
            BezierRadarHeader bezierRadarHeader = this.this$0;
            if (bezierRadarHeader.mWavePulling) {
                valueAnimator.cancel();
                return;
            }
            bezierRadarHeader.mWaveHeight = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
        } else if ((byte) 2 == b) {
            this.this$0.mDotAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if ((byte) 3 == b) {
            this.this$0.mRippleRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if ((byte) 4 == b) {
            this.this$0.mRadarAngle = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        this.this$0.invalidate();
    }
}
