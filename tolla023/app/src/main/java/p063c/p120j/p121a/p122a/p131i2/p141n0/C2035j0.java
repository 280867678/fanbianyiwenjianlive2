package p063c.p120j.p121a.p122a.p131i2.p141n0;

import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.n0.j0 */
/* loaded from: classes.dex */
public final class C2035j0 {
    /* renamed from: a */
    public static int m20070a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static long m20069b(C2461b0 c2461b0, int i, int i2) {
        c2461b0.m18616P(i);
        if (c2461b0.m18614a() < 5) {
            return -9223372036854775807L;
        }
        int m18601n = c2461b0.m18601n();
        if ((8388608 & m18601n) != 0 || ((2096896 & m18601n) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((m18601n & 32) != 0) && c2461b0.m18628D() >= 7 && c2461b0.m18614a() >= 7) {
            if ((c2461b0.m18628D() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                c2461b0.m18605j(bArr, 0, 6);
                return m20068c(bArr);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: c */
    private static long m20068c(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
