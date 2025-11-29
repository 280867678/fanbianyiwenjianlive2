package p462i;

import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6510cb;
import p423f.p437x.p439c.C7234l;
import p462i.p463d0.C7554b;

/* renamed from: i.c */
/* loaded from: classes2.dex */
public final class C7544c {
    /* renamed from: a */
    public static final boolean m31995a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        C7234l.m30617e(bArr, C6448am.f24019av);
        C7234l.m30617e(bArr2, "b");
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m31996b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    /* renamed from: c */
    public static final int m31997c(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    /* renamed from: d */
    public static final short m31998d(short s) {
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    /* renamed from: e */
    public static final String m31999e(byte b) {
        return new String(new char[]{C7554b.m32048f()[(b >> 4) & 15], C7554b.m32048f()[b & C6510cb.f24269m]});
    }

    /* renamed from: f */
    public static final String m32000f(int i) {
        if (i == 0) {
            return "0";
        }
        int i2 = 0;
        char[] cArr = {C7554b.m32048f()[(i >> 28) & 15], C7554b.m32048f()[(i >> 24) & 15], C7554b.m32048f()[(i >> 20) & 15], C7554b.m32048f()[(i >> 16) & 15], C7554b.m32048f()[(i >> 12) & 15], C7554b.m32048f()[(i >> 8) & 15], C7554b.m32048f()[(i >> 4) & 15], C7554b.m32048f()[i & 15]};
        while (i2 < 8 && cArr[i2] == '0') {
            i2++;
        }
        return new String(cArr, i2, 8 - i2);
    }
}
