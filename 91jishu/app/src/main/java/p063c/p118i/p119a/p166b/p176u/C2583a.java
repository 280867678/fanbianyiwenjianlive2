package p063c.p118i.p119a.p166b.p176u;

/* renamed from: c.i.a.b.u.a */
/* loaded from: classes.dex */
public final class C2583a {
    /* renamed from: a */
    public static float m16657a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: b */
    public static float m16656b(float f, float f2, float f3, float f4, float f5, float f6) {
        return m16653e(m16657a(f, f2, f3, f4), m16657a(f, f2, f5, f4), m16657a(f, f2, f5, f6), m16657a(f, f2, f3, f6));
    }

    /* renamed from: c */
    public static boolean m16655c(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    /* renamed from: d */
    public static float m16654d(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: e */
    private static float m16653e(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }
}
