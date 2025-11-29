package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.n0.j0 */
/* loaded from: classes.dex */
public final class C2011j0 {
    /* renamed from: a */
    public static int m19063a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static long m19062b(C2437b0 c2437b0, int i, int i2) {
        c2437b0.m17609P(i);
        if (c2437b0.m17607a() < 5) {
            return -9223372036854775807L;
        }
        int m17594n = c2437b0.m17594n();
        if ((8388608 & m17594n) != 0 || ((2096896 & m17594n) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((m17594n & 32) != 0) && c2437b0.m17621D() >= 7 && c2437b0.m17607a() >= 7) {
            if ((c2437b0.m17621D() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                c2437b0.m17598j(bArr, 0, 6);
                return m19061c(bArr);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: c */
    private static long m19061c(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
