package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.as */
/* loaded from: classes.dex */
public class C6487as {
    /* renamed from: a */
    public static final byte m3900a(byte b, int i, boolean z) {
        return (byte) m3898a((int) b, i, z);
    }

    /* renamed from: a */
    public static final int m3898a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m3888b(i, i2);
    }

    /* renamed from: a */
    public static final int m3891a(byte[] bArr) {
        return m3890a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m3890a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final long m3894a(long j, int i, boolean z) {
        return z ? j | (1 << i) : m3887b(j, i);
    }

    /* renamed from: a */
    public static final short m3892a(short s, int i, boolean z) {
        return (short) m3898a((int) s, i, z);
    }

    /* renamed from: a */
    public static final void m3897a(int i, byte[] bArr) {
        m3896a(i, bArr, 0);
    }

    /* renamed from: a */
    public static final void m3896a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
    }

    /* renamed from: a */
    public static final boolean m3901a(byte b, int i) {
        return m3899a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m3899a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static final boolean m3895a(long j, int i) {
        return (j & (1 << i)) != 0;
    }

    /* renamed from: a */
    public static final boolean m3893a(short s, int i) {
        return m3899a((int) s, i);
    }

    /* renamed from: b */
    public static final byte m3889b(byte b, int i) {
        return (byte) m3888b((int) b, i);
    }

    /* renamed from: b */
    public static final int m3888b(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: b */
    public static final long m3887b(long j, int i) {
        return j & (~(1 << i));
    }

    /* renamed from: b */
    public static final short m3886b(short s, int i) {
        return (short) m3888b((int) s, i);
    }
}
