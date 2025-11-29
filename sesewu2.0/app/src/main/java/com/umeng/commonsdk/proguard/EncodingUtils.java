package com.umeng.commonsdk.proguard;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;

/* renamed from: com.umeng.commonsdk.proguard.f */
/* loaded from: classes.dex */
public class EncodingUtils {
    /* renamed from: a */
    public static final void m10591a(int i, byte[] bArr) {
        m10590a(i, bArr, 0);
    }

    /* renamed from: a */
    public static final boolean m10593a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    /* renamed from: a */
    public static final boolean m10589a(long j, int i) {
        return (j & (1 << i)) != 0;
    }

    /* renamed from: b */
    public static final byte m10583b(byte b, int i) {
        return (byte) m10582b((int) b, i);
    }

    /* renamed from: b */
    public static final int m10582b(int i, int i2) {
        return i & (~(1 << i2));
    }

    /* renamed from: b */
    public static final long m10581b(long j, int i) {
        return j & (~(1 << i));
    }

    /* renamed from: a */
    public static final void m10590a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & NeuQuant.maxnetpos);
        bArr[i2 + 1] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
        bArr[i2 + 2] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
        bArr[i2 + 3] = (byte) (i & NeuQuant.maxnetpos);
    }

    /* renamed from: b */
    public static final short m10580b(short s, int i) {
        return (short) m10582b((int) s, i);
    }

    /* renamed from: a */
    public static final int m10585a(byte[] bArr) {
        return m10584a(bArr, 0);
    }

    /* renamed from: a */
    public static final int m10584a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static final boolean m10595a(byte b, int i) {
        return m10593a((int) b, i);
    }

    /* renamed from: a */
    public static final boolean m10587a(short s, int i) {
        return m10593a((int) s, i);
    }

    /* renamed from: a */
    public static final byte m10594a(byte b, int i, boolean z) {
        return (byte) m10592a((int) b, i, z);
    }

    /* renamed from: a */
    public static final short m10586a(short s, int i, boolean z) {
        return (short) m10592a((int) s, i, z);
    }

    /* renamed from: a */
    public static final int m10592a(int i, int i2, boolean z) {
        return z ? i | (1 << i2) : m10582b(i, i2);
    }

    /* renamed from: a */
    public static final long m10588a(long j, int i, boolean z) {
        return z ? j | (1 << i) : m10581b(j, i);
    }
}
