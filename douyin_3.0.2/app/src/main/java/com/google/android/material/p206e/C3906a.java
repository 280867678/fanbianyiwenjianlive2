package com.google.android.material.p206e;

/* compiled from: MathUtils.java */
/* renamed from: com.google.android.material.e.a */
/* loaded from: classes.dex */
public final class C3906a {

    /* renamed from: a */
    public static final float f22151a = 1.0E-4f;

    /* renamed from: a */
    public static float m14978a(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    /* renamed from: b */
    private static float m14974b(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }

    /* renamed from: b */
    public static boolean m14975b(float f, float f2, float f3) {
        return f + f3 >= f2;
    }

    private C3906a() {
    }

    /* renamed from: a */
    public static float m14977a(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    /* renamed from: a */
    public static float m14976a(float f, float f2, float f3, float f4, float f5, float f6) {
        return m14974b(m14977a(f, f2, f3, f4), m14977a(f, f2, f5, f4), m14977a(f, f2, f5, f6), m14977a(f, f2, f3, f6));
    }
}
