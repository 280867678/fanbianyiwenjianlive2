package p063c.p118i.p119a.p166b.p168m;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p006b.p050m.p051a.p052a.C1225a;
import p006b.p050m.p051a.p052a.C1226b;
import p006b.p050m.p051a.p052a.C1227c;

/* renamed from: c.i.a.b.m.a */
/* loaded from: classes.dex */
public class C2560a {

    /* renamed from: a */
    public static final TimeInterpolator f11730a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f11731b = new C1226b();

    /* renamed from: c */
    public static final TimeInterpolator f11732c = new C1225a();

    /* renamed from: d */
    public static final TimeInterpolator f11733d = new C1227c();

    /* renamed from: e */
    public static final TimeInterpolator f11734e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m16771a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: b */
    public static float m16770b(float f, float f2, float f3, float f4, float f5) {
        return f5 < f3 ? f : f5 > f4 ? f2 : m16771a(f, f2, (f5 - f3) / (f4 - f3));
    }

    /* renamed from: c */
    public static int m16769c(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
