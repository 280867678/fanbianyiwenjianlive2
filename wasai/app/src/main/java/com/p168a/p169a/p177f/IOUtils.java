package com.p168a.p169a.p177f;

import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.zhihu.matisse.filter.Filter;
import io.agora.rtc.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Properties;

/* renamed from: com.a.a.f.d */
/* loaded from: classes.dex */
public class IOUtils {

    /* renamed from: a */
    public static final Properties f7818a = new Properties();

    /* renamed from: b */
    public static final Charset f7819b = Charset.forName("UTF-8");

    /* renamed from: c */
    public static final char[] f7820c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d */
    public static final boolean[] f7821d = new boolean[256];

    /* renamed from: e */
    public static final boolean[] f7822e;

    /* renamed from: f */
    public static final byte[] f7823f;

    /* renamed from: g */
    public static final byte[] f7824g;

    /* renamed from: h */
    public static final boolean[] f7825h;

    /* renamed from: i */
    public static final boolean[] f7826i;

    /* renamed from: j */
    public static final char[] f7827j;

    /* renamed from: k */
    public static final char[] f7828k;

    /* renamed from: l */
    static final char[] f7829l;

    /* renamed from: m */
    static final char[] f7830m;

    /* renamed from: n */
    static final char[] f7831n;

    /* renamed from: o */
    static final int[] f7832o;

    /* renamed from: p */
    public static final char[] f7833p;

    /* renamed from: q */
    public static final int[] f7834q;

    /* renamed from: a */
    public static int m16930a(long j) {
        long j2 = 10;
        for (int i = 1; i < 19; i++) {
            if (j < j2) {
                return i;
            }
            j2 *= 10;
        }
        return 19;
    }

