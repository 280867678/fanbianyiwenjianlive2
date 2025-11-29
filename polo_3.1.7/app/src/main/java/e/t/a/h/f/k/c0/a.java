package e.t.a.h.f.k.c0;

import android.content.Context;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public class a {
    public static float a(Context context, float f2) {
        return (f2 * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float b(Context context, float f2) {
        return f2 * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
