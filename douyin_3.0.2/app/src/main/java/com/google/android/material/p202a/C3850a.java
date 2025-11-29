package com.google.android.material.p202a;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.RestrictTo;
import androidx.p037e.p038a.p039a.FastOutLinearInInterpolator;
import androidx.p037e.p038a.p039a.FastOutSlowInInterpolator;
import androidx.p037e.p038a.p039a.LinearOutSlowInInterpolator;

/* compiled from: AnimationUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.a.a */
/* loaded from: classes.dex */
public class C3850a {

    /* renamed from: a */
    public static final TimeInterpolator f21677a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f21678b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final TimeInterpolator f21679c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    public static final TimeInterpolator f21680d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    public static final TimeInterpolator f21681e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m15525a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: a */
    public static int m15524a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
