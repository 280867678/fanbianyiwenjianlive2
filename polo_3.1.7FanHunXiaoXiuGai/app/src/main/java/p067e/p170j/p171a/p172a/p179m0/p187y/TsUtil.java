package p067e.p170j.p171a.p172a.p179m0.p187y;

import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.f0 */
/* loaded from: classes.dex */
public final class TsUtil {
    /* renamed from: a */
    public static int m7931a(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    /* renamed from: a */
    public static long m7933a(ParsableByteArray vVar, int i, int i2) {
        vVar.m6115e(i);
        if (vVar.m6129a() < 5) {
            return -9223372036854775807L;
        }
        int i3 = vVar.m6110i();
        if ((8388608 & i3) != 0 || ((2096896 & i3) >> 8) != i2) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((i3 & 32) != 0) && vVar.m6098u() >= 7 && vVar.m6129a() >= 7) {
            if ((vVar.m6098u() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                vVar.m6123a(bArr, 0, bArr.length);
                return m7932a(bArr);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public static long m7932a(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
