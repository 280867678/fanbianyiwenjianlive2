package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.dx */
/* loaded from: classes5.dex */
public final class C1338dx {
    public static final String OooO00o(Object obj, Object obj2) {
        C1907tw.OooO0o0(obj, "from");
        C1907tw.OooO0o0(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void OooO0O0(int i, int i2) {
        if (!(i2 > i)) {
            throw new IllegalArgumentException(OooO00o(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final int OooO0OO(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final int OooO0Oo(AbstractC1302cx cxVar, C1479hx hxVar) {
        C1907tw.OooO0o0(cxVar, "$this$nextInt");
        C1907tw.OooO0o0(hxVar, "range");
        if (!hxVar.isEmpty()) {
            return hxVar.OooO0O0() < Integer.MAX_VALUE ? cxVar.OooO0Oo(hxVar.OooO00o(), hxVar.OooO0O0() + 1) : hxVar.OooO00o() > Integer.MIN_VALUE ? cxVar.OooO0Oo(hxVar.OooO00o() - 1, hxVar.OooO0O0()) + 1 : cxVar.OooO0OO();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + hxVar);
    }

    public static final int OooO0o0(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }
}
