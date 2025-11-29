package kotlinx.coroutines.scheduling;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
final class e extends s1 implements i, Executor {
    private static final AtomicIntegerFieldUpdater s0 = AtomicIntegerFieldUpdater.newUpdater(e.class, "inFlightTasks");
    @NotNull
    private final c p0;
    private final int q0;
    @NotNull
    private final TaskMode r0;
    private final ConcurrentLinkedQueue<Runnable> o0 = new ConcurrentLinkedQueue<>();
    private volatile int inFlightTasks = 0;

    public e(@NotNull c dispatcher, int i, @NotNull TaskMode taskMode) {
        Intrinsics.checkParameterIsNotNull(dispatcher, "dispatcher");
        Intrinsics.checkParameterIsNotNull(taskMode, "taskMode");
        this.p0 = dispatcher;
        this.q0 = i;
        this.r0 = taskMode;
    }

    @Override // kotlinx.coroutines.scheduling.i
    public void Z() {
        Runnable poll = this.o0.poll();
        if (poll != null) {
            this.p0.a(poll, this, true);
            return;
        }
        s0.decrementAndGet(this);
        Runnable poll2 = this.o0.poll();
        if (poll2 != null) {
            a(poll2, true);
        }
    }

    @Override // kotlinx.coroutines.k0
    public void a(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        a(block, false);
    }

    @Override // kotlinx.coroutines.scheduling.i
    @NotNull
    public TaskMode a0() {
        return this.r0;
    }

    @Override // kotlinx.coroutines.s1
    @NotNull
    public Executor b0() {
        return this;
    }

    @NotNull
    public final c c0() {
        return this.p0;
    }

    @Override // kotlinx.coroutines.s1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher".toString());
    }

    public final int d0() {
        return this.q0;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        a(command, false);
    }

    @Override // kotlinx.coroutines.k0
    @NotNull
    public String toString() {
        return super.toString() + "[dispatcher = " + this.p0 + ']';
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void a(java.lang.Runnable r3, boolean r4) {
        /*
            r2 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.e.s0
            int r0 = r0.incrementAndGet(r2)
            int r1 = r2.q0
            if (r0 > r1) goto L_0x0010
            kotlinx.coroutines.scheduling.c r0 = r2.p0
            r0.a(r3, r2, r4)
            return
        L_0x0010:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Runnable> r0 = r2.o0
            r0.add(r3)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = kotlinx.coroutines.scheduling.e.s0
            int r3 = r3.decrementAndGet(r2)
            int r0 = r2.q0
            if (r3 < r0) goto L_0x0020
            return
        L_0x0020:
            java.util.concurrent.ConcurrentLinkedQueue<java.lang.Runnable> r3 = r2.o0
            java.lang.Object r3 = r3.poll()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            if (r3 == 0) goto L_0x002b
            goto L_0x0000
        L_0x002b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.e.a(java.lang.Runnable, boolean):void");
    }
}
