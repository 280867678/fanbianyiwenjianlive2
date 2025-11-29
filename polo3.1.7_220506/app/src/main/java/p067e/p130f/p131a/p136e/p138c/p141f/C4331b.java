package p067e.p130f.p131a.p136e.p138c.p141f;

import android.content.Context;

/* compiled from: DensityUtil.java */
/* renamed from: e.f.a.e.c.f.b */
/* loaded from: classes.dex */
public class C4331b {
    /* renamed from: a */
    public static float m9028a(float f) {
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
    public static int m9026a(Context context, float f) {
        return (int) ((f * m9027a(context)) + 0.5f);
    }

    /* renamed from: a */
    public static float m9027a(Context context) {
        return m9028a(context.getResources().getDisplayMetrics().scaledDensity);
    }
}
