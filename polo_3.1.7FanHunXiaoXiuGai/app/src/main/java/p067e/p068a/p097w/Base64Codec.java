package p067e.p068a.p097w;

import com.amazonaws.util.CodecUtils;

/* renamed from: e.a.w.c */
/* loaded from: classes.dex */
public class Base64Codec implements Codec {

    /* renamed from: a */
    public final byte[] f12082a = CodecUtils.toBytesDirect("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* compiled from: Base64Codec.java */
    /* renamed from: e.a.w.c$a */
    /* loaded from: classes.dex */
    public static class C3951a {

        /* renamed from: a */
        public static final byte[] f12083a = m10498b();

        /* renamed from: b */
        public static byte[] m10498b() {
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

    /* renamed from: a */
    public byte[] m10505a(byte[] bArr) {
        int length = bArr.length / 3;
        int length2 = bArr.length % 3;
        int i = 0;
        if (length2 == 0) {
            byte[] bArr2 = new byte[length * 4];
            int i2 = 0;
            while (i < bArr.length) {
                m10500d(bArr, i, bArr2, i2);
                i += 3;
                i2 += 4;
            }
            return bArr2;
        }
        byte[] bArr3 = new byte[(length + 1) * 4];
        int i3 = 0;
        while (i < bArr.length - length2) {
            m10500d(bArr, i, bArr3, i3);
            i += 3;
            i3 += 4;
        }
        if (length2 == 1) {
            m10502b(bArr, i, bArr3, i3);
        } else if (length2 == 2) {
            m10501c(bArr, i, bArr3, i3);
        }
        return bArr3;
    }

    /* renamed from: b */
    public void m10502b(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f12082a;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i4 = i3 + 1;
        bArr2[i3] = bArr3[(b & 3) << 4];
        bArr2[i4] = com.tencent.cos.xml.p039s3.Base64Codec.PAD;
        bArr2[i4 + 1] = com.tencent.cos.xml.p039s3.Base64Codec.PAD;
    }

    /* renamed from: c */
    public void m10501c(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f12082a;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i5 = i3 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 3) << 4) | ((b2 >>> 4) & 15)];
        bArr2[i5] = bArr3[(b2 & 15) << 2];
        bArr2[i5 + 1] = com.tencent.cos.xml.p039s3.Base64Codec.PAD;
    }

    /* renamed from: d */
    public void m10500d(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        byte[] bArr3 = this.f12082a;
        int i4 = i + 1;
        byte b = bArr[i];
        bArr2[i2] = bArr3[(b >>> 2) & 63];
        int i5 = i3 + 1;
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        bArr2[i3] = bArr3[((b & 3) << 4) | ((b2 >>> 4) & 15)];
        byte b3 = bArr[i6];
        bArr2[i5] = bArr3[((b2 & 15) << 2) | ((b3 >>> 6) & 3)];
        bArr2[i5 + 1] = bArr3[b3 & 63];
    }

    /* renamed from: a */
    public void m10503a(byte[] bArr, int i, byte[] bArr2, int i2) {
        int i3 = i2 + 1;
        int i4 = i + 1;
        int i5 = i4 + 1;
        int a = m10507a(bArr[i4]);
        bArr2[i2] = (byte) ((m10507a(bArr[i]) << 2) | ((a >>> 4) & 3));
        int i6 = i5 + 1;
        int a2 = m10507a(bArr[i5]);
        bArr2[i3] = (byte) (((a & 15) << 4) | ((a2 >>> 2) & 15));
        bArr2[i3 + 1] = (byte) (m10507a(bArr[i6]) | ((a2 & 3) << 6));
    }

    /* renamed from: a */
    public void m10506a(int i, byte[] bArr, int i2, byte[] bArr2, int i3) {
        int i4 = i3 + 1;
        int i5 = i2 + 1;
        int i6 = i5 + 1;
        int a = m10507a(bArr[i5]);
        bArr2[i3] = (byte) ((m10507a(bArr[i2]) << 2) | ((a >>> 4) & 3));
        if (i == 1) {
            CodecUtils.sanityCheckLastPos(a, 15);
            return;
        }
        int i7 = i4 + 1;
        int i8 = i6 + 1;
        int a2 = m10507a(bArr[i6]);
        bArr2[i4] = (byte) ((15 & (a2 >>> 2)) | ((a & 15) << 4));
        if (i == 2) {
            CodecUtils.sanityCheckLastPos(a2, 3);
        } else {
            bArr2[i7] = (byte) (((a2 & 3) << 6) | m10507a(bArr[i8]));
        }
    }

    /* renamed from: a */
    public byte[] m10504a(byte[] bArr, int i) {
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
                m10503a(bArr, i5, bArr2, i6);
                i5 += 4;
                i6 += 3;
            }
            if (i4 < 3) {
                m10506a(i4, bArr, i5, bArr2, i6);
            }
            return bArr2;
        }
        throw new IllegalArgumentException("Input is expected to be encoded in multiple of 4 bytes but found: " + i);
    }

    /* renamed from: a */
    public int m10507a(byte b) {
        byte b2 = C3951a.f12083a[b];
        if (b2 > -1) {
            return b2;
        }
        throw new IllegalArgumentException("Invalid base 64 character: '" + ((char) b) + "'");
    }
}
