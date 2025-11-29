package com.xiaomi.push;

import com.tencent.qcloud.core.util.IOUtils;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.xiaomi.push.bj */
/* loaded from: classes2.dex */
public class C6344bj {

    /* renamed from: a */
    private static byte[] f24105a;

    /* renamed from: a */
    private static final String f24104a = System.getProperty("line.separator");

    /* renamed from: a */
    private static char[] f24106a = new char[64];

    static {
        int i = 0;
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            i++;
            f24106a[i] = c;
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            i++;
            f24106a[i] = c2;
        }
        for (char c3 = '0'; c3 <= '9'; c3 = (char) (c3 + 1)) {
            i++;
            f24106a[i] = c3;
        }
        char[] cArr = f24106a;
        cArr[i] = '+';
        cArr[i + 1] = IOUtils.DIR_SEPARATOR_UNIX;
        f24105a = new byte[128];
        int i2 = 0;
        while (true) {
            byte[] bArr = f24105a;
            if (i2 < bArr.length) {
                bArr[i2] = -1;
                i2++;
            }
        }
        for (int i3 = 0; i3 < 64; i3++) {
            f24105a[f24106a[i3]] = (byte) i3;
        }
    }

    /* renamed from: a */
    public static String m2534a(String str) {
        return new String(m2532a(str.getBytes()));
    }

    /* renamed from: a */
    public static byte[] m2533a(String str) {
        return m2530a(str.toCharArray());
    }

    /* renamed from: a */
    public static byte[] m2530a(char[] cArr) {
        return m2529a(cArr, 0, cArr.length);
    }

    /* renamed from: a */
    public static byte[] m2529a(char[] cArr, int i, int i2) {
        char c;
        int i3;
        if (i2 % 4 == 0) {
            while (i2 > 0 && cArr[(i + i2) - 1] == '=') {
                i2--;
            }
            int i4 = (i2 * 3) / 4;
            byte[] bArr = new byte[i4];
            int i5 = i2 + i;
            int i6 = 0;
            while (i < i5) {
                int i7 = i + 1;
                char c2 = cArr[i];
                int i8 = i7 + 1;
                char c3 = cArr[i7];
                char c4 = 'A';
                if (i8 < i5) {
                    i = i8 + 1;
                    c = cArr[i8];
                } else {
                    i = i8;
                    c = 'A';
                }
                if (i < i5) {
                    i++;
                    c4 = cArr[i];
                }
                if (c2 > 127 || c3 > 127 || c > 127 || c4 > 127) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                byte[] bArr2 = f24105a;
                byte b = bArr2[c2];
                byte b2 = bArr2[c3];
                byte b3 = bArr2[c];
                byte b4 = bArr2[c4];
                if (b < 0 || b2 < 0 || b3 < 0 || b4 < 0) {
                    throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
                }
                int i9 = (b << 2) | (b2 >>> 4);
                int i10 = ((b2 & 15) << 4) | (b3 >>> 2);
                int i11 = ((b3 & 3) << 6) | b4;
                int i12 = i6 + 1;
                bArr[i6] = (byte) i9;
                if (i12 < i4) {
                    i3 = i12 + 1;
                    bArr[i12] = (byte) i10;
                } else {
                    i3 = i12;
                }
                if (i3 < i4) {
                    i6 = i3 + 1;
                    bArr[i3] = (byte) i11;
                } else {
                    i6 = i3;
                }
            }
            return bArr;
        }
        throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
    }

    /* renamed from: a */
    public static char[] m2532a(byte[] bArr) {
        return m2531a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static char[] m2531a(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6 = ((i2 * 4) + 2) / 3;
        char[] cArr = new char[((i2 + 2) / 3) * 4];
        int i7 = i2 + i;
        int i8 = 0;
        while (i < i7) {
            int i9 = i + 1;
            int i10 = bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i9 < i7) {
                i3 = i9 + 1;
                i4 = bArr[i9] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            } else {
                i3 = i9;
                i4 = 0;
            }
            if (i3 < i7) {
                i = i3 + 1;
                i5 = bArr[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            } else {
                i = i3;
                i5 = 0;
            }
            int i11 = i10 >>> 2;
            int i12 = ((i10 & 3) << 4) | (i4 >>> 4);
            int i13 = ((i4 & 15) << 2) | (i5 >>> 6);
            int i14 = i5 & 63;
            int i15 = i8 + 1;
            char[] cArr2 = f24106a;
            cArr[i8] = cArr2[i11];
            int i16 = i15 + 1;
            cArr[i15] = cArr2[i12];
            char c = '=';
            cArr[i16] = i16 < i6 ? cArr2[i13] : '=';
            int i17 = i16 + 1;
            if (i17 < i6) {
                c = f24106a[i14];
            }
            cArr[i17] = c;
            i8 = i17 + 1;
        }
        return cArr;
    }

    /* renamed from: b */
    public static String m2528b(String str) {
        return new String(m2533a(str));
    }
}
