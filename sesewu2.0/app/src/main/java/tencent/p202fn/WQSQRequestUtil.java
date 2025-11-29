package tencent.p202fn;

import java.io.UnsupportedEncodingException;

/* renamed from: tencent.fn.a */
/* loaded from: classes.dex */
public class WQSQRequestUtil {

    /* renamed from: a */
    public static final char[] f9360a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: a */
    public static int m8554a(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        return ((i ^ i2) + (iArr[(i4 & 3) ^ i5] ^ i3)) ^ (((i3 >>> 5) ^ (i2 << 2)) + ((i2 >>> 3) ^ (i3 << 4)));
    }

    /* renamed from: b */
    public static String m8553b(String str) {
        byte[] bArr;
        try {
            bArr = m8552c(str.getBytes("UTF-8"), "weichats".getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = bArr.length % 3;
        int length2 = bArr.length - length;
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            int i3 = i2 + 1;
            int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8) | (bArr[i3] & 255);
            char[] cArr = f9360a;
            sb.append(cArr[i4 >> 18]);
            sb.append(cArr[(i4 >> 12) & 63]);
            sb.append(cArr[(i4 >> 6) & 63]);
            sb.append(cArr[i4 & 63]);
            i = i3 + 1;
        }
        if (length == 1) {
            int i5 = bArr[i] & 255;
            char[] cArr2 = f9360a;
            sb.append(cArr2[i5 >> 2]);
            sb.append(cArr2[(i5 & 3) << 4]);
            sb.append("==");
        } else if (length == 2) {
            int i6 = ((bArr[i] & 255) << 8) | (bArr[i + 1] & 255);
            char[] cArr3 = f9360a;
            sb.append(cArr3[i6 >> 10]);
            sb.append(cArr3[(i6 >> 4) & 63]);
            sb.append(cArr3[(i6 & 15) << 2]);
            sb.append("=");
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static final byte[] m8552c(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 0) {
            return bArr;
        }
        int[] d = m8551d(bArr, true);
        if (bArr2.length != 16) {
            byte[] bArr3 = new byte[16];
            if (bArr2.length < 16) {
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArr3, 0, 16);
            }
            bArr2 = bArr3;
        }
        int[] d2 = m8551d(bArr2, false);
        int length = d.length - 1;
        if (length >= 1) {
            int i = (52 / (length + 1)) + 6;
            int i2 = d[length];
            int i3 = 0;
            while (true) {
                i--;
                if (i <= 0) {
                    break;
                }
                int i4 = (-1640531527) + i3;
                int i5 = (i4 >>> 2) & 3;
                int i6 = i2;
                int i7 = 0;
                while (i7 < length) {
                    int i8 = i7 + 1;
                    i6 = d[i7] + m8554a(i4, d[i8], i6, i7, i5, d2);
                    d[i7] = i6;
                    i7 = i8;
                }
                i3 = i4;
                i2 = m8554a(i3, d[0], i6, i7, i5, d2) + d[length];
                d[length] = i2;
            }
        }
        int length2 = d.length << 2;
        byte[] bArr4 = new byte[length2];
        for (int i9 = 0; i9 < length2; i9++) {
            bArr4[i9] = (byte) (d[i9 >>> 2] >>> ((i9 & 3) << 3));
        }
        return bArr4;
    }

    /* renamed from: d */
    public static int[] m8551d(byte[] bArr, boolean z) {
        int[] iArr;
        int length = (bArr.length & 3) == 0 ? bArr.length >>> 2 : (bArr.length >>> 2) + 1;
        if (z) {
            iArr = new int[length + 1];
            iArr[length] = bArr.length;
        } else {
            iArr = new int[length];
        }
        int length2 = bArr.length;
        for (int i = 0; i < length2; i++) {
            int i2 = i >>> 2;
            iArr[i2] = iArr[i2] | ((bArr[i] & 255) << ((i & 3) << 3));
        }
        return iArr;
    }
}
