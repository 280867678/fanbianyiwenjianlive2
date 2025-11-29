package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.ap */
/* loaded from: classes3.dex */
public class C16042ap {
    /* renamed from: a */
    public static final boolean m24407a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static final boolean m24403a(long j, int i) {
        return (j & (1 << i)) != 0;
    }

    /* renamed from: b */
    public static final int m24396b(int i, int i2) {
        return i & ((1 << i2) ^ (-1));
    }

    /* renamed from: b */
    public static final long m24395b(long j, int i) {
        return j & ((1 << i) ^ (-1));
    }

    /* renamed from: a */
    public static final void m24405a(int i, byte[] bArr) {
        m24404a(i, bArr, 0);
    }

    /* renamed from: a */
    public static final void m24404a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
    }

    /* renamed from: a */
    public static final int m24399a(byte[] bArr) {
        return m24398a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m24398a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final boolean m24409a(byte b, int i) {
        return m24407a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m24401a(short s, int i) {
        return m24407a((int) s, i);
    }

    /* renamed from: b */
    public static final byte m24397b(byte b, int i) {
        return (byte) m24396b((int) b, i);
    }

    /* renamed from: b */
    public static final short m24394b(short s, int i) {
        return (short) m24396b((int) s, i);
    }

    /* renamed from: a */
    public static final byte m24408a(byte b, int i, boolean z) {
        return (byte) m24406a((int) b, i, z);
    }

    /* renamed from: a */
    public static final short m24400a(short s, int i, boolean z) {
        return (short) m24406a((int) s, i, z);
    }

    /* renamed from: a */
    public static final int m24406a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m24396b(i, i2);
    }

    /* renamed from: a */
    public static final long m24402a(long j, int i, boolean z) {
        return z ? j | (1 << i) : m24395b(j, i);
    }
}
