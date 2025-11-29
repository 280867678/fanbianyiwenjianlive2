package com.google.android.exoplayer2.util;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes5.dex */
public final class e00 extends r00 implements Runnable {
    public static final long OooO;
    public static final e00 OooOO0;
    public static volatile Thread _thread;
    public static volatile int debugStatus;

    static {
        Long l;
        e00 e00Var = new e00();
        OooOO0 = e00Var;
        q00.OooOo0(e00Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        OooO = timeUnit.toNanos(l.longValue());
    }

    @Override // com.google.android.exoplayer2.util.s00
    public Thread OooOoO0() {
        Thread thread = _thread;
        return thread != null ? thread : OoooO00();
    }

    public final synchronized void Oooo() {
        if (OoooO0()) {
            debugStatus = 3;
            Oooo0OO();
            notifyAll();
        }
    }

    public final boolean OoooO0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    public final synchronized Thread OoooO00() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final synchronized boolean OoooO0O() {
        if (OoooO0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        v10.OooO0O0.OooO0OO(this);
        w10 OooO00o = x10.OooO00o();
        if (OooO00o != null) {
            OooO00o.OooO0O0();
        }
        try {
            if (OoooO0O()) {
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long Oooo0 = Oooo0();
                    if (Oooo0 == Long.MAX_VALUE) {
                        w10 OooO00o2 = x10.OooO00o();
                        long nanoTime = OooO00o2 != null ? OooO00o2.nanoTime() : System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = OooO + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            Oooo();
                            w10 OooO00o3 = x10.OooO00o();
                            if (OooO00o3 != null) {
                                OooO00o3.OooO0o();
                            }
                            if (!Oooo00o()) {
                                OooOoO0();
                                return;
                            }
                            return;
                        }
                        Oooo0 = C1550jx.OooO0Oo(Oooo0, j2);
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (Oooo0 > 0) {
                        if (OoooO0()) {
                            _thread = null;
                            Oooo();
                            w10 OooO00o4 = x10.OooO00o();
                            if (OooO00o4 != null) {
                                OooO00o4.OooO0o();
                            }
                            if (!Oooo00o()) {
                                OooOoO0();
                                return;
                            }
                            return;
                        }
                        w10 OooO00o5 = x10.OooO00o();
                        if (OooO00o5 != null) {
                            OooO00o5.OooO0o0(this, Oooo0);
                        } else {
                            LockSupport.parkNanos(this, Oooo0);
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            Oooo();
            w10 OooO00o6 = x10.OooO00o();
            if (OooO00o6 != null) {
                OooO00o6.OooO0o();
            }
            if (!Oooo00o()) {
                OooOoO0();
            }
        }
    }
}
