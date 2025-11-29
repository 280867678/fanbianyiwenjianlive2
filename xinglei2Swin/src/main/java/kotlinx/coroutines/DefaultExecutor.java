package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\r\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u001aH\u0016J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eXT¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108TX\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "_thread$annotations", "debugStatus", "isShutdownRequested", "", "()Z", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
    private static final int ACTIVE = 1;
    private static final long DEFAULT_KEEP_ALIVE = 1000;
    private static final int FRESH = 0;
    public static final DefaultExecutor INSTANCE;
    private static final long KEEP_ALIVE_NANOS;
    private static final int SHUTDOWN_ACK = 3;
    private static final int SHUTDOWN_REQ = 2;
    @NotNull
    public static final String THREAD_NAME = "kotlinx.coroutines.DefaultExecutor";
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    private static /* synthetic */ void _thread$annotations() {
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new kotlinx.coroutines.DefaultExecutor;
        r0.<init>();
        INSTANCE = r0;
        r1 = 0;
        r2 = 1;
        r3 = 0;
        kotlinx.coroutines.EventLoop.incrementUseCount$default(r0, r1, r2, r3);
        r0 = java.util.concurrent.TimeUnit.MILLISECONDS;
        r1 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r3 = "kotlinx.coroutines.DefaultExecutor.keepAlive";	 Catch:{ SecurityException -> 0x0018 }
        r1 = java.lang.Long.getLong(r3, r1);	 Catch:{ SecurityException -> 0x0018 }
        goto L_0x001c;
    L_0x0018:
        r1 = java.lang.Long.valueOf(r1);
    L_0x001c:
        r1 = r1.longValue();
        r0 = r0.toNanos(r1);
        KEEP_ALIVE_NANOS = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DefaultExecutor.<clinit>():void");
    }

    private DefaultExecutor() {
    }

    @NotNull
    protected Thread getThread() {
        Thread thread = _thread;
        return thread != null ? thread : createThreadSync();
    }

    private final boolean isShutdownRequested() {
        int i = debugStatus;
        if (i != 2) {
            if (i != 3) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public DisposableHandle invokeOnTimeout(long j, @NotNull Runnable runnable) {
        return scheduleInvokeOnTimeout(j, runnable);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
        r12 = this;
        r0 = kotlinx.coroutines.ThreadLocalEventLoop.INSTANCE;
        r0.setEventLoop$kotlinx_coroutines_core(r12);
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x000e;
    L_0x000b:
        r0.registerTimeLoopThread();
    L_0x000e:
        r0 = 0;
        r1 = r12.notifyStartup();	 Catch:{ all -> 0x00b3 }
        if (r1 != 0) goto L_0x002d;
    L_0x0015:
        _thread = r0;
        r12.acknowledgeShutdownIfNeeded();
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x0023;
    L_0x0020:
        r0.unregisterTimeLoopThread();
    L_0x0023:
        r0 = r12.isEmpty();
        if (r0 != 0) goto L_0x002c;
    L_0x0029:
        r12.getThread();
    L_0x002c:
        return;
    L_0x002d:
        r1 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;
        r3 = r1;
    L_0x0033:
        java.lang.Thread.interrupted();	 Catch:{ all -> 0x00b3 }
        r5 = r12.processNextEvent();	 Catch:{ all -> 0x00b3 }
        r7 = 0;
        r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1));
        if (r9 != 0) goto L_0x0083;
    L_0x0040:
        r9 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));
        if (r9 != 0) goto L_0x007d;
    L_0x0044:
        r9 = kotlinx.coroutines.TimeSourceKt.getTimeSource();	 Catch:{ all -> 0x00b3 }
        if (r9 == 0) goto L_0x004f;
    L_0x004a:
        r9 = r9.nanoTime();	 Catch:{ all -> 0x00b3 }
        goto L_0x0053;
    L_0x004f:
        r9 = java.lang.System.nanoTime();	 Catch:{ all -> 0x00b3 }
    L_0x0053:
        r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1));
        if (r11 != 0) goto L_0x005a;
    L_0x0057:
        r3 = KEEP_ALIVE_NANOS;	 Catch:{ all -> 0x00b3 }
        r3 = r3 + r9;
    L_0x005a:
        r9 = r3 - r9;
        r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1));
        if (r11 > 0) goto L_0x0078;
    L_0x0060:
        _thread = r0;
        r12.acknowledgeShutdownIfNeeded();
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x006e;
    L_0x006b:
        r0.unregisterTimeLoopThread();
    L_0x006e:
        r0 = r12.isEmpty();
        if (r0 != 0) goto L_0x0077;
    L_0x0074:
        r12.getThread();
    L_0x0077:
        return;
    L_0x0078:
        r5 = kotlin.ranges.RangesKt.coerceAtMost(r5, r9);	 Catch:{ all -> 0x00b3 }
        goto L_0x0083;
    L_0x007d:
        r9 = KEEP_ALIVE_NANOS;	 Catch:{ all -> 0x00b3 }
        r5 = kotlin.ranges.RangesKt.coerceAtMost(r5, r9);	 Catch:{ all -> 0x00b3 }
    L_0x0083:
        r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
        if (r9 <= 0) goto L_0x0033;
    L_0x0087:
        r7 = r12.isShutdownRequested();	 Catch:{ all -> 0x00b3 }
        if (r7 == 0) goto L_0x00a5;
    L_0x008d:
        _thread = r0;
        r12.acknowledgeShutdownIfNeeded();
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x009b;
    L_0x0098:
        r0.unregisterTimeLoopThread();
    L_0x009b:
        r0 = r12.isEmpty();
        if (r0 != 0) goto L_0x00a4;
    L_0x00a1:
        r12.getThread();
    L_0x00a4:
        return;
    L_0x00a5:
        r7 = kotlinx.coroutines.TimeSourceKt.getTimeSource();	 Catch:{ all -> 0x00b3 }
        if (r7 == 0) goto L_0x00af;
    L_0x00ab:
        r7.parkNanos(r12, r5);	 Catch:{ all -> 0x00b3 }
        goto L_0x0033;
    L_0x00af:
        java.util.concurrent.locks.LockSupport.parkNanos(r12, r5);	 Catch:{ all -> 0x00b3 }
        goto L_0x0033;
    L_0x00b3:
        r1 = move-exception;
        _thread = r0;
        r12.acknowledgeShutdownIfNeeded();
        r0 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r0 == 0) goto L_0x00c2;
    L_0x00bf:
        r0.unregisterTimeLoopThread();
    L_0x00c2:
        r0 = r12.isEmpty();
        if (r0 != 0) goto L_0x00cb;
    L_0x00c8:
        r12.getThread();
    L_0x00cb:
        goto L_0x00cd;
    L_0x00cc:
        throw r1;
    L_0x00cd:
        goto L_0x00cc;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DefaultExecutor.run():void");
    }

    private final synchronized Thread createThreadSync() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, THREAD_NAME);
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        Object obj = 1;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((_thread == null ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (debugStatus != 0) {
                if (debugStatus != 3) {
                    obj = null;
                }
            }
            if (obj == null) {
                throw new AssertionError();
            }
        }
        debugStatus = 0;
        createThreadSync();
        while (debugStatus == 0) {
            wait();
        }
    }

    private final synchronized boolean notifyStartup() {
        if (isShutdownRequested()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    public final synchronized void shutdown(long j) {
        long currentTimeMillis = System.currentTimeMillis() + j;
        if (!isShutdownRequested()) {
            debugStatus = 2;
        }
        while (debugStatus != 3 && _thread != null) {
            Thread thread = _thread;
            if (thread != null) {
                TimeSource timeSource = TimeSourceKt.getTimeSource();
                if (timeSource != null) {
                    timeSource.unpark(thread);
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

    private final synchronized void acknowledgeShutdownIfNeeded() {
        if (isShutdownRequested()) {
            debugStatus = 3;
            resetAll();
            notifyAll();
        }
    }
}
