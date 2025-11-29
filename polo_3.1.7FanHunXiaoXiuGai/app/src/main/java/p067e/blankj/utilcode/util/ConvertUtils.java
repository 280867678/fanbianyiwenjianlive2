package p067e.blankj.utilcode.util;

import com.blankj.utilcode.util.Utils;

/* renamed from: e.b.a.b.d */
/* loaded from: classes.dex */
public final class ConvertUtils {
    /* renamed from: a */
    public static int m10356a(float f) {
        return (int) ((f * Utils.m21318c().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m10355b(float f) {
        return (int) ((f / Utils.m21318c().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: c */
    public static int m10354c(float f) {
        return (int) ((f * Utils.m21318c().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
