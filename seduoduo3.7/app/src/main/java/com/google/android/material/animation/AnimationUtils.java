package com.google.android.material.animation;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.FloatRange;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* loaded from: classes.dex */
public class AnimationUtils {

    /* renamed from: a */
    public static final TimeInterpolator f22132a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f22133b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final TimeInterpolator f22134c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    public static final TimeInterpolator f22135d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    public static final TimeInterpolator f22136e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m21830a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: a */
    public static int m21828a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }

    /* renamed from: a */
    public static float m21829a(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, @FloatRange(from = 0.0d, to = 1.0d) float f4, @FloatRange(from = 0.0d, to = 1.0d) float f5) {
        return f5 < f3 ? f : f5 > f4 ? f2 : m21830a(f, f2, (f5 - f3) / (f4 - f3));
    }
}
