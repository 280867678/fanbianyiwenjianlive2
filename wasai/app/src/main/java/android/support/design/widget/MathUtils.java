package android.support.design.widget;

/* renamed from: android.support.design.widget.i */
/* loaded from: classes.dex */
public final class MathUtils {
    /* renamed from: a */
    public static float m24984a(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: b */
    private static float m24980b(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }

    /* renamed from: b */
    public static boolean m24981b(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    /* renamed from: a */
    public static float m24983a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: a */
    public static float m24982a(float f, float f2, float f3, float f4, float f5, float f6) {
        return m24980b(m24983a(f, f2, f3, f4), m24983a(f, f2, f5, f4), m24983a(f, f2, f5, f6), m24983a(f, f2, f3, f6));
    }
}
