package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.lh */
/* loaded from: classes6.dex */
public final class C1606lh {
    public static t80 OooO00o;
    public static AbstractC1821rh OooO0O0;
    public static List<AbstractC1786qh> OooO0OO;

    public static short OooO00o(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & C1750ph.OooO00o[i2]) != 0 ? (short) (s | 256) : s;
    }

    public static int OooO0O0(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return OooO00o(C1641mh.OooO00o, C1641mh.OooO0O0, i);
        }
        if (7000 > i || i >= 14000) {
            return OooO00o(C1714oh.OooO00o, C1714oh.OooO0O0, i - 14000);
        }
        return OooO00o(C1677nh.OooO00o, C1677nh.OooO0O0, i - 7000);
    }

    public static boolean OooO0OO(char c) {
        return (19968 <= c && c <= 40869 && OooO0O0(c) > 0) || 12295 == c;
    }

    public static String OooO0Oo(char c) {
        if (OooO0OO(c)) {
            return c == 12295 ? "LING" : C1750ph.OooO0O0[OooO0O0(c)];
        }
        return String.valueOf(c);
    }

    public static String OooO0o0(String str, String str2) {
        return C1571kh.OooO0O0(str, OooO00o, OooO0OO, str2, OooO0O0);
    }
}
