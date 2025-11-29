package com.hex.wanshiwu.v2.nidongde.wqsq.util;

import java.io.UnsupportedEncodingException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.util.WQSQRequestUtil */
/* loaded from: classes2.dex */
public class WQSQRequestUtil {

    /* renamed from: a */
    public static final char[] f31680a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* renamed from: a */
    public static String m10468a(String str) {
        byte[] a = m10467a(str, "weichats");
        if (a == null) {
            return null;
        }
        return m10466a(a);
    }

    /* renamed from: b */
    public static byte[] m10461b(byte[] bArr) {
        if (bArr.length == 16) {
            return bArr;
        }
        byte[] bArr2 = new byte[16];
        if (bArr.length < 16) {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, 16);
        }
        return bArr2;
    }

    /* renamed from: a */
    public static final String m10466a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length % 3;
        int length2 = bArr.length - length;
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            int i3 = i2 + 1;
            int i4 = ((bArr[i] & 255) << 16) | ((bArr[i2] & 255) << 8) | (bArr[i3] & 255);
            sb.append(f31680a[i4 >> 18]);
            sb.append(f31680a[(i4 >> 12) & 63]);
            sb.append(f31680a[(i4 >> 6) & 63]);
            sb.append(f31680a[i4 & 63]);
            i = i3 + 1;
        }
        if (length == 1) {
            int i5 = bArr[i] & 255;
            sb.append(f31680a[i5 >> 2]);
            sb.append(f31680a[(i5 & 3) << 4]);
            sb.append("==");
        } else if (length == 2) {
            int i6 = ((bArr[i] & 255) << 8) | (bArr[i + 1] & 255);
            sb.append(f31680a[i6 >> 10]);
            sb.append(f31680a[(i6 >> 4) & 63]);
            sb.append(f31680a[(i6 & 15) << 2]);
            sb.append("=");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static final byte[] m10467a(String str, String str2) {
        try {
            return m10464a(str.getBytes("UTF-8"), str2.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static final byte[] m10464a(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 0) {
            return bArr;
        }
        int[] a = m10465a(bArr, true);
        m10462a(a, m10465a(m10461b(bArr2), false));
        return m10463a(a, false);
    }

    /* renamed from: a */
    public static int m10469a(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        return ((i ^ i2) + (iArr[(i4 & 3) ^ i5] ^ i3)) ^ (((i3 >>> 5) ^ (i2 << 2)) + ((i2 >>> 3) ^ (i3 << 4)));
    }

    /* renamed from: a */
    public static int[] m10465a(byte[] bArr, boolean z) {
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

    /* renamed from: a */
    public static byte[] m10463a(int[] iArr, boolean z) {
        int i;
        int length = iArr.length << 2;
        if (z) {
            i = iArr[iArr.length - 1];
            int i2 = length - 4;
            if (i < i2 - 3 || i > i2) {
                return null;
            }
        } else {
            i = length;
        }
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (iArr[i3 >>> 2] >>> ((i3 & 3) << 3));
        }
        return bArr;
    }

    /* renamed from: a */
    public static int[] m10462a(int[] iArr, int[] iArr2) {
        int length = iArr.length - 1;
        if (length < 1) {
            return iArr;
        }
        int i = (52 / (length + 1)) + 6;
        int i2 = iArr[length];
        int i3 = 0;
        while (true) {
            i--;
            if (i <= 0) {
                return iArr;
            }
            int i4 = (-1640531527) + i3;
            int i5 = (i4 >>> 2) & 3;
            int i6 = i2;
            int i7 = 0;
            while (i7 < length) {
                int i8 = i7 + 1;
                i6 = iArr[i7] + m10469a(i4, iArr[i8], i6, i7, i5, iArr2);
                iArr[i7] = i6;
                i7 = i8;
            }
            i2 = iArr[length] + m10469a(i4, iArr[0], i6, i7, i5, iArr2);
            iArr[length] = i2;
            i3 = i4;
        }
    }
}
