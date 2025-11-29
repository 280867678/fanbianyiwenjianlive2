package com.one.cucumber.widget;

import android.support.p019v4.view.animation.FastOutLinearInInterpolator;
import android.support.p019v4.view.animation.FastOutSlowInInterpolator;
import android.support.p019v4.view.animation.LinearOutSlowInInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: com.one.cucumber.widget.i */
/* loaded from: classes4.dex */
class C11054i {

    /* renamed from: a */
    static final Interpolator f37842a = new LinearInterpolator();

    /* renamed from: b */
    static final Interpolator f37843b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    static final Interpolator f37844c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    static final Interpolator f37845d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    static final Interpolator f37846e = new DecelerateInterpolator();

    /* renamed from: a */
    static float m34852a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    C11054i() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m34851a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
