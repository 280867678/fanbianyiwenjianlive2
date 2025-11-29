package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzky {
    /* renamed from: b */
    public static void m23149b(byte b, char[] cArr, int i) {
        cArr[i] = (char) b;
    }

    /* renamed from: d */
    public static boolean m23147d(byte b) {
        return b >= 0;
    }

    /* renamed from: e */
    public static boolean m23146e(byte b) {
        return b < -32;
    }

    /* renamed from: f */
    public static boolean m23145f(byte b) {
        return b < -16;
    }

    /* renamed from: g */
    public static boolean m23144g(byte b) {
        return b > -65;
    }

    /* renamed from: b */
    public static void m23150b(byte b, byte b2, char[] cArr, int i) throws zzig {
        if (b < -62 || m23144g(b2)) {
            throw zzig.m23518i();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    /* renamed from: b */
    public static void m23151b(byte b, byte b2, byte b3, char[] cArr, int i) throws zzig {
        if (m23144g(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m23144g(b3)))) {
            throw zzig.m23518i();
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    /* renamed from: b */
    public static void m23152b(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws zzig {
        if (m23144g(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m23144g(b3) || m23144g(b4)) {
            throw zzig.m23518i();
        }
        int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
        cArr[i] = (char) ((i2 >>> 10) + 55232);
        cArr[i + 1] = (char) ((i2 & 1023) + 56320);
    }
}
