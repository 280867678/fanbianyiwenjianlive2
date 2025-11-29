package com.hex.wanshiwu.v2.nidongde.wqsq.util;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.util.WQSQResponseUtil */
/* loaded from: classes2.dex */
public class WQSQResponseUtil {

    /* renamed from: a */
    public static final byte[] f31681a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* renamed from: a */
    public static final String m10458a(String str, String str2) {
        try {
            byte[] a = m10456a(m10459a(str), str2);
            if (a == null) {
                return null;
            }
            return new String(a, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m10451b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String a = m10458a(str, "weichats");
        return a == null ? str : a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
        if (r2 != (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
        r1.write(r2 | ((r5 & 3) << 6));
        r2 = r3;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final byte[] m10459a(java.lang.String r8) {
        /*
            byte[] r8 = r8.getBytes()
            int r0 = r8.length
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>(r0)
            r2 = 0
        Lb:
            if (r2 >= r0) goto L87
        Ld:
            int r3 = r2 + 1
            byte[] r4 = com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQResponseUtil.f31681a
            r2 = r8[r2]
            r2 = r4[r2]
            r4 = -1
            if (r3 >= r0) goto L1d
            if (r2 == r4) goto L1b
            goto L1d
        L1b:
            r2 = r3
            goto Ld
        L1d:
            if (r2 != r4) goto L21
            goto L87
        L21:
            int r5 = r3 + 1
            byte[] r6 = com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQResponseUtil.f31681a
            r3 = r8[r3]
            r3 = r6[r3]
            if (r5 >= r0) goto L30
            if (r3 == r4) goto L2e
            goto L30
        L2e:
            r3 = r5
            goto L21
        L30:
            if (r3 != r4) goto L33
            goto L87
        L33:
            int r2 = r2 << 2
            r6 = r3 & 48
            int r6 = r6 >>> 4
            r2 = r2 | r6
            r1.write(r2)
        L3d:
            int r2 = r5 + 1
            r5 = r8[r5]
            r6 = 61
            if (r5 != r6) goto L4a
            byte[] r8 = r1.toByteArray()
            return r8
        L4a:
            byte[] r7 = com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQResponseUtil.f31681a
            r5 = r7[r5]
            if (r2 >= r0) goto L55
            if (r5 == r4) goto L53
            goto L55
        L53:
            r5 = r2
            goto L3d
        L55:
            if (r5 != r4) goto L58
            goto L87
        L58:
            r3 = r3 & 15
            int r3 = r3 << 4
            r7 = r5 & 60
            int r7 = r7 >>> 2
            r3 = r3 | r7
            r1.write(r3)
        L64:
            int r3 = r2 + 1
            r2 = r8[r2]
            if (r2 != r6) goto L6f
            byte[] r8 = r1.toByteArray()
            return r8
        L6f:
            byte[] r7 = com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQResponseUtil.f31681a
            r2 = r7[r2]
            if (r3 >= r0) goto L7a
            if (r2 == r4) goto L78
            goto L7a
        L78:
            r2 = r3
            goto L64
        L7a:
            if (r2 != r4) goto L7d
            goto L87
        L7d:
            r4 = r5 & 3
            int r4 = r4 << 6
            r2 = r2 | r4
            r1.write(r2)
            r2 = r3
            goto Lb
        L87:
            byte[] r8 = r1.toByteArray()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.wqsq.util.WQSQResponseUtil.m10459a(java.lang.String):byte[]");
    }

    /* renamed from: a */
    public static final byte[] m10456a(byte[] bArr, String str) {
        try {
            return m10454a(bArr, str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static final byte[] m10454a(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 0) {
            return bArr;
        }
        int[] a = m10455a(bArr, false);
        m10452a(a, m10455a(m10457a(bArr2), false));
        return m10453a(a, true);
    }

    /* renamed from: a */
    public static int m10460a(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        return ((i ^ i2) + (iArr[(i4 & 3) ^ i5] ^ i3)) ^ (((i3 >>> 5) ^ (i2 << 2)) + ((i2 >>> 3) ^ (i3 << 4)));
    }

    /* renamed from: a */
    public static int[] m10452a(int[] iArr, int[] iArr2) {
        int length = iArr.length - 1;
        if (length < 1) {
            return iArr;
        }
        int i = iArr[0];
        for (int i2 = ((52 / (length + 1)) + 6) * (-1640531527); i2 != 0; i2 += 1640531527) {
            int i3 = (i2 >>> 2) & 3;
            int i4 = i;
            int i5 = length;
            while (i5 > 0) {
                i4 = iArr[i5] - m10460a(i2, i4, iArr[i5 - 1], i5, i3, iArr2);
                iArr[i5] = i4;
                i5--;
            }
            i = iArr[0] - m10460a(i2, i4, iArr[length], i5, i3, iArr2);
            iArr[0] = i;
        }
        return iArr;
    }

    /* renamed from: a */
    public static byte[] m10457a(byte[] bArr) {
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
    public static int[] m10455a(byte[] bArr, boolean z) {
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
    public static byte[] m10453a(int[] iArr, boolean z) {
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
}
