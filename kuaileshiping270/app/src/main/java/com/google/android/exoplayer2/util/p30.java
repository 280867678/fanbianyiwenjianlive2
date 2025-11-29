package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final /* synthetic */ class p30 {
    public static final int OooO00o(String str, int i, int i2, int i3) {
        return (int) n30.OooO0OO(str, i, i2, i3);
    }

    public static final long OooO0O0(String str, long j, long j2, long j3) {
        String OooO0Oo = n30.OooO0Oo(str);
        if (OooO0Oo == null) {
            return j;
        }
        Long OooO0oo = C1730oy.OooO0oo(OooO0Oo);
        if (OooO0oo != null) {
            long longValue = OooO0oo.longValue();
            if (j2 <= longValue && j3 >= longValue) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + OooO0Oo + '\'').toString());
    }

    public static final boolean OooO0OO(String str, boolean z) {
        String OooO0Oo = n30.OooO0Oo(str);
        return OooO0Oo != null ? Boolean.parseBoolean(OooO0Oo) : z;
    }

    public static /* synthetic */ int OooO0Oo(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return n30.OooO0O0(str, i, i2, i3);
    }

    public static /* synthetic */ long OooO0o0(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return n30.OooO0OO(str, j, j4, j3);
    }
}
