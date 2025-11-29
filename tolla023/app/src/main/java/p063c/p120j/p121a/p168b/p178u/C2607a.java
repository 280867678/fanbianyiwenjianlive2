package p063c.p120j.p121a.p168b.p178u;

/* renamed from: c.j.a.b.u.a */
/* loaded from: classes.dex */
public final class C2607a {
    /* renamed from: a */
    public static float m17664a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: b */
    public static float m17663b(float f, float f2, float f3, float f4, float f5, float f6) {
        return m17660e(m17664a(f, f2, f3, f4), m17664a(f, f2, f5, f4), m17664a(f, f2, f5, f6), m17664a(f, f2, f3, f6));
    }

    /* renamed from: c */
    public static boolean m17662c(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    /* renamed from: d */
    public static float m17661d(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: e */
    private static float m17660e(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }
}
