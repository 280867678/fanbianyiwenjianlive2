package p460i;

import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6537cb;
import p421f.p435x.p437c.C7261l;
import p460i.p461d0.C7581b;

/* renamed from: i.c */
/* loaded from: classes2.dex */
public final class C7571c {
    /* renamed from: a */
    public static final boolean m685a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        C7261l.m1863e(bArr, C6475am.f26180av);
        C7261l.m1863e(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m684b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    /* renamed from: c */
    public static final int m683c(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* renamed from: d */
    public static final short m682d(short s) {
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    /* renamed from: e */
    public static final String m681e(byte b) {
        return new String(new char[]{C7581b.m646f()[(b >> 4) & 15], C7581b.m646f()[b & C6537cb.f26430m]});
    }

    /* renamed from: f */
    public static final String m680f(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {C7581b.m646f()[(i >> 28) & 15], C7581b.m646f()[(i >> 24) & 15], C7581b.m646f()[(i >> 20) & 15], C7581b.m646f()[(i >> 16) & 15], C7581b.m646f()[(i >> 12) & 15], C7581b.m646f()[(i >> 8) & 15], C7581b.m646f()[(i >> 4) & 15], C7581b.m646f()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return new String(cArr, i2, 8 - i2);
    }
}
