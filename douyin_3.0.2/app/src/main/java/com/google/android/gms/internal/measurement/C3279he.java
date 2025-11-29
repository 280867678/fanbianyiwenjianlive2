package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.he */
/* loaded from: classes.dex */
final class C3279he {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m17576d(byte b) {
        return b >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static boolean m17575e(byte b) {
        return b < -32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static boolean m17574f(byte b) {
        return b < -16;
    }

    /* renamed from: g */
    private static boolean m17573g(byte b) {
        return b > -65;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17578b(byte b, char[] cArr, int i) {
        cArr[i] = (char) b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17579b(byte b, byte b2, char[] cArr, int i) throws zzfo {
        if (b < -62 || m17573g(b2)) {
            throw zzfo.m16599h();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17580b(byte b, byte b2, byte b3, char[] cArr, int i) throws zzfo {
        if (m17573g(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || m17573g(b3)))) {
            throw zzfo.m16599h();
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m17581b(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws zzfo {
        if (m17573g(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || m17573g(b3) || m17573g(b4)) {
            throw zzfo.m16599h();
        }
        int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
        cArr[i] = (char) ((i2 >>> 10) + 55232);
        cArr[i + 1] = (char) ((i2 & 1023) + 56320);
    }
}
