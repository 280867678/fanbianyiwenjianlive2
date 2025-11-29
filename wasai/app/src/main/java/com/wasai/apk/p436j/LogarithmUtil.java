package com.wasai.apk.p436j;

/* renamed from: com.wasai.apk.j.l */
/* loaded from: classes2.dex */
public class LogarithmUtil {
    /* renamed from: a */
    public static double m3847a(int i, int i2) {
        return Math.log(i) / Math.log(i2);
    }

    /* renamed from: b */
    public static int m3846b(int i, int i2) {
        double a = m3847a(i, i2);
        int i3 = (int) a;
        return ((double) i3) == a ? i : (int) Math.pow(i2, i3 + 1);
    }
}
