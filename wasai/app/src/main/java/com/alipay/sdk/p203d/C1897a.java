package com.alipay.sdk.p203d;

import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.tencent.qcloud.core.util.IOUtils;

/* renamed from: com.alipay.sdk.d.a */
/* loaded from: classes.dex */
public final class C1897a {

    /* renamed from: a */
    private static final byte[] f8265a = new byte[128];

    /* renamed from: b */
    private static final char[] f8266b = new char[64];

    /* renamed from: a */
    private static boolean m16448a(char c) {
        return c == '=';
    }

    static {
        int i;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < 128; i4++) {
            f8265a[i4] = -1;
        }
        for (int i5 = 90; i5 >= 65; i5--) {
            f8265a[i5] = (byte) (i5 - 65);
        }
        int i6 = 122;
        while (true) {
            i = 26;
            if (i6 < 97) {
                break;
            }
            f8265a[i6] = (byte) ((i6 - 97) + 26);
            i6--;
        }
        int i7 = 57;
        while (true) {
            i2 = 52;
            if (i7 < 48) {
                break;
            }
            f8265a[i7] = (byte) ((i7 - 48) + 52);
            i7--;
        }
        byte[] bArr = f8265a;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i8 = 0; i8 <= 25; i8++) {
            f8266b[i8] = (char) (i8 + 65);
        }
        int i9 = 0;
        while (i <= 51) {
            f8266b[i] = (char) (i9 + 97);
            i++;
            i9++;
        }
        while (i2 <= 61) {
            f8266b[i2] = (char) (i3 + 48);
            i2++;
            i3++;
        }
        char[] cArr = f8266b;
        cArr[62] = '+';
        cArr[63] = IOUtils.DIR_SEPARATOR_UNIX;
    }

    /* renamed from: b */
    private static boolean m16445b(char c) {
        return c < 128 && f8265a[c] != -1;
    }

    /* renamed from: a */
    public static String m16446a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i = length % 24;
        int i2 = length / 24;
        char[] cArr = new char[(i != 0 ? i2 + 1 : i2) * 4];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i3 + 1;
            byte b = bArr[i3];
            int i7 = i6 + 1;
            byte b2 = bArr[i6];
            i3 = i7 + 1;
            byte b3 = bArr[i7];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            byte b6 = (byte) ((b & Byte.MIN_VALUE) == 0 ? b >> 2 : (b >> 2) ^ 192);
            byte b7 = (byte) ((b2 & Byte.MIN_VALUE) == 0 ? b2 >> 4 : (b2 >> 4) ^ GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN);
            int i8 = (b3 & Byte.MIN_VALUE) == 0 ? b3 >> 6 : (b3 >> 6) ^ 252;
            int i9 = i4 + 1;
            char[] cArr2 = f8266b;
            cArr[i4] = cArr2[b6];
            int i10 = i9 + 1;
            cArr[i9] = cArr2[(b5 << 4) | b7];
            int i11 = i10 + 1;
            cArr[i10] = cArr2[(b4 << 2) | ((byte) i8)];
            i4 = i11 + 1;
            cArr[i11] = cArr2[b3 & 63];
        }
        if (i == 8) {
            byte b8 = bArr[i3];
            byte b9 = (byte) (b8 & 3);
            int i12 = (b8 & Byte.MIN_VALUE) == 0 ? b8 >> 2 : (b8 >> 2) ^ 192;
            int i13 = i4 + 1;
            char[] cArr3 = f8266b;
            cArr[i4] = cArr3[(byte) i12];
            int i14 = i13 + 1;
            cArr[i13] = cArr3[b9 << 4];
            cArr[i14] = '=';
            cArr[i14 + 1] = '=';
        } else if (i == 16) {
            byte b10 = bArr[i3];
            byte b11 = bArr[i3 + 1];
            byte b12 = (byte) (b11 & 15);
            byte b13 = (byte) (b10 & 3);
            byte b14 = (byte) ((b10 & Byte.MIN_VALUE) == 0 ? b10 >> 2 : (b10 >> 2) ^ 192);
            int i15 = (b11 & Byte.MIN_VALUE) == 0 ? b11 >> 4 : (b11 >> 4) ^ GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN;
            int i16 = i4 + 1;
            char[] cArr4 = f8266b;
            cArr[i4] = cArr4[b14];
            int i17 = i16 + 1;
            cArr[i16] = cArr4[((byte) i15) | (b13 << 4)];
            cArr[i17] = cArr4[b12 << 2];
            cArr[i17 + 1] = '=';
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static byte[] m16447a(String str) {
        int i;
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        if (charArray == null) {
            i = 0;
        } else {
            int length = charArray.length;
            i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char c = charArray[i2];
                if (!(c == ' ' || c == '\r' || c == '\n' || c == '\t')) {
                    i++;
                    charArray[i] = charArray[i2];
                }
            }
        }
        if (i % 4 != 0) {
            return null;
        }
        int i3 = i / 4;
        if (i3 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i3 * 3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < i3 - 1) {
            int i7 = i5 + 1;
            char c2 = charArray[i5];
            if (m16445b(c2)) {
                int i8 = i7 + 1;
                char c3 = charArray[i7];
                if (m16445b(c3)) {
                    int i9 = i8 + 1;
                    char c4 = charArray[i8];
                    if (m16445b(c4)) {
                        i5 = i9 + 1;
                        char c5 = charArray[i9];
                        if (m16445b(c5)) {
                            byte[] bArr2 = f8265a;
                            byte b = bArr2[c2];
                            byte b2 = bArr2[c3];
                            byte b3 = bArr2[c4];
                            byte b4 = bArr2[c5];
                            int i10 = i6 + 1;
                            bArr[i6] = (byte) ((b << 2) | (b2 >> 4));
                            int i11 = i10 + 1;
                            bArr[i10] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i6 = i11 + 1;
                            bArr[i11] = (byte) ((b3 << 6) | b4);
                            i4++;
                        }
                    }
                }
            }
            return null;
        }
        int i12 = i5 + 1;
        char c6 = charArray[i5];
        if (m16445b(c6)) {
            int i13 = i12 + 1;
            char c7 = charArray[i12];
            if (m16445b(c7)) {
                byte[] bArr3 = f8265a;
                byte b5 = bArr3[c6];
                byte b6 = bArr3[c7];
                int i14 = i13 + 1;
                char c8 = charArray[i13];
                char c9 = charArray[i14];
                if (m16445b(c8) && m16445b(c9)) {
                    byte[] bArr4 = f8265a;
                    byte b7 = bArr4[c8];
                    byte b8 = bArr4[c9];
                    int i15 = i6 + 1;
                    bArr[i6] = (byte) ((b5 << 2) | (b6 >> 4));
                    bArr[i15] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
                    bArr[i15 + 1] = (byte) (b8 | (b7 << 6));
                    return bArr;
                } else if (!m16448a(c8) || !m16448a(c9)) {
                    if (m16448a(c8) || !m16448a(c9)) {
                        return null;
                    }
                    byte b9 = f8265a[c8];
                    if ((b9 & 3) != 0) {
                        return null;
                    }
                    int i16 = i4 * 3;
                    byte[] bArr5 = new byte[i16 + 2];
                    System.arraycopy(bArr, 0, bArr5, 0, i16);
                    bArr5[i6] = (byte) ((b5 << 2) | (b6 >> 4));
                    bArr5[i6 + 1] = (byte) (((b9 >> 2) & 15) | ((b6 & 15) << 4));
                    return bArr5;
                } else if ((b6 & 15) != 0) {
                    return null;
                } else {
                    int i17 = i4 * 3;
                    byte[] bArr6 = new byte[i17 + 1];
                    System.arraycopy(bArr, 0, bArr6, 0, i17);
                    bArr6[i6] = (byte) ((b5 << 2) | (b6 >> 4));
                    return bArr6;
                }
            }
        }
        return null;
    }
}
