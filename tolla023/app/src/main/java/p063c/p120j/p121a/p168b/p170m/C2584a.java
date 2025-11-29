package p063c.p120j.p121a.p168b.p170m;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p006b.p050m.p051a.p052a.C1233a;
import p006b.p050m.p051a.p052a.C1234b;
import p006b.p050m.p051a.p052a.C1235c;

/* renamed from: c.j.a.b.m.a */
/* loaded from: classes.dex */
public class C2584a {

    /* renamed from: a */
    public static final TimeInterpolator f11758a = new LinearInterpolator();

    /* renamed from: b */
    public static final TimeInterpolator f11759b = new C1234b();

    /* renamed from: c */
    public static final TimeInterpolator f11760c = new C1233a();

    /* renamed from: d */
    public static final TimeInterpolator f11761d = new C1235c();

    /* renamed from: e */
    public static final TimeInterpolator f11762e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m17778a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: b */
    public static float m17777b(float f, float f2, float f3, float f4, float f5) {
        return f5 < f3 ? f : f5 > f4 ? f2 : m17778a(f, f2, (f5 - f3) / (f4 - f3));
    }

    /* renamed from: c */
    public static int m17776c(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
