package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.as */
/* loaded from: classes2.dex */
public class C6829as {
    /* renamed from: a */
    public static final byte m4029a(byte b, int i, boolean z) {
        return (byte) m4027a((int) b, i, z);
    }

    /* renamed from: a */
    public static final int m4027a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m4017b(i, i2);
    }

    /* renamed from: a */
    public static final int m4020a(byte[] bArr) {
        return m4019a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m4019a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final long m4023a(long j, int i, boolean z) {
        return z ? j | (1 << i) : m4016b(j, i);
    }

    /* renamed from: a */
    public static final short m4021a(short s, int i, boolean z) {
        return (short) m4027a((int) s, i, z);
    }

    /* renamed from: a */
    public static final void m4026a(int i, byte[] bArr) {
        m4025a(i, bArr, 0);
    }

    /* renamed from: a */
    public static final void m4025a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
    }

    /* renamed from: a */
    public static final boolean m4030a(byte b, int i) {
        return m4028a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m4028a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static final boolean m4024a(long j, int i) {
        return (j & (1 << i)) != 0;
    }

    /* renamed from: a */
    public static final boolean m4022a(short s, int i) {
        return m4028a((int) s, i);
    }

    /* renamed from: b */
    public static final byte m4018b(byte b, int i) {
        return (byte) m4017b((int) b, i);
    }

    /* renamed from: b */
    public static final int m4017b(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: b */
    public static final long m4016b(long j, int i) {
        return j & (~(1 << i));
    }

    /* renamed from: b */
    public static final short m4015b(short s, int i) {
        return (short) m4017b((int) s, i);
    }
}
