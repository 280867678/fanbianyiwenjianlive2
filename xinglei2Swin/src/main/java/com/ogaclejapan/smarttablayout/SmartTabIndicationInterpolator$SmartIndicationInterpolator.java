package com.ogaclejapan.smarttablayout;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

public class SmartTabIndicationInterpolator$SmartIndicationInterpolator extends SmartTabIndicationInterpolator {
    private static final float DEFAULT_INDICATOR_INTERPOLATION_FACTOR = 3.0f;
    private final Interpolator leftEdgeInterpolator;
    private final Interpolator rightEdgeInterpolator;

    public SmartTabIndicationInterpolator$SmartIndicationInterpolator() {
        this(3.0f);
    }

    public SmartTabIndicationInterpolator$SmartIndicationInterpolator(float f) {
        this.leftEdgeInterpolator = new AccelerateInterpolator(f);
        this.rightEdgeInterpolator = new DecelerateInterpolator(f);
    }

    public float getLeftEdge(float f) {
        return this.leftEdgeInterpolator.getInterpolation(f);
    }

    public float getRightEdge(float f) {
        return this.rightEdgeInterpolator.getInterpolation(f);
    }

    public float getThickness(float f) {
        return 1.0f / ((1.0f - getLeftEdge(f)) + getRightEdge(f));
    }
}
