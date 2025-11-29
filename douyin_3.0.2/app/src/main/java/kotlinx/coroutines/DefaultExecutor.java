package kotlinx.coroutines;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultExecutor.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\r\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u001aH\u0016J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, m3936d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "_thread$annotations", "debugStatus", "isShutdownRequested", "", "()Z", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.au  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
    private static volatile Thread _thread = null;
    @NotNull

    /* renamed from: a */
    public static final String f31911a = "kotlinx.coroutines.DefaultExecutor";

    /* renamed from: b */
    public static final DefaultExecutor f31912b;

    /* renamed from: c */
    private static final long f31913c = 1000;

    /* renamed from: d */
    private static final long f31914d;
    private static volatile int debugStatus = 0;

    /* renamed from: e */
    private static final int f31915e = 0;

    /* renamed from: f */
    private static final int f31916f = 1;

    /* renamed from: g */
    private static final int f31917g = 2;

    /* renamed from: h */
    private static final int f31918h = 3;

    /* renamed from: n */
    private static /* synthetic */ void m3828n() {
    }

    static {
        Long l;
        DefaultExecutor auVar = new DefaultExecutor();
        f31912b = auVar;
        EventLoop.m3744a(auVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        Intrinsics.checkExpressionValueIsNotNull(l, "try {\n            java.l…AULT_KEEP_ALIVE\n        }");
        f31914d = timeUnit.toNanos(l.longValue());
    }

    private DefaultExecutor() {
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    @NotNull
    /* renamed from: a */
    protected Thread mo2907a() {
        Thread thread = _thread;
        return thread != null ? thread : m3826p();
    }

    /* renamed from: o */
    private final boolean m3827o() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.Delay
    @NotNull
    /* renamed from: a */
    public DisposableHandle mo2267a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return m3728b(j, block);
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadLocalEventLoop.f32153a.m2945a(this);
        TimeSource a = C6088do.m2927a();
        if (a != null) {
            a.m2929e();
        }
        try {
            if (m3825q()) {
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long c = mo3726c();
                    if (c == Long.MAX_VALUE) {
                        int i = (j > Long.MAX_VALUE ? 1 : (j == Long.MAX_VALUE ? 0 : -1));
                        if (i == 0) {
                            TimeSource a2 = C6088do.m2927a();
                            long b = a2 != null ? a2.m2932b() : System.nanoTime();
                            if (i == 0) {
                                j = f31914d + b;
                            }
                            long j2 = j - b;
                            if (j2 <= 0) {
                                _thread = null;
                                m3824r();
                                TimeSource a3 = C6088do.m2927a();
                                if (a3 != null) {
                                    a3.m2928f();
                                }
                                if (!mo3724d()) {
                                    mo2907a();
                                    return;
                                }
                                return;
                            }
                            c = RangesKt.coerceAtMost(c, j2);
                        } else {
                            c = RangesKt.coerceAtMost(c, f31914d);
                        }
                    }
                    if (c > 0) {
                        if (m3827o()) {
                            _thread = null;
                            m3824r();
                            TimeSource a4 = C6088do.m2927a();
                            if (a4 != null) {
                                a4.m2928f();
                            }
                            if (!mo3724d()) {
                                mo2907a();
                                return;
                            }
                            return;
                        }
                        TimeSource a5 = C6088do.m2927a();
                        if (a5 != null) {
                            a5.m2935a(this, c);
                        } else {
                            LockSupport.parkNanos(this, c);
                        }
                    }
                }
            }
        } finally {
            _thread = null;
            m3824r();
            TimeSource a6 = C6088do.m2927a();
            if (a6 != null) {
                a6.m2928f();
            }
            if (!mo3724d()) {
                mo2907a();
            }
        }
    }

    /* renamed from: p */
    private final synchronized Thread m3826p() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, f31911a);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* renamed from: b */
    public final synchronized void m3829b() {
        boolean z = true;
        if (Debug.m3839a()) {
            if (!(_thread == null)) {
                throw new AssertionError();
            }
        }
        if (Debug.m3839a()) {
            if (!(debugStatus == 0 || debugStatus == 3)) {
                z = false;
            }
            throw new AssertionError();
        }
        debugStatus = 0;
        m3826p();
        while (debugStatus == 0) {
            wait();
        }
    }

    /* renamed from: q */
    private final synchronized boolean m3825q() {
        if (m3827o()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    /* renamed from: a */
    public final synchronized void m3830a(long j) {
        long currentTimeMillis = System.currentTimeMillis() + j;
        if (!m3827o()) {
            debugStatus = 2;
        }
        while (debugStatus != 3 && _thread != null) {
            Thread thread = _thread;
            if (thread != null) {
                TimeSource a = C6088do.m2927a();
                if (a != null) {
                    a.m2933a(thread);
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
    private final synchronized void m3824r() {
        if (m3827o()) {
            debugStatus = 3;
            m3721l();
            notifyAll();
        }
    }
}
