package com.seven.movie.player.mvp.ui.widget.interpolator;

import android.view.animation.Interpolator;

public class EaseOutCubicInterpolator implements Interpolator {
    public float getInterpolation(float f) {
        f -= 1.0f;
        return ((f * f) * f) + 1.0f;
    }
}
