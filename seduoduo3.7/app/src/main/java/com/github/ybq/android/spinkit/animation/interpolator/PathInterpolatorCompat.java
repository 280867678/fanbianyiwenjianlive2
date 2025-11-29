package com.github.ybq.android.spinkit.animation.interpolator;

import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public class PathInterpolatorCompat {
    /* renamed from: a */
    public static Interpolator m31254a(float f, float f2, float f3, float f4) {
        if (Build.VERSION.SDK_INT >= 21) {
            return PathInterpolatorCompatApi21.m31253a(f, f2, f3, f4);
        }
        return PathInterpolatorCompatBase.m31252a(f, f2, f3, f4);
    }
}
