package com.google.android.exoplayer2.util;

import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class h40 {
    public static final long OooO00o;
    public static final int OooO0O0;
    public static final int OooO0OO;
    public static final long OooO0Oo;
    public static i40 OooO0o0 = c40.OooO00o;

    static {
        long OooO0o02;
        int OooO0Oo2;
        int OooO0Oo3;
        long OooO0o03;
        OooO0o02 = p30.OooO0o0("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        OooO00o = OooO0o02;
        p30.OooO0Oo("kotlinx.coroutines.scheduler.blocking.parallelism", 16, 0, 0, 12, null);
        OooO0Oo2 = p30.OooO0Oo("kotlinx.coroutines.scheduler.core.pool.size", C1550jx.OooO00o(n30.OooO00o(), 2), 1, 0, 8, null);
        OooO0O0 = OooO0Oo2;
        OooO0Oo3 = p30.OooO0Oo("kotlinx.coroutines.scheduler.max.pool.size", C1550jx.OooO0o0(n30.OooO00o() * 128, OooO0O0, 2097150), 0, 2097150, 4, null);
        OooO0OO = OooO0Oo3;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OooO0o03 = p30.OooO0o0("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        OooO0Oo = timeUnit.toNanos(OooO0o03);
    }
}
