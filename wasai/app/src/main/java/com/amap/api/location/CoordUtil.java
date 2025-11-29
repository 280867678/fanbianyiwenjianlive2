package com.amap.api.location;

/* loaded from: classes.dex */
public class CoordUtil {

    /* renamed from: a */
    private static boolean f11879a = false;

    public static native int convertToGcj(double[] dArr, double[] dArr2);

    public static boolean isLoadedSo() {
        return f11879a;
    }

    public static void setLoadedSo(boolean z) {
        f11879a = z;
    }
}
