package com.umeng.commonsdk.config;

/* renamed from: com.umeng.commonsdk.config.a */
/* loaded from: classes.dex */
public class BitUtils {
    /* renamed from: a */
    public static boolean m11008a(int i, int i2) {
        return i2 >= 0 && i2 <= 31 && (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static boolean m11007a(long j, int i) {
        return i >= 0 && i <= 63 && (j & (1 << i)) != 0;
    }

    /* renamed from: b */
    public static int m11006b(int i, int i2) {
        return i | (1 << i2);
    }

    /* renamed from: b */
    public static long m11005b(long j, int i) {
        return (i < 0 || i > 63) ? j : j | (1 << i);
    }

    /* renamed from: c */
    public static int m11004c(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: c */
    public static long m11003c(long j, int i) {
        return (i < 0 || i > 63) ? j : j & (~(1 << i));
    }
}
