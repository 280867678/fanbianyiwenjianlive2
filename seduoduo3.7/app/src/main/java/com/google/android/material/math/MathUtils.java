package com.google.android.material.math;

/* loaded from: classes.dex */
public final class MathUtils {
    /* renamed from: a */
    public static float m20468a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: a */
    public static boolean m20469a(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    /* renamed from: b */
    public static float m20466b(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: b */
    public static float m20465b(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }

    /* renamed from: a */
    public static float m20467a(float f, float f2, float f3, float f4, float f5, float f6) {
        return m20465b(m20468a(f, f2, f3, f4), m20468a(f, f2, f5, f4), m20468a(f, f2, f5, f6), m20468a(f, f2, f3, f6));
    }
}
