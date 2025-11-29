package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.f */
/* loaded from: classes2.dex */
public class EncodingUtils {
    /* renamed from: a */
    public static final boolean m6833a(byte b, int i) {
        return m6831a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m6831a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: b */
    public static final int m6829b(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: a */
    public static final byte m6832a(byte b, int i, boolean z) {
        return (byte) m6830a((int) b, i, z);
    }

    /* renamed from: a */
    public static final int m6830a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m6829b(i, i2);
    }
}
