package android.support.design.p015a;

import android.animation.TimeInterpolator;
import android.support.p025v4.view.p035b.FastOutLinearInInterpolator;
import android.support.p025v4.view.p035b.FastOutSlowInInterpolator;
import android.support.p025v4.view.p035b.LinearOutSlowInInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: android.support.design.a.a */
/* loaded from: classes.dex */
public class AnimationUtils {

    /* renamed from: a */
    public static final TimeInterpolator f822a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f823b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final TimeInterpolator f824c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    public static final TimeInterpolator f825d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    public static final TimeInterpolator f826e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m25652a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: a */
    public static int m25651a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
