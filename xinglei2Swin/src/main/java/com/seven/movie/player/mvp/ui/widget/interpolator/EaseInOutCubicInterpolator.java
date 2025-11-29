package com.seven.movie.player.mvp.ui.widget.interpolator;

import android.view.animation.Interpolator;

public class EaseInOutCubicInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        f *= 2.0f;
        if (f < 1.0f) {
            return ((0.5f * f) * f) * f;
        }
        f -= 2.0f;
        return (((0.5f * f) * f) * f) + 1.0f;
    }
}
