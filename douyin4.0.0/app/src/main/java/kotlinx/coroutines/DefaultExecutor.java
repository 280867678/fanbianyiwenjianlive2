package kotlinx.coroutines;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultExecutor.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\r\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u001aH\u0016J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m3940d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "_thread$annotations", "debugStatus", "isShutdownRequested", "", "()Z", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.au  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
    private static volatile Thread _thread = null;
    @NotNull

    /* renamed from: a */
    public static final String f35429a = "kotlinx.coroutines.DefaultExecutor";

    /* renamed from: b */
    public static final DefaultExecutor f35430b;

    /* renamed from: c */
    private static final long f35431c = 1000;

    /* renamed from: d */
    private static final long f35432d;
    private static volatile int debugStatus = 0;

    /* renamed from: e */
    private static final int f35433e = 0;

    /* renamed from: f */
    private static final int f35434f = 1;

    /* renamed from: g */
    private static final int f35435g = 2;

    /* renamed from: h */
    private static final int f35436h = 3;

    /* renamed from: n */
    private static /* synthetic */ void m3826n() {
    }

    static {
        Long l;
        DefaultExecutor auVar = new DefaultExecutor();
        f35430b = auVar;
        EventLoop.m3742a(auVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        Intrinsics.checkExpressionValueIsNotNull(l, "try {\n            java.l…AULT_KEEP_ALIVE\n        }");
        f35432d = timeUnit.toNanos(l.longValue());
    }

    private DefaultExecutor() {
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    @NotNull
    /* renamed from: a */
    protected Thread mo2906a() {
        Thread thread = _thread;
        return thread != null ? thread : m3824p();
    }

    /* renamed from: o */
    private final boolean m3825o() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.Delay
    @NotNull
    /* renamed from: a */
    public DisposableHandle mo2266a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return m3726b(j, block);
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadLocalEventLoop.f35671a.m2944a(this);
        TimeSource a = C7156do.m2926a();
        if (a != null) {
            a.m2928e();
        }
        try {
            if (m3823q()) {
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long c = mo3724c();
                    if (c == Long.MAX_VALUE) {
                        int i = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
                        if (i == 0) {
                            TimeSource a2 = C7156do.m2926a();
                            long b = a2 != null ? a2.m2931b() : System.nanoTime();
                            if (i == 0) {
                                j = f35432d + b;
                            }
                            long j2 = j - b;
                            if (j2 <= 0) {
                                _thread = null;
                                m3822r();
                                TimeSource a3 = C7156do.m2926a();
                                if (a3 != null) {
                                    a3.m2927f();
                                }
                                if (!mo3722d()) {
                                    mo2906a();
                                    return;
                                }
                                return;
                            }
                            c = RangesKt.coerceAtMost(c, j2);
                        } else {
                            c = RangesKt.coerceAtMost(c, f35432d);
                        }
                    }
                    if (c > 0) {
                        if (m3825o()) {
                            _thread = null;
                            m3822r();
                            TimeSource a4 = C7156do.m2926a();
                            if (a4 != null) {
                                a4.m2927f();
                            }
                            if (!mo3722d()) {
                                mo2906a();
                                return;
                            }
                            return;
                        }
                        TimeSource a5 = C7156do.m2926a();
                        if (a5 != null) {
                            a5.m2934a(this, c);
                        } else {
                            LockSupport.parkNanos(this, c);
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            m3822r();
            TimeSource a6 = C7156do.m2926a();
            if (a6 != null) {
                a6.m2927f();
            }
            if (!mo3722d()) {
                mo2906a();
            }
        }
    }

    /* renamed from: p */
    private final synchronized Thread m3824p() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, f35429a);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* renamed from: b */
    public final synchronized void m3827b() {
        boolean z = true;
        if (C7025as.m3837a()) {
            if (!(_thread == null)) {
                throw new AssertionError();
            }
        }
        if (C7025as.m3837a()) {
            if (!(debugStatus == 0 || debugStatus == 3)) {
                z = false;
            }
            throw new AssertionError();
        }
        debugStatus = 0;
        m3824p();
        while (debugStatus == 0) {
            wait();
        }
    }

    /* renamed from: q */
    private final synchronized boolean m3823q() {
        if (m3825o()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    /* renamed from: a */
    public final synchronized void m3828a(long j) {
        long currentTimeMillis = System.currentTimeMillis() + j;
        if (!m3825o()) {
            debugStatus = 2;
        }
        while (debugStatus != 3 && _thread != null) {
            Thread thread = _thread;
            if (thread != null) {
                TimeSource a = C7156do.m2926a();
                if (a != null) {
                    a.m2932a(thread);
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

    /* renamed from: r */
    private final synchronized void m3822r() {
        if (m3825o()) {
            debugStatus = 3;
            m3719l();
            notifyAll();
        }
    }
}
