package com.huxq17.floatball.libarary.p267c;

import android.content.Context;

/* renamed from: com.huxq17.floatball.libarary.c.b */
/* loaded from: classes2.dex */
public class DensityUtil {
    /* renamed from: a */
    private static float m14786a(float f) {
        if (f <= 1.0f) {
            return 1.0f;
        }
        if (f <= 1.5d) {
            return 1.5f;
        }
        if (f <= 2.0f) {
            return 2.0f;
        }
        if (f <= 3.0f) {
            return 3.0f;
        }
        return f;
    }

    /* renamed from: a */
    public static int m14784a(Context context, float f) {
        return (int) ((f * m14785a(context)) + 0.5f);
    }

    /* renamed from: b */
    public static int m14783b(Context context, float f) {
        return (int) ((f / m14785a(context)) + 0.5f);
    }

    /* renamed from: c */
    public static int m14782c(Context context, float f) {
        return (int) ((f / m14785a(context)) + 0.5f);
    }

    /* renamed from: d */
    public static int m14781d(Context context, float f) {
        return (int) ((f * m14785a(context)) + 0.5f);
    }

    /* renamed from: a */
    private static float m14785a(Context context) {
        return m14786a(context.getResources().getDisplayMetrics().scaledDensity);
    }
}
