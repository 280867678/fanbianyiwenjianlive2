package com.google.android.exoplayer2.util;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.jx */
/* loaded from: classes5.dex */
public class C1550jx extends C1514ix {
    public static final int OooO00o(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    public static final long OooO0O0(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static final int OooO0OO(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    public static final long OooO0Oo(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static final C1410fx OooO0o(int i, int i2) {
        return C1410fx.OooO0oO.OooO00o(i, i2, -1);
    }

    public static final int OooO0o0(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final int OooO0oO(C1479hx hxVar, AbstractC1302cx cxVar) {
        C1907tw.OooO0o0(hxVar, "$this$random");
        C1907tw.OooO0o0(cxVar, "random");
        try {
            return C1338dx.OooO0Oo(cxVar, hxVar);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final C1479hx OooO0oo(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return C1479hx.OooO.OooO00o();
        }
        return new C1479hx(i, i2 - 1);
    }
}
