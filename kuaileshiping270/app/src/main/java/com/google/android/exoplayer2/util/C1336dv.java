package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.dv */
/* loaded from: classes5.dex */
public final class C1336dv {
    public static final int OooO00o(int i, int i2, int i3) {
        return OooO0OO(OooO0OO(i, i3) - OooO0OO(i2, i3), i3);
    }

    public static final int OooO0O0(int i, int i2, int i3) {
        if (i3 > 0) {
            return i >= i2 ? i2 : i2 - OooO00o(i2, i, i3);
        }
        if (i3 < 0) {
            return i <= i2 ? i2 : i2 + OooO00o(i, i2, -i3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final int OooO0OO(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }
}
