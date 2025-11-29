package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.animation.Interpolator;

public class LVideoPageView$SpringScaleInterpolator implements Interpolator {
    private float factor;
    final /* synthetic */ LVideoPageView this$0;

    public LVideoPageView$SpringScaleInterpolator(LVideoPageView lVideoPageView, float f) {
        this.this$0 = lVideoPageView;
        this.factor = f;
    }

    public float getInterpolation(float f) {
        double pow = Math.pow(2.0d, (double) (-10.0f * f));
        float f2 = this.factor;
        double d = (double) (f - (f2 / 4.0f));
        Double.isNaN(d);
        d *= 6.283185307179586d;
        double d2 = (double) f2;
        Double.isNaN(d2);
        return (float) ((pow * Math.sin(d / d2)) + 1.0d);
    }
}
