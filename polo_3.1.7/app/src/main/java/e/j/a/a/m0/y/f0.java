package e.j.a.a.m0.y;

import e.j.a.a.w0.v;

/* compiled from: TsUtil.java */
/* loaded from: classes.dex */
public final class f0 {
    public static int a(byte[] bArr, int i2, int i3) {
        while (i2 < i3 && bArr[i2] != 71) {
            i2++;
        }
        return i2;
    }

    public static long a(v vVar, int i2, int i3) {
        vVar.e(i2);
        if (vVar.a() < 5) {
            return -9223372036854775807L;
        }
        int i4 = vVar.i();
        if ((8388608 & i4) != 0 || ((2096896 & i4) >> 8) != i3) {
            return -9223372036854775807L;
        }
        boolean z = true;
        if (((i4 & 32) != 0) && vVar.u() >= 7 && vVar.a() >= 7) {
            if ((vVar.u() & 16) != 16) {
                z = false;
            }
            if (z) {
                byte[] bArr = new byte[6];
                vVar.a(bArr, 0, bArr.length);
                return a(bArr);
            }
        }
        return -9223372036854775807L;
    }

    public static long a(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
