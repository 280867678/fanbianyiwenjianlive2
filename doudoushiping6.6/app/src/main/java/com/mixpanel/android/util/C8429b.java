package com.mixpanel.android.util;

import com.fasterxml.jackson.core.C4781d;
import com.umeng.commonsdk.proguard.C16075n;

/* renamed from: com.mixpanel.android.util.b */
/* loaded from: classes3.dex */
public class C8429b {

    /* renamed from: a */
    private static char[] f27239a = new char[64];

    /* renamed from: b */
    private static byte[] f27240b;

    static {
        int i = 0;
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            i++;
            f27239a[i] = c;
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            i++;
            f27239a[i] = c2;
        }
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            i++;
            f27239a[i] = c3;
        }
        char[] cArr = f27239a;
        cArr[i] = '+';
        cArr[i + 1] = C4781d.f14060a;
        f27240b = new byte[128];
        int i2 = 0;
        while (true) {
            byte[] bArr = f27240b;
            if (i2 < bArr.length) {
                bArr[i2] = -1;
                i2++;
            }
        }
        for (int i3 = 0; i3 < 64; i3++) {
            f27240b[f27239a[i3]] = (byte) i3;
        }
    }

    /* renamed from: a */
    public static String m42409a(String str) {
        return new String(m42408a(str.getBytes()));
    }

    /* renamed from: a */
    public static char[] m42408a(byte[] bArr) {
        return m42407a(bArr, bArr.length);
    }

    /* renamed from: a */
    public static char[] m42407a(byte[] bArr, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = ((i * 4) + 2) / 3;
        char[] cArr = new char[((i + 2) / 3) * 4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i) {
            int i9 = i7 + 1;
            int i10 = bArr[i7] & 255;
            if (i9 < i) {
                i2 = i9 + 1;
                i3 = bArr[i9] & 255;
            } else {
                i2 = i9;
                i3 = 0;
            }
            if (i2 < i) {
                i4 = i2 + 1;
                i5 = bArr[i2] & 255;
            } else {
                i4 = i2;
                i5 = 0;
            }
            int i11 = i10 >>> 2;
            int i12 = ((i10 & 3) << 4) | (i3 >>> 4);
            int i13 = ((i3 & 15) << 2) | (i5 >>> 6);
            int i14 = i5 & 63;
            int i15 = i8 + 1;
            char[] cArr2 = f27239a;
            cArr[i8] = cArr2[i11];
            int i16 = i15 + 1;
            cArr[i15] = cArr2[i12];
            char c = '=';
            cArr[i16] = i16 < i6 ? cArr2[i13] : '=';
            int i17 = i16 + 1;
            if (i17 < i6) {
                c = f27239a[i14];
            }
            cArr[i17] = c;
            i8 = i17 + 1;
            i7 = i4;
        }
        return cArr;
    }

    /* renamed from: b */
    public static String m42405b(String str) {
        return new String(m42404c(str));
    }

    /* renamed from: c */
    public static byte[] m42404c(String str) {
        return m42406a(str.toCharArray());
    }

    /* renamed from: a */
    public static byte[] m42406a(char[] cArr) {
        int i;
        char c;
        int i2;
        int length = cArr.length;
        if (length % 4 == 0) {
            while (length > 0 && cArr[length - 1] == '=') {
                length--;
            }
            int i3 = (length * 3) / 4;
            byte[] bArr = new byte[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < length; i5 = i) {
                int i6 = i5 + 1;
                char c2 = cArr[i5];
                int i7 = i6 + 1;
                char c3 = cArr[i6];
                char c4 = 'A';
                if (i7 < length) {
                    i = i7 + 1;
                    c = cArr[i7];
                } else {
                    i = i7;
                    c = 'A';
                }
                if (i < length) {
                    i++;
                    c4 = cArr[i];
                }
                if (c2 > 127 || c3 > 127 || c > 127 || c4 > 127) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                byte[] bArr2 = f27240b;
                byte b = bArr2[c2];
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c];
                byte b4 = bArr2[c4];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                int i8 = (b << 2) | (b2 >>> 4);
                int i9 = ((b2 & C16075n.f50006m) << 4) | (b3 >>> 2);
                int i10 = ((b3 & 3) << 6) | b4;
                int i11 = i4 + 1;
                bArr[i4] = (byte) i8;
                if (i11 < i3) {
                    i2 = i11 + 1;
                    bArr[i11] = (byte) i9;
                } else {
                    i2 = i11;
                }
                if (i2 < i3) {
                    i4 = i2 + 1;
                    bArr[i2] = (byte) i10;
                } else {
                    i4 = i2;
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }
}
