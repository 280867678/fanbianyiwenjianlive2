package com.amazonaws.util;

import com.umeng.commonsdk.proguard.C16075n;

/* loaded from: classes2.dex */
abstract class AbstractBase32Codec implements Codec {

    /* renamed from: a */
    private static final int f9110a = 3;

    /* renamed from: b */
    private static final int f9111b = 4;

    /* renamed from: c */
    private static final int f9112c = 5;

    /* renamed from: d */
    private static final int f9113d = 8;

    /* renamed from: e */
    private static final int f9114e = 3;

    /* renamed from: f */
    private static final int f9115f = 7;

    /* renamed from: g */
    private static final int f9116g = 15;

    /* renamed from: h */
    private static final int f9117h = 31;

    /* renamed from: i */
    private static final byte f9118i = 61;

    /* renamed from: j */
    private final byte[] f9119j;

    /* renamed from: a */
    protected abstract int mo61983a(byte b);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractBase32Codec(byte[] bArr) {
        this.f9119j = bArr;
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public final byte[] mo61961a(byte[] bArr) {
        int length = bArr.length / 5;
        int length2 = bArr.length % 5;
        int i = 0;
        if (length2 == 0) {
            byte[] bArr2 = new byte[length * 8];
            int i2 = 0;
            while (i < bArr.length) {
                m61999a(bArr, i, bArr2, i2);
                i += 5;
                i2 += 8;
            }
            return bArr2;
        }
        byte[] bArr3 = new byte[(length + 1) * 8];
        int i3 = 0;
        while (i < bArr.length - length2) {
            m61999a(bArr, i, bArr3, i3);
            i += 5;
            i3 += 8;
        }
        if (length2 == 1) {
            m61995e(bArr, i, bArr3, i3);
        } else if (length2 == 2) {
            m61996d(bArr, i, bArr3, i3);
        } else if (length2 == 3) {
            m61997c(bArr, i, bArr3, i3);
        } else if (length2 == 4) {
            m61998b(bArr, i, bArr3, i3);
        }
        return bArr3;
    }

    /* renamed from: a */
    private final void m61999a(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9119j;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 3) & 31];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 7) << 2) | ((b2 >>> 6) & 3)];
        int i7 = i5 + 1;
        bArr2[i5] = bArr3[(b2 >>> 1) & 31];
        int i8 = i7 + 1;
        int i9 = i6 + 1;
        byte b3 = bArr[i6];
        bArr2[i7] = bArr3[((b2 & 1) << 4) | ((b3 >>> 4) & 15)];
        int i10 = i8 + 1;
        int i11 = i9 + 1;
        byte b4 = bArr[i9];
        bArr2[i8] = bArr3[((b3 & C16075n.f50006m) << 1) | ((b4 >>> 7) & 1)];
        int i12 = i10 + 1;
        bArr2[i10] = bArr3[(b4 >>> 2) & 31];
        byte b5 = bArr[i11];
        bArr2[i12] = bArr3[((b4 & 3) << 3) | ((b5 >>> 5) & 7)];
        bArr2[i12 + 1] = bArr3[b5 & 31];
    }

    /* renamed from: b */
    private final void m61998b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9119j;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 3) & 31];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 7) << 2) | ((b2 >>> 6) & 3)];
        int i7 = i5 + 1;
        bArr2[i5] = bArr3[(b2 >>> 1) & 31];
        int i8 = i7 + 1;
        int i9 = i6 + 1;
        byte b3 = bArr[i6];
        bArr2[i7] = bArr3[((b2 & 1) << 4) | ((b3 >>> 4) & 15)];
        int i10 = i8 + 1;
        byte b4 = bArr[i9];
        bArr2[i8] = bArr3[((b3 & C16075n.f50006m) << 1) | ((b4 >>> 7) & 1)];
        int i11 = i10 + 1;
        bArr2[i10] = bArr3[(b4 >>> 2) & 31];
        bArr2[i11] = bArr3[(b4 & 3) << 3];
        bArr2[i11 + 1] = f9118i;
    }

    /* renamed from: c */
    private final void m61997c(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9119j;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 3) & 31];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 7) << 2) | ((b2 >>> 6) & 3)];
        int i7 = i5 + 1;
        bArr2[i5] = bArr3[(b2 >>> 1) & 31];
        int i8 = i7 + 1;
        byte b3 = bArr[i6];
        bArr2[i7] = bArr3[((b2 & 1) << 4) | ((b3 >>> 4) & 15)];
        int i9 = i8 + 1;
        bArr2[i8] = bArr3[(b3 & C16075n.f50006m) << 1];
        for (int i10 = 0; i10 < 3; i10++) {
            i9++;
            bArr2[i9] = f9118i;
        }
    }

    /* renamed from: d */
    private final void m61996d(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9119j;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 3) & 31];
        int i5 = i3 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 7) << 2) | ((b2 >>> 6) & 3)];
        int i6 = i5 + 1;
        bArr2[i5] = bArr3[(b2 >>> 1) & 31];
        int i7 = i6 + 1;
        bArr2[i6] = bArr3[(b2 & 1) << 4];
        for (int i8 = 0; i8 < 4; i8++) {
            i7++;
            bArr2[i7] = f9118i;
        }
    }

    /* renamed from: e */
    private final void m61995e(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f9119j;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 3) & 31];
        int i4 = i3 + 1;
        bArr2[i3] = bArr3[(b & 7) << 2];
        for (int i5 = 0; i5 < 6; i5++) {
            i4++;
            bArr2[i4] = f9118i;
        }
    }

    /* renamed from: f */
    private final void m61994f(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        int i4 = i + 1;
        int i5 = i4 + 1;
        int a = mo61983a(bArr[i4]);
        bArr2[i2] = (byte) ((mo61983a(bArr[i]) << 3) | ((a >>> 2) & 7));
        int i6 = i3 + 1;
        int i7 = i5 + 1;
        int a2 = ((a & 3) << 6) | (mo61983a(bArr[i5]) << 1);
        int i8 = i7 + 1;
        int a3 = mo61983a(bArr[i7]);
        bArr2[i3] = (byte) (a2 | ((a3 >>> 4) & 1));
        int i9 = i6 + 1;
        int i10 = i8 + 1;
        int a4 = mo61983a(bArr[i8]);
        bArr2[i6] = (byte) (((a3 & 15) << 4) | ((a4 >>> 1) & 15));
        int i11 = i10 + 1;
        int a5 = ((a4 & 1) << 7) | (mo61983a(bArr[i10]) << 2);
        int i12 = i11 + 1;
        int a6 = mo61983a(bArr[i11]);
        bArr2[i9] = (byte) (a5 | ((a6 >>> 3) & 3));
        bArr2[i9 + 1] = (byte) (mo61983a(bArr[i12]) | ((a6 & 7) << 5));
    }

    /* renamed from: a */
    private final void m62000a(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = i3 + 1;
        int i5 = i2 + 1;
        int i6 = i5 + 1;
        int a = mo61983a(bArr[i5]);
        bArr2[i3] = (byte) ((mo61983a(bArr[i2]) << 3) | ((a >>> 2) & 7));
        if (i == 1) {
            CodecUtils.sanityCheckLastPos(a, 3);
            return;
        }
        int i7 = i4 + 1;
        int i8 = i6 + 1;
        int a2 = ((a & 3) << 6) | (mo61983a(bArr[i6]) << 1);
        int i9 = i8 + 1;
        int a3 = mo61983a(bArr[i8]);
        bArr2[i4] = (byte) (a2 | ((a3 >>> 4) & 1));
        if (i == 2) {
            CodecUtils.sanityCheckLastPos(a3, 15);
            return;
        }
        int i10 = i7 + 1;
        int i11 = i9 + 1;
        int a4 = mo61983a(bArr[i9]);
        bArr2[i7] = (byte) ((15 & (a4 >>> 1)) | ((a3 & 15) << 4));
        if (i == 3) {
            CodecUtils.sanityCheckLastPos(a4, 1);
            return;
        }
        int a5 = mo61983a(bArr[i11 + 1]);
        bArr2[i10] = (byte) (((a4 & 1) << 7) | (mo61983a(bArr[i11]) << 2) | ((a5 >>> 3) & 3));
        CodecUtils.sanityCheckLastPos(a5, 7);
    }

    @Override // com.amazonaws.util.Codec
    /* renamed from: a */
    public final byte[] mo61960a(byte[] bArr, int i) {
        int i2;
        if (i % 8 == 0) {
            int i3 = i - 1;
            int i4 = 0;
            while (i4 < 6 && i3 > -1 && bArr[i3] == 61) {
                i3--;
                i4++;
            }
            if (i4 == 0) {
                i2 = 5;
            } else if (i4 == 1) {
                i2 = 4;
            } else if (i4 == 3) {
                i2 = 3;
            } else if (i4 == 4) {
                i2 = 2;
            } else if (i4 == 6) {
                i2 = 1;
            } else {
                throw new IllegalArgumentException("Invalid number of paddings " + i4);
            }
            byte[] bArr2 = new byte[((i / 8) * 5) - (5 - i2)];
            int i5 = 0;
            int i6 = 0;
            while (i6 < bArr2.length - (i2 % 5)) {
                m61994f(bArr, i5, bArr2, i6);
                i5 += 8;
                i6 += 5;
            }
            if (i2 < 5) {
                m62000a(i2, bArr, i5, bArr2, i6);
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 8 bytes but found: " + i);
    }
}
