package com.alibaba.fastjson.util;

import java.util.Arrays;

/* loaded from: classes.dex */
public class Base64 {
    public static final char[] CA = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    public static final int[] IA = new int[256];

    static {
        Arrays.fill(IA, -1);
        int length = CA.length;
        for (int i2 = 0; i2 < length; i2++) {
            IA[CA[i2]] = i2;
        }
        IA[61] = 0;
    }

    public static byte[] decodeFast(char[] cArr, int i2, int i3) {
        int i4;
        int i5 = 0;
        if (i3 == 0) {
            return new byte[0];
        }
        int i6 = (i2 + i3) - 1;
        while (i2 < i6 && IA[cArr[i2]] < 0) {
            i2++;
        }
        while (i6 > 0 && IA[cArr[i6]] < 0) {
            i6--;
        }
        int i7 = cArr[i6] == '=' ? cArr[i6 + (-1)] == '=' ? 2 : 1 : 0;
        int i8 = (i6 - i2) + 1;
        if (i3 > 76) {
            i4 = (cArr[76] == '\r' ? i8 / 78 : 0) << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i7;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = i2;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int[] iArr = IA;
            int i14 = i11 + 1;
            int i15 = i14 + 1;
            int i16 = (iArr[cArr[i11]] << 18) | (iArr[cArr[i14]] << 12);
            int i17 = i15 + 1;
            int i18 = i16 | (iArr[cArr[i15]] << 6);
            int i19 = i17 + 1;
            int i20 = i18 | iArr[cArr[i17]];
            int i21 = i12 + 1;
            bArr[i12] = (byte) (i20 >> 16);
            int i22 = i21 + 1;
            bArr[i21] = (byte) (i20 >> 8);
            i12 = i22 + 1;
            bArr[i22] = (byte) i20;
            if (i4 <= 0 || (i13 = i13 + 1) != 19) {
                i11 = i19;
            } else {
                i11 = i19 + 2;
                i13 = 0;
            }
        }
        if (i12 < i9) {
            int i23 = 0;
            while (i11 <= i6 - i7) {
                i11++;
                i5 |= IA[cArr[i11]] << (18 - (i23 * 6));
                i23++;
            }
            int i24 = 16;
            while (i12 < i9) {
                i12++;
                bArr[i12] = (byte) (i5 >> i24);
                i24 -= 8;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str, int i2, int i3) {
        int i4;
        int i5 = 0;
        if (i3 == 0) {
            return new byte[0];
        }
        int i6 = (i2 + i3) - 1;
        while (i2 < i6 && IA[str.charAt(i2)] < 0) {
            i2++;
        }
        while (i6 > 0 && IA[str.charAt(i6)] < 0) {
            i6--;
        }
        int i7 = str.charAt(i6) == '=' ? str.charAt(i6 + (-1)) == '=' ? 2 : 1 : 0;
        int i8 = (i6 - i2) + 1;
        if (i3 > 76) {
            i4 = (str.charAt(76) == '\r' ? i8 / 78 : 0) << 1;
        } else {
            i4 = 0;
        }
        int i9 = (((i8 - i4) * 6) >> 3) - i7;
        byte[] bArr = new byte[i9];
        int i10 = (i9 / 3) * 3;
        int i11 = i2;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            int i14 = i11 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = (IA[str.charAt(i11)] << 18) | (IA[str.charAt(i14)] << 12) | (IA[str.charAt(i15)] << 6) | IA[str.charAt(i16)];
            int i19 = i12 + 1;
            bArr[i12] = (byte) (i18 >> 16);
            int i20 = i19 + 1;
            bArr[i19] = (byte) (i18 >> 8);
            i12 = i20 + 1;
            bArr[i20] = (byte) i18;
            if (i4 <= 0 || (i13 = i13 + 1) != 19) {
                i11 = i17;
            } else {
                i11 = i17 + 2;
                i13 = 0;
            }
        }
        if (i12 < i9) {
            int i21 = 0;
            while (i11 <= i6 - i7) {
                i11++;
                i5 |= IA[str.charAt(i11)] << (18 - (i21 * 6));
                i21++;
            }
            int i22 = 16;
            while (i12 < i9) {
                i12++;
                bArr[i12] = (byte) (i5 >> i22);
                i22 -= 8;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str) {
        int i2;
        int length = str.length();
        int i3 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i4 = length - 1;
        int i5 = 0;
        while (i5 < i4 && IA[str.charAt(i5) & 255] < 0) {
            i5++;
        }
        while (i4 > 0 && IA[str.charAt(i4) & 255] < 0) {
            i4--;
        }
        int i6 = str.charAt(i4) == '=' ? str.charAt(i4 + (-1)) == '=' ? 2 : 1 : 0;
        int i7 = (i4 - i5) + 1;
        if (length > 76) {
            i2 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i2 = 0;
        }
        int i8 = (((i7 - i2) * 6) >> 3) - i6;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = i5;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = (IA[str.charAt(i10)] << 18) | (IA[str.charAt(i13)] << 12) | (IA[str.charAt(i14)] << 6) | IA[str.charAt(i15)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i2 <= 0 || (i12 = i12 + 1) != 19) {
                i10 = i16;
            } else {
                i10 = i16 + 2;
                i12 = 0;
            }
        }
        if (i11 < i8) {
            int i20 = 0;
            while (i10 <= i4 - i6) {
                i10++;
                i3 |= IA[str.charAt(i10)] << (18 - (i20 * 6));
                i20++;
            }
            int i21 = 16;
            while (i11 < i8) {
                i11++;
                bArr[i11] = (byte) (i3 >> i21);
                i21 -= 8;
            }
        }
        return bArr;
    }
}
