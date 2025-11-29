package p063c.p118i.p119a.p166b.p176u;

/* renamed from: c.i.a.b.u.a */
/* loaded from: classes.dex */
public final class C2565a {
    /* renamed from: a */
    public static float m12759a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: b */
    public static float m12760b(float f, float f2, float f3, float f4, float f5, float f6) {
        return m12763e(m12759a(f, f2, f3, f4), m12759a(f, f2, f5, f4), m12759a(f, f2, f5, f6), m12759a(f, f2, f3, f6));
    }

    /* renamed from: c */
    public static boolean m12761c(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    /* renamed from: d */
    public static float m12762d(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: e */
    private static float m12763e(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }
}
