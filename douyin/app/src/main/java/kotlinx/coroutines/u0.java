package kotlinx.coroutines;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultExecutor.kt */
/* loaded from: classes2.dex */
public final class u0 extends n1 implements Runnable {
    public static final u0 A0;
    private static volatile Thread _thread = null;
    private static volatile int debugStatus = 0;
    @NotNull
    public static final String t0 = "kotlinx.coroutines.DefaultExecutor";
    private static final long u0 = 1000;
    private static final long v0;
    private static final int w0 = 0;
    private static final int x0 = 1;
    private static final int y0 = 2;
    private static final int z0 = 3;

    static {
        Long l;
        u0 u0Var = new u0();
        A0 = u0Var;
        m1.b(u0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        Intrinsics.checkExpressionValueIsNotNull(l, "try {\n            java.l…AULT_KEEP_ALIVE\n        }");
        v0 = timeUnit.toNanos(l.longValue());
    }

    private u0() {
    }

    private static /* synthetic */ void m0() {
    }

    private final synchronized void n0() {
        if (p0()) {
            debugStatus = 3;
            k0();
            notifyAll();
        }
    }

    private final synchronized Thread o0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, t0);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean p0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean q0() {
        if (p0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    @Override // kotlinx.coroutines.n1, kotlinx.coroutines.y0
    @NotNull
    public i1 a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return b(j, block);
    }

    @Override // kotlinx.coroutines.o1
    @NotNull
    protected Thread i0() {
        Thread thread = _thread;
        return thread != null ? thread : o0();
    }

    public final synchronized void l0() {
        boolean z = true;
        if (s0.a()) {
            if (!(_thread == null)) {
                throw new AssertionError();
            }
        }
        if (s0.a()) {
            if (!(debugStatus == 0 || debugStatus == 3)) {
                z = false;
            }
            throw new AssertionError();
        }
        debugStatus = 0;
        o0();
        while (debugStatus == 0) {
            wait();
        }
    }

    public final synchronized void m(long j) {
        long currentTimeMillis = System.currentTimeMillis() + j;
        if (!p0()) {
            debugStatus = 2;
        }
        while (debugStatus != 3 && _thread != null) {
            Thread thread = _thread;
            if (thread != null) {
                n3 b2 = o3.b();
                if (b2 != null) {
                    b2.a(thread);
                } else {
                    LockSupport.unpark(thread);
                }
            }
            if (currentTimeMillis - System.currentTimeMillis() <= 0) {
                break;
            }
            wait(j);
        }
        debugStatus = 0;
    }

    @Override // java.lang.Runnable
    public void run() {
        k3.f10217b.a(this);
        n3 b2 = o3.b();
        if (b2 != null) {
            b2.a();
        }
        try {
            if (q0()) {
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long f0 = f0();
                    if (f0 == Long.MAX_VALUE) {
                        int i = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
                        if (i == 0) {
                            n3 b3 = o3.b();
                            long c2 = b3 != null ? b3.c() : System.nanoTime();
                            if (i == 0) {
                                j = v0 + c2;
                            }
                            long j2 = j - c2;
                            if (j2 <= 0) {
                                _thread = null;
                                n0();
                                n3 b4 = o3.b();
                                if (b4 != null) {
                                    b4.e();
                                }
                                if (!c0()) {
                                    i0();
                                    return;
                                }
                                return;
                            }
                            f0 = RangesKt___RangesKt.coerceAtMost(f0, j2);
                        } else {
                            f0 = RangesKt___RangesKt.coerceAtMost(f0, v0);
                        }
                    }
                    if (f0 > 0) {
                        if (p0()) {
                            _thread = null;
                            n0();
                            n3 b5 = o3.b();
                            if (b5 != null) {
                                b5.e();
                            }
                            if (!c0()) {
                                i0();
                                return;
                            }
                            return;
                        }
                        n3 b6 = o3.b();
                        if (b6 != null) {
                            b6.a(this, f0);
                        } else {
                            LockSupport.parkNanos(this, f0);
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            n0();
            n3 b7 = o3.b();
            if (b7 != null) {
                b7.e();
            }
            if (!c0()) {
                i0();
            }
        }
    }
}
