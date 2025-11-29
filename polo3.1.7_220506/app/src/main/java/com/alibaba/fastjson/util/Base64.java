package com.alibaba.fastjson.util;

import java.util.Arrays;

/* loaded from: classes.dex */
public class Base64 {

    /* renamed from: CA */
    public static final char[] f242CA = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    /* renamed from: IA */
    public static final int[] f243IA = new int[256];

    static {
        Arrays.fill(f243IA, -1);
        int length = f242CA.length;
        for (int i = 0; i < length; i++) {
            f243IA[f242CA[i]] = i;
        }
        f243IA[61] = 0;
    }

    public static byte[] decodeFast(char[] cArr, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && f243IA[cArr[i]] < 0) {
            i++;
        }
        while (i5 > 0 && f243IA[cArr[i5]] < 0) {
            i5--;
        }
        int i6 = cArr[i5] == '=' ? cArr[i5 + (-1)] == '=' ? 2 : 1 : 0;
        int i7 = (i5 - i) + 1;
        if (i2 > 76) {
            i3 = (cArr[76] == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i8 = (((i7 - i3) * 6) >> 3) - i6;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            int[] iArr = f243IA;
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = (iArr[cArr[i10]] << 18) | (iArr[cArr[i13]] << 12);
            int i16 = i14 + 1;
            int i17 = i15 | (iArr[cArr[i14]] << 6);
            int i18 = i16 + 1;
            int i19 = i17 | iArr[cArr[i16]];
            int i20 = i11 + 1;
            bArr[i11] = (byte) (i19 >> 16);
            int i21 = i20 + 1;
            bArr[i20] = (byte) (i19 >> 8);
            i11 = i21 + 1;
            bArr[i21] = (byte) i19;
            if (i3 <= 0 || (i12 = i12 + 1) != 19) {
                i10 = i18;
            } else {
                i10 = i18 + 2;
                i12 = 0;
            }
        }
        if (i11 < i8) {
            int i22 = 0;
            while (i10 <= i5 - i6) {
                i10++;
                i4 |= f243IA[cArr[i10]] << (18 - (i22 * 6));
                i22++;
            }
            int i23 = 16;
            while (i11 < i8) {
                i11++;
                bArr[i11] = (byte) (i4 >> i23);
                i23 -= 8;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && f243IA[str.charAt(i)] < 0) {
            i++;
        }
        while (i5 > 0 && f243IA[str.charAt(i5)] < 0) {
            i5--;
        }
        int i6 = str.charAt(i5) == '=' ? str.charAt(i5 + (-1)) == '=' ? 2 : 1 : 0;
        int i7 = (i5 - i) + 1;
        if (i2 > 76) {
            i3 = (str.charAt(76) == '\r' ? i7 / 78 : 0) << 1;
        } else {
            i3 = 0;
        }
        int i8 = (((i7 - i3) * 6) >> 3) - i6;
        byte[] bArr = new byte[i8];
        int i9 = (i8 / 3) * 3;
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            int i13 = i10 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = i15 + 1;
            int i17 = (f243IA[str.charAt(i10)] << 18) | (f243IA[str.charAt(i13)] << 12) | (f243IA[str.charAt(i14)] << 6) | f243IA[str.charAt(i15)];
            int i18 = i11 + 1;
            bArr[i11] = (byte) (i17 >> 16);
            int i19 = i18 + 1;
            bArr[i18] = (byte) (i17 >> 8);
            i11 = i19 + 1;
            bArr[i19] = (byte) i17;
            if (i3 <= 0 || (i12 = i12 + 1) != 19) {
                i10 = i16;
            } else {
                i10 = i16 + 2;
                i12 = 0;
            }
        }
        if (i11 < i8) {
            int i20 = 0;
            while (i10 <= i5 - i6) {
                i10++;
                i4 |= f243IA[str.charAt(i10)] << (18 - (i20 * 6));
                i20++;
            }
            int i21 = 16;
            while (i11 < i8) {
                i11++;
                bArr[i11] = (byte) (i4 >> i21);
                i21 -= 8;
            }
        }
        return bArr;
    }

    public static byte[] decodeFast(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i3 = length - 1;
        int i4 = 0;
        while (i4 < i3 && f243IA[str.charAt(i4) & 255] < 0) {
            i4++;
        }
        while (i3 > 0 && f243IA[str.charAt(i3) & 255] < 0) {
            i3--;
        }
        int i5 = str.charAt(i3) == '=' ? str.charAt(i3 + (-1)) == '=' ? 2 : 1 : 0;
        int i6 = (i3 - i4) + 1;
        if (length > 76) {
            i = (str.charAt(76) == '\r' ? i6 / 78 : 0) << 1;
        } else {
            i = 0;
        }
        int i7 = (((i6 - i) * 6) >> 3) - i5;
        byte[] bArr = new byte[i7];
        int i8 = (i7 / 3) * 3;
        int i9 = i4;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            int i12 = i9 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            int i15 = i14 + 1;
            int i16 = (f243IA[str.charAt(i9)] << 18) | (f243IA[str.charAt(i12)] << 12) | (f243IA[str.charAt(i13)] << 6) | f243IA[str.charAt(i14)];
            int i17 = i10 + 1;
            bArr[i10] = (byte) (i16 >> 16);
            int i18 = i17 + 1;
            bArr[i17] = (byte) (i16 >> 8);
            i10 = i18 + 1;
            bArr[i18] = (byte) i16;
            if (i <= 0 || (i11 = i11 + 1) != 19) {
                i9 = i15;
            } else {
                i9 = i15 + 2;
                i11 = 0;
            }
        }
        if (i10 < i7) {
            int i19 = 0;
            while (i9 <= i3 - i5) {
                i9++;
                i2 |= f243IA[str.charAt(i9)] << (18 - (i19 * 6));
                i19++;
            }
            int i20 = 16;
            while (i10 < i7) {
                i10++;
                bArr[i10] = (byte) (i2 >> i20);
                i20 -= 8;
            }
        }
        return bArr;
    }
}
