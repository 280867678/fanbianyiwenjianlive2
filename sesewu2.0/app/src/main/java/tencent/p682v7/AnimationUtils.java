package tencent.p682v7;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import tencent.p583s1.outline;
import tencent.p799z0.FastOutLinearInInterpolator;
import tencent.p799z0.FastOutSlowInInterpolator;
import tencent.p799z0.LinearOutSlowInInterpolator;

/* renamed from: tencent.v7.a */
/* loaded from: classes.dex */
public class AnimationUtils {

    /* renamed from: a */
    public static final TimeInterpolator f22475a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f22476b = new FastOutSlowInInterpolator();

    /* renamed from: c */
    public static final TimeInterpolator f22477c = new FastOutLinearInInterpolator();

    /* renamed from: d */
    public static final TimeInterpolator f22478d = new LinearOutSlowInInterpolator();

    /* renamed from: e */
    public static final TimeInterpolator f22479e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m2383a(float f, float f2, float f3) {
        return outline.m3639a(f2, f, f3, f);
    }

    /* renamed from: b */
    public static float m2382b(float f, float f2, float f3, float f4, float f5) {
        return f5 < f3 ? f : f5 > f4 ? f2 : m2383a(f, f2, (f5 - f3) / (f4 - f3));
    }

    /* renamed from: c */
    public static int m2381c(int i, int i2, float f) {
        return Math.round(f * (i2 - i)) + i;
    }
}
