package p063c.p118i.p119a.p120a.p129i2.p139n0;

import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.n0.j0 */
/* loaded from: classes.dex */
public final class C1993j0 {
    /* renamed from: a */
    public static int m9608a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: b */
    public static long m9609b(C2419b0 c2419b0, int i, int i2) {
        c2419b0.mo8865P(i);
        if (c2419b0.mo8867a() < 5) {
            return -9223372036854775807L;
        }
        int mo8880n = c2419b0.mo8880n();
        if ((8388608 & mo8880n) != 0 || ((2096896 & mo8880n) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((mo8880n & 32) != 0) && c2419b0.mo8853D() >= 7 && c2419b0.mo8867a() >= 7) {
            if ((c2419b0.mo8853D() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                c2419b0.mo8876j(bArr, 0, 6);
                return m9610c(bArr);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: c */
    private static long m9610c(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
