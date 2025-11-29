package com.github.ybq.android.spinkit.animation.interpolator;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* access modifiers changed from: package-private */
public class PathInterpolatorCompatApi21 {
    private PathInterpolatorCompatApi21() {
    }

    @TargetApi(21)
    public static Interpolator create(Path path) {
        return new PathInterpolator(path);
    }

    @TargetApi(21)
    public static Interpolator create(float f, float f2) {
        return new PathInterpolator(f, f2);
    }

    @TargetApi(21)
    public static Interpolator create(float f, float f2, float f3, float f4) {
        return new PathInterpolator(f, f2, f3, f4);
    }
}
