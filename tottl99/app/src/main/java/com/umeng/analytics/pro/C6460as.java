package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.as */
/* loaded from: classes.dex */
public class C6460as {
    /* renamed from: a */
    public static final byte m28239a(byte b, int i, boolean z) {
        return (byte) m28240a((int) b, i, z);
    }

    /* renamed from: a */
    public static final int m28240a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m28252b(i, i2);
    }

    /* renamed from: a */
    public static final int m28241a(byte[] bArr) {
        return m28242a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m28242a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final long m28243a(long j, int i, boolean z) {
        return z ? j | (1 << i) : m28253b(j, i);
    }

    /* renamed from: a */
    public static final short m28244a(short s, int i, boolean z) {
        return (short) m28240a((int) s, i, z);
    }

    /* renamed from: a */
    public static final void m28245a(int i, byte[] bArr) {
        m28246a(i, bArr, 0);
    }

    /* renamed from: a */
    public static final void m28246a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
    }

    /* renamed from: a */
    public static final boolean m28247a(byte b, int i) {
        return m28248a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m28248a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static final boolean m28249a(long j, int i) {
        return (j & (1 << i)) != 0;
    }

    /* renamed from: a */
    public static final boolean m28250a(short s, int i) {
        return m28248a((int) s, i);
    }

    /* renamed from: b */
    public static final byte m28251b(byte b, int i) {
        return (byte) m28252b((int) b, i);
    }

    /* renamed from: b */
    public static final int m28252b(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: b */
    public static final long m28253b(long j, int i) {
        return j & (~(1 << i));
    }

    /* renamed from: b */
    public static final short m28254b(short s, int i) {
        return (short) m28252b((int) s, i);
    }
}
