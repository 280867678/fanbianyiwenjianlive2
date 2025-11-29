package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class u00 {
    public static final m30 OooO00o = new m30("REMOVED_TASK");
    public static final m30 OooO0O0 = new m30("CLOSED_EMPTY");

    public static final long OooO0OO(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }
}
