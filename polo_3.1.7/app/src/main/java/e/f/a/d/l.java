package e.f.a.d;

import android.content.Context;

/* compiled from: DensityUtil.java */
/* loaded from: classes.dex */
public class l {
    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
