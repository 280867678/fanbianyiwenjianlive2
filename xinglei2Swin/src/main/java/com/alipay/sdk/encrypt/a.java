package com.alipay.sdk.encrypt;

import com.seven.movie.common.utils.IOUtils;
import okio.Utf8;

public final class a {
    private static final int a = 128;
    private static final int b = 64;
    private static final int c = 24;
    private static final int d = 8;
    private static final int e = 16;
    private static final int f = 4;
    private static final int g = -128;
    private static final char h = '=';
    private static final byte[] i = new byte[128];
    private static final char[] j = new char[64];

    private static boolean a(char c) {
        if (!(c == ' ' || c == '\r' || c == '\n')) {
            if (c != '\t') {
                return false;
            }
        }
        return true;
    }

    private static boolean b(char c) {
        return c == h;
    }

    static {
        int i;
        int i2;
        int i3 = 0;
        for (i = 0; i < 128; i++) {
            i[i] = (byte) -1;
        }
        for (i2 = 90; i2 >= 65; i2--) {
            i[i2] = (byte) (i2 - 65);
        }
        i2 = 122;
        while (true) {
            i = 26;
            if (i2 < 97) {
                break;
            }
            i[i2] = (byte) ((i2 - 97) + 26);
            i2--;
        }
        i2 = 57;
        while (true) {
            int i4 = 52;
            if (i2 < 48) {
                break;
            }
            i[i2] = (byte) ((i2 - 48) + 52);
            i2--;
        }
        byte[] bArr = i;
        bArr[43] = (byte) 62;
        bArr[47] = Utf8.REPLACEMENT_BYTE;
        for (i2 = 0; i2 <= 25; i2++) {
            j[i2] = (char) (i2 + 65);
        }
        i2 = 0;
        while (i <= 51) {
            j[i] = (char) (i2 + 97);
            i++;
            i2++;
        }
        while (i4 <= 61) {
            j[i4] = (char) (i3 + 48);
            i4++;
            i3++;
        }
        char[] cArr = j;
        cArr[62] = '+';
        cArr[63] = IOUtils.DIR_SEPARATOR_UNIX;
    }

