package com.xiaomi.push;

import com.fasterxml.jackson.core.C4781d;
import com.umeng.commonsdk.proguard.C16075n;

/* renamed from: com.xiaomi.push.ap */
/* loaded from: classes3.dex */
public class C16797ap {

    /* renamed from: a */
    private static final String f52765a = System.getProperty("line.separator");

    /* renamed from: b */
    private static char[] f52766b = new char[64];

    /* renamed from: c */
    private static byte[] f52767c;

    static {
        int i = 0;
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            i++;
            f52766b[i] = c;
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            i++;
            f52766b[i] = c2;
        }
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            i++;
            f52766b[i] = c3;
        }
        char[] cArr = f52766b;
        cArr[i] = '+';
        cArr[i + 1] = C4781d.f14060a;
        f52767c = new byte[128];
        int i2 = 0;
        while (true) {
            byte[] bArr = f52767c;
            if (i2 < bArr.length) {
                bArr[i2] = -1;
                i2++;
            }
        }
        for (int i3 = 0; i3 < 64; i3++) {
            f52767c[f52766b[i3]] = (byte) i3;
        }
    }

    /* renamed from: a */
    public static String m21367a(String str) {
        return new String(m21366a(str.getBytes()));
    }

    /* renamed from: a */
    public static byte[] m21364a(char[] cArr) {
        return m21363a(cArr, 0, cArr.length);
    }

    /* renamed from: a */
    public static byte[] m21363a(char[] cArr, int i, int i2) {
        int i3;
        char c;
        int i4;
        if (i2 % 4 == 0) {
            while (i2 > 0 && cArr[(i + i2) - 1] == '=') {
                i2--;
            }
            int i5 = (i2 * 3) / 4;
            byte[] bArr = new byte[i5];
            int i6 = i2 + i;
            int i7 = 0;
            while (i < i6) {
                int i8 = i + 1;
                char c2 = cArr[i];
                int i9 = i8 + 1;
                char c3 = cArr[i8];
                char c4 = 'A';
                if (i9 < i6) {
                    i3 = i9 + 1;
                    c = cArr[i9];
                } else {
                    i3 = i9;
                    c = 'A';
                }
                if (i3 < i6) {
                    i3++;
                    c4 = cArr[i3];
                }
                if (c2 > 127 || c3 > 127 || c > 127 || c4 > 127) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                byte[] bArr2 = f52767c;
                byte b = bArr2[c2];
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c];
                byte b4 = bArr2[c4];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                int i10 = (b << 2) | (b2 >>> 4);
                int i11 = ((b2 & C16075n.f50006m) << 4) | (b3 >>> 2);
                int i12 = ((b3 & 3) << 6) | b4;
                int i13 = i7 + 1;
                bArr[i7] = (byte) i10;
                if (i13 < i5) {
                    i4 = i13 + 1;
                    bArr[i13] = (byte) i11;
                } else {
                    i4 = i13;
                }
                if (i4 < i5) {
                    i7 = i4 + 1;
                    bArr[i4] = (byte) i12;
                } else {
                    i7 = i4;
                }
                i = i3;
            }
            return bArr;
        }
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }

    /* renamed from: a */
    public static char[] m21366a(byte[] bArr) {
        return m21365a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static char[] m21365a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = ((i2 * 4) + 2) / 3;
        char[] cArr = new char[((i2 + 2) / 3) * 4];
        int i8 = i2 + i;
        int i9 = 0;
        while (i < i8) {
            int i10 = i + 1;
            int i11 = bArr[i] & 255;
            if (i10 < i8) {
                i3 = i10 + 1;
                i4 = bArr[i10] & 255;
            } else {
                i3 = i10;
                i4 = 0;
            }
            if (i3 < i8) {
                i5 = i3 + 1;
                i6 = bArr[i3] & 255;
            } else {
                i5 = i3;
                i6 = 0;
            }
            int i12 = i11 >>> 2;
            int i13 = ((i11 & 3) << 4) | (i4 >>> 4);
            int i14 = ((i4 & 15) << 2) | (i6 >>> 6);
            int i15 = i6 & 63;
            int i16 = i9 + 1;
            char[] cArr2 = f52766b;
            cArr[i9] = cArr2[i12];
            int i17 = i16 + 1;
            cArr[i16] = cArr2[i13];
            char c = '=';
            cArr[i17] = i17 < i7 ? cArr2[i14] : '=';
            int i18 = i17 + 1;
            if (i18 < i7) {
                c = f52766b[i15];
            }
            cArr[i18] = c;
            i9 = i18 + 1;
            i = i5;
        }
        return cArr;
    }

    /* renamed from: b */
    public static String m21362b(String str) {
        return new String(m21361c(str));
    }

    /* renamed from: c */
    public static byte[] m21361c(String str) {
        return m21364a(str.toCharArray());
    }
}
