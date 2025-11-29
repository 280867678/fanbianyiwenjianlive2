package e.f.a.e.c.f;

import android.content.Context;

/* compiled from: DensityUtil.java */
/* loaded from: classes.dex */
public class b {
    public static float a(float f2) {
        if (f2 <= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 1.5d) {
            return 1.5f;
        }
        if (f2 <= 2.0f) {
            return 2.0f;
        }
        if (f2 <= 3.0f) {
            return 3.0f;
        }
        return f2;
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * a(context)) + 0.5f);
    }

    public static float a(Context context) {
        return a(context.getResources().getDisplayMetrics().scaledDensity);
    }
}