    private static boolean c(char c) {
        return c < '' && i[c] != '￿';
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return "";
        }
        int i = length % 24;
        length /= 24;
        char[] cArr = new char[((i != 0 ? length + 1 : length) * 4)];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int i5 = i3 + 1;
            byte b = bArr[i3];
            int i6 = i5 + 1;
            byte b2 = bArr[i5];
            int i7 = i6 + 1;
            byte b3 = bArr[i6];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            int i8 = b & g;
            i3 = b >> 2;
            if (i8 != 0) {
                i3 ^= 192;
            }
            b = (byte) i3;
            i8 = b2 & g;
            i5 = b2 >> 4;
            if (i8 != 0) {
                i5 ^= 240;
            }
            b2 = (byte) i5;
            byte b6 = (byte) ((b3 & g) == 0 ? b3 >> 6 : (b3 >> 6) ^ 252);
            int i9 = i4 + 1;
            char[] cArr2 = j;
            cArr[i4] = cArr2[b];
            i3 = i9 + 1;
            cArr[i9] = cArr2[(b5 << 4) | b2];
            i4 = i3 + 1;
            cArr[i3] = cArr2[(b4 << 2) | b6];
            i3 = i4 + 1;
            cArr[i4] = cArr2[b3 & 63];
            i2++;
            i4 = i3;
            i3 = i7;
        }
        byte b7;
        int i10;
        if (i == 8) {
            bArr = bArr[i3];
            b7 = (byte) (bArr & 3);
            i = bArr & g;
            bArr >>= 2;
            if (i != 0) {
                bArr ^= 192;
            }
            bArr = (byte) bArr;
            i = i4 + 1;
            char[] cArr3 = j;
            cArr[i4] = cArr3[bArr];
            bArr = i + 1;
            cArr[i] = cArr3[b7 << 4];
            i10 = bArr + 1;
            cArr[bArr] = h;
            cArr[i10] = h;
        } else if (i == 16) {
            b7 = bArr[i3];
            bArr = bArr[i3 + 1];
            byte b8 = (byte) (bArr & 15);
            byte b9 = (byte) (b7 & 3);
            i3 = b7 & g;
            i10 = b7 >> 2;
            if (i3 != 0) {
                i10 ^= 192;
            }
            b7 = (byte) i10;
            i3 = bArr & g;
            bArr >>= 4;
            if (i3 != 0) {
                bArr ^= 240;
            }
            bArr = (byte) bArr;
            i3 = i4 + 1;
            char[] cArr4 = j;
            cArr[i4] = cArr4[b7];
            i10 = i3 + 1;
            cArr[i3] = cArr4[bArr | (b9 << 4)];
            bArr = i10 + 1;
            cArr[i10] = cArr4[b8 << 2];
            cArr[bArr] = h;
        }
        return new String(cArr);
    }

    public static byte[] a(String str) {
        byte[] bArr = null;
        if (str == null) {
            return null;
        }
        char[] toCharArray = str.toCharArray();
        int a = a(toCharArray);
        if (a % 4 != 0) {
            return null;
        }
        a /= 4;
        if (a == 0) {
            return new byte[0];
        }
        char c;
        Object obj = new byte[(a * 3)];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < a - 1) {
            int i4;
            char c2;
            int i5 = i2 + 1;
            c = toCharArray[i2];
            if (c(c)) {
                i4 = i5 + 1;
                c2 = toCharArray[i5];
                if (c(c2)) {
                    int i6 = i4 + 1;
                    char c3 = toCharArray[i4];
                    if (c(c3)) {
                        int i7 = i6 + 1;
                        char c4 = toCharArray[i6];
                        if (c(c4)) {
                            byte[] bArr2 = i;
                            byte b = bArr2[c];
                            byte b2 = bArr2[c2];
                            byte b3 = bArr2[c3];
                            byte b4 = bArr2[c4];
                            int i8 = i3 + 1;
                            obj[i3] = (byte) ((b << 2) | (b2 >> 4));
                            i2 = i8 + 1;
                            obj[i8] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i3 = i2 + 1;
                            obj[i2] = (byte) ((b3 << 6) | b4);
                            i++;
                            i2 = i7;
                        }
                    }
                }
            }
            return null;
        }
        a = i2 + 1;
        c = toCharArray[i2];
        if (c(c)) {
            i5 = a + 1;
            char c5 = toCharArray[a];
            if (c(c5)) {
                byte[] bArr3 = i;
                b = bArr3[c];
                byte b5 = bArr3[c5];
                i4 = i5 + 1;
                c2 = toCharArray[i5];
                str = toCharArray[i4];
                if (c(c2)) {
                    if (c(str)) {
                        bArr = i;
                        byte b6 = bArr[c2];
                        str = bArr[str];
                        int i9 = i3 + 1;
                        obj[i3] = (byte) ((b << 2) | (b5 >> 4));
                        i = i9 + 1;
                        obj[i9] = (byte) (((b5 & 15) << 4) | ((b6 >> 2) & 15));
                        obj[i] = (byte) (str | (b6 << 6));
                        return obj;
                    }
                }
                if (b(c2) && b(str)) {
                    if ((b5 & 15) != null) {
                        return null;
                    }
                    i *= 3;
                    str = new byte[(i + 1)];
                    System.arraycopy(obj, 0, str, 0, i);
                    str[i3] = (byte) ((b << 2) | (b5 >> 4));
                    return str;
                } else if (!(b(c2) || b(str) == null)) {
                    str = i[c2];
                    if ((str & 3) != 0) {
                        return null;
                    }
                    i *= 3;
                    bArr = new byte[(i + 2)];
                    System.arraycopy(obj, 0, bArr, 0, i);
                    int i10 = i3 + 1;
                    bArr[i3] = (byte) ((b << 2) | (b5 >> 4));
                    bArr[i10] = (byte) (((str >> 2) & 15) | ((b5 & 15) << 4));
                }
            }
        }
        return bArr;
    }

    private static int a(char[] cArr) {
        int i = 0;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i2 = 0;
        while (i < length) {
            if (!a(cArr[i])) {
                int i3 = i2 + 1;
                cArr[i2] = cArr[i];
                i2 = i3;
            }
            i++;
        }
        return i2;
    }
}
