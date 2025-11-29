package com.seven.movie.player.mvp.p099ui.widget.interpolator;

import android.view.animation.Interpolator;

/* renamed from: com.seven.movie.player.mvp.ui.widget.interpolator.EaseOutCubicInterpolator */
/* loaded from: classes3.dex */
public class EaseOutCubicInterpolator implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2) + 1.0f;
    }
}
