package com;

import java.nio.charset.Charset;

/* compiled from: ۖۢۖۖۢۢۢۢۖۢۖۖۖۖۖۢۢۢۖۢۖۢۖۖۖۖۢۢۢۢ */
/* renamed from: com.nA */
/* loaded from: classes6.dex */
public final class C8514nA {

    /* renamed from: a */
    public static final Charset f27496a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static int m42204a(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* renamed from: a */
    public static short m42201a(short s) {
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    /* renamed from: a */
    public static void m42203a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    /* renamed from: a */
    public static void m42202a(Throwable th) {
        throw th;
    }

    /* renamed from: a */
    public static boolean m42200a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
