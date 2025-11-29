package e.b.a.b;

import com.blankj.utilcode.util.Utils;

/* compiled from: ConvertUtils.java */
/* loaded from: classes.dex */
public final class d {
    public static int a(float f2) {
        return (int) ((f2 * Utils.c().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int b(float f2) {
        return (int) ((f2 / Utils.c().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static int c(float f2) {
        return (int) ((f2 * Utils.c().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
