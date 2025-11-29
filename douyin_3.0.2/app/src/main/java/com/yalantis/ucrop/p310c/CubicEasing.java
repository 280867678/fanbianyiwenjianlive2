package com.yalantis.ucrop.p310c;

/* renamed from: com.yalantis.ucrop.c.b */
/* loaded from: classes2.dex */
public final class CubicEasing {
    /* renamed from: a */
    public static float m4228a(float f, float f2, float f3, float f4) {
        float f5 = (f / f4) - 1.0f;
        return (f3 * ((f5 * f5 * f5) + 1.0f)) + f2;
    }

    /* renamed from: b */
    public static float m4227b(float f, float f2, float f3, float f4) {
        float f5 = f / f4;
        return (f3 * f5 * f5 * f5) + f2;
    }

    /* renamed from: c */
    public static float m4226c(float f, float f2, float f3, float f4) {
        float f5;
        float f6 = f / (f4 / 2.0f);
        if (f6 < 1.0f) {
            f5 = (f3 / 2.0f) * f6 * f6 * f6;
        } else {
            float f7 = f6 - 2.0f;
            f5 = (f3 / 2.0f) * ((f7 * f7 * f7) + 2.0f);
        }
        return f5 + f2;
    }
}
