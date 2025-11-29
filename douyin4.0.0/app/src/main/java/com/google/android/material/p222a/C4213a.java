package com.google.android.material.p222a;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.RestrictTo;
import androidx.p040e.p041a.p042a.FastOutLinearInInterpolator;
import androidx.p040e.p041a.p042a.FastOutSlowInInterpolator;
import androidx.p040e.p041a.p042a.LinearOutSlowInInterpolator;

/* compiled from: AnimationUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.a.a */
/* loaded from: classes.dex */
public class C4213a {

    /* renamed from: a */
    public static final TimeInterpolator f23703a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f23704b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final TimeInterpolator f23705c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    public static final TimeInterpolator f23706d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    public static final TimeInterpolator f23707e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m18110a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: a */
    public static int m18109a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