    static {
        char c = 0;
        while (true) {
            boolean[] zArr = f7821d;
            if (c >= zArr.length) {
                break;
            }
            if (c >= 'A' && c <= 'Z') {
                zArr[c] = true;
            } else if (c >= 'a' && c <= 'z') {
                f7821d[c] = true;
            } else if (c == '_') {
                f7821d[c] = true;
            }
            c = (char) (c + 1);
        }
        f7822e = new boolean[256];
        char c2 = 0;
        while (true) {
            boolean[] zArr2 = f7822e;
            if (c2 < zArr2.length) {
                if (c2 >= 'A' && c2 <= 'Z') {
                    zArr2[c2] = true;
                } else if (c2 >= 'a' && c2 <= 'z') {
                    f7822e[c2] = true;
                } else if (c2 == '_') {
                    f7822e[c2] = true;
                } else if (c2 >= '0' && c2 <= '9') {
                    f7822e[c2] = true;
                }
                c2 = (char) (c2 + 1);
            } else {
                try {
                    break;
                } catch (Throwable unused) {
                }
            }
        }
        m16934a();
        f7823f = new byte[161];
        f7824g = new byte[161];
        f7825h = new boolean[161];
        f7826i = new boolean[161];
        f7827j = new char[93];
        byte[] bArr = f7823f;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        byte[] bArr2 = f7824g;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i = 14; i <= 31; i++) {
            f7823f[i] = 4;
            f7824g[i] = 4;
        }
        for (int i2 = Constants.ERR_WATERMARKR_INFO; i2 < 160; i2++) {
            f7823f[i2] = 4;
            f7824g[i2] = 4;
        }
        for (int i3 = 0; i3 < 161; i3++) {
            f7825h[i3] = f7823f[i3] != 0;
            f7826i[i3] = f7824g[i3] != 0;
        }
        char[] cArr = f7827j;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = '\"';
        cArr[39] = '\'';
        cArr[47] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_UNIX;
        cArr[92] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
        f7828k = new char[]{'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
        f7829l = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        f7830m = new char[]{'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
        f7831n = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        f7832o = new int[]{9, 99, GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER, 9999, 99999, 999999, 9999999, 99999999, 999999999, Filter.MAX};
        f7833p = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f7834q = new int[256];
        Arrays.fill(f7834q, -1);
        int length = f7833p.length;
        for (int i4 = 0; i4 < length; i4++) {
            f7834q[f7833p[i4]] = i4;
        }
        f7834q[61] = 0;
    }

    /* renamed from: a */
    public static String m16927a(String str) {
        String str2;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        return str2 == null ? f7818a.getProperty(str) : str2;
    }

    /* renamed from: a */
    public static void m16934a() {
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: com.a.a.f.d.1
            /* renamed from: a */
            public InputStream run() {
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                if (contextClassLoader != null) {
                    return contextClassLoader.getResourceAsStream("fastjson.properties");
                }
                return ClassLoader.getSystemResourceAsStream("fastjson.properties");
            }
        });
        if (inputStream != null) {
            try {
                f7818a.load(inputStream);
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m16928a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m16929a(long j, int i, char[] cArr) {
        char c;
        if (j < 0) {
            c = '-';
            j = -j;
        } else {
            c = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            int i3 = i - 1;
            cArr[i3] = f7831n[i2];
            i = i3 - 1;
            cArr[i] = f7830m[i2];
            j = j2;
        }
        int i4 = (int) j;
        while (i4 >= 65536) {
            int i5 = i4 / 100;
            int i6 = i4 - (((i5 << 6) + (i5 << 5)) + (i5 << 2));
            int i7 = i - 1;
            cArr[i7] = f7831n[i6];
            i = i7 - 1;
            cArr[i] = f7830m[i6];
            i4 = i5;
        }
        while (true) {
            int i8 = (52429 * i4) >>> 19;
            i--;
            cArr[i] = f7829l[i4 - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            }
            i4 = i8;
        }
        if (c != 0) {
            cArr[i - 1] = c;
        }
    }

    /* renamed from: a */
    public static void m16931a(int i, int i2, char[] cArr) {
        char c;
        if (i < 0) {
            c = '-';
            i = -i;
        } else {
            c = 0;
        }
        while (i >= 65536) {
            int i3 = i / 100;
            int i4 = i - (((i3 << 6) + (i3 << 5)) + (i3 << 2));
            int i5 = i2 - 1;
            cArr[i5] = f7831n[i4];
            i2 = i5 - 1;
            cArr[i2] = f7830m[i4];
            i = i3;
        }
        while (true) {
            int i6 = (52429 * i) >>> 19;
            i2--;
            cArr[i2] = f7829l[i - ((i6 << 3) + (i6 << 1))];
            if (i6 == 0) {
                break;
            }
            i = i6;
        }
        if (c != 0) {
            cArr[i2 - 1] = c;
        }
    }

    /* renamed from: a */
    public static int m16932a(int i) {
        int i2 = 0;
        while (i > f7832o[i2]) {
            i2++;
        }
        return i2 + 1;
    }

    /* renamed from: a */
    public static boolean m16933a(char c) {
        boolean[] zArr = f7821d;
        return c < zArr.length && zArr[c];
    }

    /* renamed from: b */
    public static boolean m16924b(char c) {
        boolean[] zArr = f7822e;
        return c < zArr.length && zArr[c];
    }

    /* renamed from: a */
    public static byte[] m16925a(char[] cArr, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && f7834q[cArr[i]] < 0) {
            i++;
        }
        while (i5 > 0 && f7834q[cArr[i5]] < 0) {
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
            int[] iArr = f7834q;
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
                i4 |= f7834q[cArr[i10]] << (18 - (i22 * 6));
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

    /* renamed from: a */
    public static byte[] m16926a(String str, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 == 0) {
            return new byte[0];
        }
        int i5 = (i + i2) - 1;
        while (i < i5 && f7834q[str.charAt(i)] < 0) {
            i++;
        }
        while (i5 > 0 && f7834q[str.charAt(i5)] < 0) {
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
            int i17 = (f7834q[str.charAt(i10)] << 18) | (f7834q[str.charAt(i13)] << 12) | (f7834q[str.charAt(i14)] << 6) | f7834q[str.charAt(i15)];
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
                i4 |= f7834q[str.charAt(i10)] << (18 - (i20 * 6));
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

    /* renamed from: b */
    public static byte[] m16923b(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        if (length == 0) {
            return new byte[0];
        }
        int i3 = length - 1;
        int i4 = 0;
        while (i4 < i3 && f7834q[str.charAt(i4) & 255] < 0) {
            i4++;
        }
        while (i3 > 0 && f7834q[str.charAt(i3) & 255] < 0) {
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
            int i16 = (f7834q[str.charAt(i9)] << 18) | (f7834q[str.charAt(i12)] << 12) | (f7834q[str.charAt(i13)] << 6) | f7834q[str.charAt(i14)];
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
                i2 |= f7834q[str.charAt(i9)] << (18 - (i19 * 6));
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
