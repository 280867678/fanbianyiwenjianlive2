package com.amazonaws.util;

import com.umeng.commonsdk.proguard.C16075n;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class Base64Codec implements Codec {

    /* renamed from: a */
    private static final int f9137a = 26;

    /* renamed from: b */
    private static final int f9138b = 52;

    /* renamed from: c */
    private static final int f9139c = 62;

    /* renamed from: d */
    private static final int f9140d = 63;

    /* renamed from: e */
    private static final int f9141e = 71;

    /* renamed from: f */
    private static final int f9142f = -4;

    /* renamed from: g */
    private static final int f9143g = -19;

    /* renamed from: h */
    private static final int f9144h = -16;

    /* renamed from: i */
    private static final int f9145i = 3;

    /* renamed from: j */
    private static final int f9146j = 4;

    /* renamed from: k */
    private static final int f9147k = 6;

    /* renamed from: l */
    private static final int f9148l = 3;

    /* renamed from: m */
    private static final int f9149m = 15;

    /* renamed from: n */
    private static final int f9150n = 63;

    /* renamed from: o */
    private static final byte f9151o = 61;

    /* renamed from: p */
    private final byte[] f9152p;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LazyHolder {

        /* renamed from: a */
        private static final byte[] f9153a = m61973b();

        private LazyHolder() {
        }

        /* renamed from: b */
        private static byte[] m61973b() {
            byte[] bArr = new byte[123];
            for (int i = 0; i <= 122; i++) {
                if (i >= 65 && i <= 90) {
                    bArr[i] = (byte) (i - 65);
                } else if (i >= 48 && i <= 57) {
                    bArr[i] = (byte) (i + 4);
                } else if (i == 43) {
                    bArr[i] = (byte) (i + 19);
                } else if (i == 47) {
                    bArr[i] = (byte) (i + 16);
                } else if (i < 97 || i > 122) {
                    bArr[i] = -1;
                } else {
                    bArr[i] = (byte) (i - 71);
                }
            }
            return bArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Base64Codec() {
        this.f9152p = CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    }

    protected Base64Codec(byte[] bArr) {
        this.f9152p = bArr;
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public byte[] mo61961a(byte[] bArr) {
        int length = bArr.length / 3;
        int length2 = bArr.length % 3;
        int i = 0;
        if (length2 == 0) {
            byte[] bArr2 = new byte[length * 4];
            int i2 = 0;
            while (i < bArr.length) {
                m61978a(bArr, i, bArr2, i2);
                i += 3;
                i2 += 4;
            }
            return bArr2;
        }
        byte[] bArr3 = new byte[(length + 1) * 4];
        int i3 = 0;
        while (i < bArr.length - length2) {
            m61978a(bArr, i, bArr3, i3);
            i += 3;
            i3 += 4;
        }
        if (length2 == 1) {
            m61976c(bArr, i, bArr3, i3);
        } else if (length2 == 2) {
            m61977b(bArr, i, bArr3, i3);
        }
        return bArr3;
    }

    /* renamed from: a */
    void m61978a(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9152p;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 3) << 4) | ((b2 >>> 4) & 15)];
        byte b3 = bArr[i6];
        bArr2[i5] = bArr3[((b2 & C16075n.f50006m) << 2) | ((b3 >>> 6) & 3)];
        bArr2[i5 + 1] = bArr3[b3 & 63];
    }

    /* renamed from: b */
    void m61977b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9152p;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i5 = i3 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 3) << 4) | ((b2 >>> 4) & 15)];
        bArr2[i5] = bArr3[(b2 & C16075n.f50006m) << 2];
        bArr2[i5 + 1] = f9151o;
    }

    /* renamed from: c */
    void m61976c(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9152p;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i4 = i3 + 1;
        bArr2[i3] = bArr3[(b & 3) << 4];
        bArr2[i4] = f9151o;
        bArr2[i4 + 1] = f9151o;
    }

    /* renamed from: d */
    void m61975d(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        int i4 = i + 1;
        int i5 = i4 + 1;
        int a = m61980a(bArr[i4]);
        bArr2[i2] = (byte) ((m61980a(bArr[i]) << 2) | ((a >>> 4) & 3));
        int i6 = i5 + 1;
        int a2 = m61980a(bArr[i5]);
        bArr2[i3] = (byte) (((a & 15) << 4) | ((a2 >>> 2) & 15));
        bArr2[i3 + 1] = (byte) (m61980a(bArr[i6]) | ((a2 & 3) << 6));
    }

    /* renamed from: a */
    void m61979a(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = i3 + 1;
        int i5 = i2 + 1;
        int i6 = i5 + 1;
        int a = m61980a(bArr[i5]);
        bArr2[i3] = (byte) ((m61980a(bArr[i2]) << 2) | ((a >>> 4) & 3));
        if (i == 1) {
            CodecUtils.sanityCheckLastPos(a, 15);
            return;
        }
        int i7 = i4 + 1;
        int i8 = i6 + 1;
        int a2 = m61980a(bArr[i6]);
        bArr2[i4] = (byte) ((15 & (a2 >>> 2)) | ((a & 15) << 4));
        if (i == 2) {
            CodecUtils.sanityCheckLastPos(a2, 3);
        } else {
            bArr2[i7] = (byte) (((a2 & 3) << 6) | m61980a(bArr[i8]));
        }
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public byte[] mo61960a(byte[] bArr, int i) {
        if (i % 4 == 0) {
            int i2 = i - 1;
            int i3 = 0;
            while (i3 < 2 && i2 > -1 && bArr[i2] == 61) {
                i2--;
                i3++;
            }
            int i4 = 1;
            if (i3 == 0) {
                i4 = 3;
            } else if (i3 == 1) {
                i4 = 2;
            } else if (i3 != 2) {
                throw new Error("Impossible");
            }
            byte[] bArr2 = new byte[((i / 4) * 3) - (3 - i4)];
            int i5 = 0;
            int i6 = 0;
            while (i6 < bArr2.length - (i4 % 3)) {
                m61975d(bArr, i5, bArr2, i6);
                i5 += 4;
                i6 += 3;
            }
            if (i4 < 3) {
                m61979a(i4, bArr, i5, bArr2, i6);
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 4 bytes but found: " + i);
    }

    /* renamed from: a */
    protected int m61980a(byte b) {
        byte b2 = LazyHolder.f9153a[b];
        if (b2 > -1) {
            return b2;
        }
        throw new IllegalArgumentException("Invalid base 64 character: '" + ((char) b) + "'");
    }
}
