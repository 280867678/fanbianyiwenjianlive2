package android.support.design.widget;

import android.support.p019v4.view.animation.FastOutLinearInInterpolator;
import android.support.p019v4.view.animation.FastOutSlowInInterpolator;
import android.support.p019v4.view.animation.LinearOutSlowInInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: android.support.design.widget.a */
/* loaded from: classes3.dex */
class C0426a {

    /* renamed from: a */
    static final Interpolator f1474a = new LinearInterpolator();

    /* renamed from: b */
    static final Interpolator f1475b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    static final Interpolator f1476c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    static final Interpolator f1477d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    static final Interpolator f1478e = new DecelerateInterpolator();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static float m71279a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    C0426a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m71278a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
