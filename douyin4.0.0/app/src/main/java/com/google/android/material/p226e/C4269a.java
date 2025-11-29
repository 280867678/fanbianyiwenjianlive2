package com.google.android.material.p226e;

/* compiled from: MathUtils.java */
/* renamed from: com.google.android.material.e.a */
/* loaded from: classes.dex */
public final class C4269a {

    /* renamed from: a */
    public static final float f24177a = 1.0E-4f;

    /* renamed from: a */
    public static float m17563a(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: b */
    private static float m17559b(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }

    /* renamed from: b */
    public static boolean m17560b(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    private C4269a() {
    }

    /* renamed from: a */
    public static float m17562a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: a */
    public static float m17561a(float f, float f2, float f3, float f4, float f5, float f6) {
        return m17559b(m17562a(f, f2, f3, f4), m17562a(f, f2, f5, f4), m17562a(f, f2, f5, f6), m17562a(f, f2, f3, f6));
    }
}
