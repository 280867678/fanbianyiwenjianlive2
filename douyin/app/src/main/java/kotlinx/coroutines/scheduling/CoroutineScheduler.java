package kotlinx.coroutines.scheduling;

import androidx.work.s;
import com.lzy.okgo.model.HttpHeaders;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.n3;
import kotlinx.coroutines.o3;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0000\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0003UVWB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u001c\u001a\u00020\u00192\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001f\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b!\u0010\u0011J\u0010\u0010\"\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\"\u0010\u0013J-\u0010%\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u000f2\n\u0010'\u001a\u00060\u0014j\u0002`\u0015H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b*\u0010\u0011J\u0010\u0010+\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b+\u0010\u0013J\u001b\u0010-\u001a\u00020\u00032\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b/\u0010 J\u001b\u00100\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101J+\u00104\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u00002\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u0010\u0011J\u0017\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\r\u001a\u00020\u00038Â\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0017\u0010\u001d\u001a\u00020\u00038Â\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0013R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0016\u0010M\u001a\u00020#8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010BR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\"\u0010S\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u001eR\u00020\u00000R8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "state", "blockingWorkers", "(J)I", "", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE, "()V", "createNewWorker", "()I", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "Lkotlinx/coroutines/scheduling/Task;", "createTask$kotlinx_coroutines_core", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "createTask", "createdWorkers", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "currentWorker", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "decrementBlockingWorkers", "decrementCreatedWorkers", "", "fair", "dispatch", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", "command", "execute", "(Ljava/lang/Runnable;)V", "incrementBlockingWorkers", "incrementCreatedWorkers", "worker", "parkedWorkersStackNextIndex", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "parkedWorkersStackPop", "parkedWorkersStackPush", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)V", "oldIndex", "newIndex", "parkedWorkersStackTopUpdate", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", "requestCpuWorker", "task", "runSafely", "(Lkotlinx/coroutines/scheduling/Task;)V", "timeout", "shutdown", "(J)V", "submitToLocalQueue", "(Lkotlinx/coroutines/scheduling/Task;Z)I", "toString", "()Ljava/lang/String;", "tryUnpark", "()Z", "getBlockingWorkers", "I", "Ljava/util/concurrent/Semaphore;", "cpuPermits", "Ljava/util/concurrent/Semaphore;", "getCreatedWorkers", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "J", "isTerminated", "Ljava/util/Random;", "random", "Ljava/util/Random;", "Ljava/lang/String;", "", "workers", "[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private static final int A0;
    private static final int C0;
    private static final int E0 = -1;
    private static final int F0 = 0;
    private static final int G0 = 1;
    private static final int H0 = -1;
    private static final int I0 = 0;
    private static final int J0 = 1;
    private static final int K0 = 21;
    private static final long L0 = 2097151;
    private static final long M0 = 4398044413952L;
    public static final int N0 = 1;
    public static final int O0 = 2097150;
    private static final long P0 = 2097151;
    private static final long Q0 = -2097152;
    private static final long R0 = 2097152;
    private static final int z0;
    private volatile int _isTerminated;
    volatile long controlState;
    private final d o0;
    private final Semaphore p0;
    private volatile long parkedWorkersStack;
    private final b[] q0;
    private final Random r0;
    private final int s0;
    private final int t0;
    private final long u0;
    private final String v0;
    public static final a S0 = new a(null);
    private static final int B0 = (int) TimeUnit.SECONDS.toNanos(1);
    private static final a0 D0 = new a0("NOT_IN_STACK");
    private static final AtomicLongFieldUpdater w0 = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
    static final AtomicLongFieldUpdater x0 = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
    private static final AtomicIntegerFieldUpdater y0 = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    /* compiled from: CoroutineScheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "RETIRING", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        RETIRING,
        TERMINATED
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }

        @JvmStatic
        private static /* synthetic */ void b() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes2.dex */
    public final class b extends Thread {
        private static final AtomicIntegerFieldUpdater v0 = AtomicIntegerFieldUpdater.newUpdater(b.class, "terminationState");
        private volatile int indexInArray;
        @Nullable
        private volatile Object nextParkedWorker;
        @NotNull
        private final WorkQueue o0;
        private long p0;
        private long q0;
        private int r0;
        private int s0;
        private volatile int spins;
        @NotNull
        private volatile WorkerState state;
        private int t0;
        private volatile int terminationState;

        private b() {
            setDaemon(true);
            this.o0 = new WorkQueue();
            this.state = WorkerState.RETIRING;
            this.terminationState = 0;
            this.nextParkedWorker = CoroutineScheduler.D0;
            this.r0 = CoroutineScheduler.C0;
            this.s0 = CoroutineScheduler.this.r0.nextInt();
        }

        private final boolean k() {
            h a2 = CoroutineScheduler.this.o0.a(TaskMode.PROBABLY_BLOCKING);
            if (a2 == null) {
                return true;
            }
            this.o0.a(a2, CoroutineScheduler.this.o0);
            return false;
        }

        private final void l() {
            b(WorkerState.PARKING);
            if (k()) {
                this.terminationState = 0;
                if (this.p0 == 0) {
                    this.p0 = System.nanoTime() + CoroutineScheduler.this.u0;
                }
                if (a(CoroutineScheduler.this.u0) && System.nanoTime() - this.p0 >= 0) {
                    this.p0 = 0L;
                    p();
                }
            }
        }

        private final void m() {
            int coerceAtMost;
            int i = this.spins;
            if (i <= CoroutineScheduler.A0) {
                this.spins = i + 1;
                if (i >= CoroutineScheduler.z0) {
                    Thread.yield();
                    return;
                }
                return;
            }
            if (this.r0 < CoroutineScheduler.B0) {
                coerceAtMost = RangesKt___RangesKt.coerceAtMost((this.r0 * 3) >>> 1, CoroutineScheduler.B0);
                this.r0 = coerceAtMost;
            }
            b(WorkerState.PARKING);
            a(this.r0);
        }

        private final h n() {
            h e;
            h a2;
            boolean z = a(CoroutineScheduler.this.s0 * 2) == 0;
            if (z && (a2 = CoroutineScheduler.this.o0.a(TaskMode.NON_BLOCKING)) != null) {
                return a2;
            }
            h b2 = this.o0.b();
            return b2 != null ? b2 : (z || (e = CoroutineScheduler.this.o0.e()) == null) ? o() : e;
        }

        private final h o() {
            int a0 = CoroutineScheduler.this.a0();
            if (a0 < 2) {
                return null;
            }
            int i = this.t0;
            if (i == 0) {
                i = a(a0);
            }
            int i2 = i + 1;
            if (i2 > a0) {
                i2 = 1;
            }
            this.t0 = i2;
            b bVar = CoroutineScheduler.this.q0[i2];
            if (bVar == null || bVar == this || !this.o0.a(bVar.o0, CoroutineScheduler.this.o0)) {
                return null;
            }
            return this.o0.b();
        }

        private final void p() {
            synchronized (CoroutineScheduler.this.q0) {
                if (!CoroutineScheduler.this.isTerminated()) {
                    if (CoroutineScheduler.this.a0() > CoroutineScheduler.this.s0) {
                        if (k()) {
                            if (v0.compareAndSet(this, 0, 1)) {
                                int i = this.indexInArray;
                                b(0);
                                CoroutineScheduler.this.a(this, i, 0);
                                int andDecrement = (int) (CoroutineScheduler.x0.getAndDecrement(CoroutineScheduler.this) & 2097151);
                                if (andDecrement != i) {
                                    b bVar = CoroutineScheduler.this.q0[andDecrement];
                                    if (bVar == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    CoroutineScheduler.this.q0[i] = bVar;
                                    bVar.b(i);
                                    CoroutineScheduler.this.a(bVar, andDecrement, i);
                                }
                                CoroutineScheduler.this.q0[andDecrement] = null;
                                Unit unit = Unit.INSTANCE;
                                this.state = WorkerState.TERMINATED;
                            }
                        }
                    }
                }
            }
        }

        public final void a(@NotNull WorkerState workerState) {
            Intrinsics.checkParameterIsNotNull(workerState, "<set-?>");
            this.state = workerState;
        }

        public final int b() {
            return this.indexInArray;
        }

        @NotNull
        public final WorkQueue c() {
            return this.o0;
        }

        @Nullable
        public final Object d() {
            return this.nextParkedWorker;
        }

        @NotNull
        public final CoroutineScheduler e() {
            return CoroutineScheduler.this;
        }

        public final void f() {
            this.r0 = CoroutineScheduler.C0;
            this.spins = 0;
        }

        public final boolean g() {
            return this.state == WorkerState.BLOCKING;
        }

        @Override // java.lang.Thread
        @NotNull
        public final WorkerState getState() {
            return this.state;
        }

        public final boolean h() {
            return this.state == WorkerState.PARKING;
        }

        public final boolean i() {
            if (this.state == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            if (!CoroutineScheduler.this.p0.tryAcquire()) {
                return false;
            }
            this.state = WorkerState.CPU_ACQUIRED;
            return true;
        }

        public final boolean j() {
            int i = this.terminationState;
            if (i == 1 || i == -1) {
                return false;
            }
            if (i == 0) {
                return v0.compareAndSet(this, 0, -1);
            }
            throw new IllegalStateException(("Invalid terminationState = " + i).toString());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z = false;
            while (!CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                h a2 = a();
                if (a2 == null) {
                    if (this.state == WorkerState.CPU_ACQUIRED) {
                        m();
                    } else {
                        l();
                    }
                    z = true;
                } else {
                    TaskMode b2 = a2.b();
                    if (z) {
                        b(b2);
                        z = false;
                    }
                    a(b2, a2.o0);
                    CoroutineScheduler.this.a(a2);
                    a(b2);
                }
            }
            b(WorkerState.TERMINATED);
        }

        public final void a(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        public final void b(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.v0);
            sb.append("-worker-");
            sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
            setName(sb.toString());
            this.indexInArray = i;
        }

        private final void a(TaskMode taskMode, long j) {
            if (taskMode != TaskMode.NON_BLOCKING) {
                CoroutineScheduler.x0.addAndGet(CoroutineScheduler.this, 2097152L);
                if (b(WorkerState.BLOCKING)) {
                    CoroutineScheduler.this.e0();
                }
            } else if (CoroutineScheduler.this.p0.availablePermits() != 0) {
                long a2 = k.h.a();
                long j2 = k.f10246b;
                if (a2 - j >= j2 && a2 - this.q0 >= j2 * 5) {
                    this.q0 = a2;
                    CoroutineScheduler.this.e0();
                }
            }
        }

        public final boolean b(@NotNull WorkerState newState) {
            Intrinsics.checkParameterIsNotNull(newState, "newState");
            WorkerState workerState = this.state;
            boolean z = workerState == WorkerState.CPU_ACQUIRED;
            if (z) {
                CoroutineScheduler.this.p0.release();
            }
            if (workerState != newState) {
                this.state = newState;
            }
            return z;
        }

        private final void b(TaskMode taskMode) {
            this.p0 = 0L;
            this.t0 = 0;
            if (this.state == WorkerState.PARKING) {
                if (s0.a()) {
                    if (!(taskMode == TaskMode.PROBABLY_BLOCKING)) {
                        throw new AssertionError();
                    }
                }
                this.state = WorkerState.BLOCKING;
                this.r0 = CoroutineScheduler.C0;
            }
            this.spins = 0;
        }

        public b(CoroutineScheduler coroutineScheduler, int i) {
            this();
            b(i);
        }

        private final void a(TaskMode taskMode) {
            if (taskMode != TaskMode.NON_BLOCKING) {
                CoroutineScheduler.x0.addAndGet(CoroutineScheduler.this, CoroutineScheduler.Q0);
                WorkerState workerState = this.state;
                if (workerState != WorkerState.TERMINATED) {
                    if (s0.a()) {
                        if (!(workerState == WorkerState.BLOCKING)) {
                            throw new AssertionError();
                        }
                    }
                    this.state = WorkerState.RETIRING;
                }
            }
        }

        public final int a(int i) {
            int i2 = this.s0;
            this.s0 = i2 ^ (i2 << 13);
            int i3 = this.s0;
            this.s0 = i3 ^ (i3 >> 17);
            int i4 = this.s0;
            this.s0 = i4 ^ (i4 << 5);
            int i5 = i - 1;
            if ((i5 & i) == 0) {
                return this.s0 & i5;
            }
            return (this.s0 & Integer.MAX_VALUE) % i;
        }

        private final boolean a(long j) {
            CoroutineScheduler.this.b(this);
            if (!k()) {
                return false;
            }
            LockSupport.parkNanos(j);
            return true;
        }

        @Nullable
        public final h a() {
            if (i()) {
                return n();
            }
            h b2 = this.o0.b();
            return b2 != null ? b2 : CoroutineScheduler.this.o0.a(TaskMode.PROBABLY_BLOCKING);
        }
    }

    static {
        int a2;
        int a3;
        long coerceAtLeast;
        long coerceAtMost;
        a2 = e0.a("kotlinx.coroutines.scheduler.spins", 1000, 1, 0, 8, (Object) null);
        z0 = a2;
        int i = z0;
        a3 = e0.a("kotlinx.coroutines.scheduler.yields", 0, 0, 0, 8, (Object) null);
        A0 = i + a3;
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(k.f10246b / 4, 10L);
        coerceAtMost = RangesKt___RangesKt.coerceAtMost(coerceAtLeast, B0);
        C0 = (int) coerceAtMost;
    }

    public CoroutineScheduler(int i, int i2, long j, @NotNull String schedulerName) {
        Intrinsics.checkParameterIsNotNull(schedulerName, "schedulerName");
        this.s0 = i;
        this.t0 = i2;
        this.u0 = j;
        this.v0 = schedulerName;
        if (this.s0 >= 1) {
            if (this.t0 >= this.s0) {
                if (this.t0 <= 2097150) {
                    if (this.u0 > 0) {
                        this.o0 = new d();
                        this.p0 = new Semaphore(this.s0, false);
                        this.parkedWorkersStack = 0L;
                        this.q0 = new b[this.t0 + 1];
                        this.controlState = 0L;
                        this.r0 = new Random();
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + this.u0 + " must be positive").toString());
                }
                throw new IllegalArgumentException(("Max pool size " + this.t0 + " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(("Max pool size " + this.t0 + " should be greater than or equals to core pool size " + this.s0).toString());
        }
        throw new IllegalArgumentException(("Core pool size " + this.s0 + " should be at least 1").toString());
    }

    private final int V() {
        synchronized (this.q0) {
            if (isTerminated()) {
                return -1;
            }
            long j = this.controlState;
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & M0) >> 21));
            boolean z = false;
            if (i2 >= this.s0) {
                return 0;
            }
            if (i < this.t0 && this.p0.availablePermits() != 0) {
                int i3 = ((int) (this.controlState & 2097151)) + 1;
                if (i3 > 0 && this.q0[i3] == null) {
                    b bVar = new b(this, i3);
                    bVar.start();
                    if (i3 == ((int) (2097151 & x0.incrementAndGet(this)))) {
                        z = true;
                    }
                    if (z) {
                        this.q0[i3] = bVar;
                        return i2 + 1;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            return 0;
        }
    }

    private final b W() {
        Thread currentThread = Thread.currentThread();
        if (!(currentThread instanceof b)) {
            currentThread = null;
        }
        b bVar = (b) currentThread;
        if (bVar == null || !Intrinsics.areEqual(bVar.e(), this)) {
            return null;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X() {
        x0.addAndGet(this, Q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Y() {
        return (int) (x0.getAndDecrement(this) & 2097151);
    }

    private final int Z() {
        return (int) ((this.controlState & M0) >> 21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a0() {
        return (int) (this.controlState & 2097151);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        x0.addAndGet(this, 2097152L);
    }

    private final int c0() {
        return (int) (x0.incrementAndGet(this) & 2097151);
    }

    private final b d0() {
        while (true) {
            long j = this.parkedWorkersStack;
            b bVar = this.q0[(int) (2097151 & j)];
            if (bVar == null) {
                return null;
            }
            long j2 = (2097152 + j) & Q0;
            int a2 = a(bVar);
            if (a2 >= 0 && w0.compareAndSet(this, j, a2 | j2)) {
                bVar.a(D0);
                return bVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e0() {
        if (this.p0.availablePermits() == 0) {
            f0();
        } else if (!f0()) {
            long j = this.controlState;
            if (((int) (2097151 & j)) - ((int) ((j & M0) >> 21)) < this.s0) {
                int V = V();
                if (V == 1 && this.s0 > 1) {
                    V();
                }
                if (V > 0) {
                    return;
                }
            }
            f0();
        }
    }

    private final boolean f0() {
        while (true) {
            b d0 = d0();
            if (d0 == null) {
                return false;
            }
            d0.f();
            boolean h = d0.h();
            LockSupport.unpark(d0);
            if (h && d0.j()) {
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTerminated() {
        return this._isTerminated != 0;
    }

    private final int n(long j) {
        return (int) ((j & M0) >> 21);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int o(long j) {
        return (int) (j & 2097151);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m(s.f);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        a(this, command, null, false, 6, null);
    }

    @NotNull
    public String toString() {
        b[] bVarArr;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (b bVar : this.q0) {
            if (bVar != null) {
                int c2 = bVar.c().c();
                int i6 = kotlinx.coroutines.scheduling.a.f10243a[bVar.getState().ordinal()];
                if (i6 == 1) {
                    i3++;
                } else if (i6 == 2) {
                    i2++;
                    arrayList.add(String.valueOf(c2) + "b");
                } else if (i6 == 3) {
                    i++;
                    arrayList.add(String.valueOf(c2) + "c");
                } else if (i6 == 4) {
                    i4++;
                    if (c2 > 0) {
                        arrayList.add(String.valueOf(c2) + "r");
                    }
                } else if (i6 == 5) {
                    i5++;
                }
            }
        }
        long j = this.controlState;
        return this.v0 + '@' + t0.b(this) + "[Pool Size {core = " + this.s0 + ", max = " + this.t0 + "}, Worker States {CPU = " + i + ", blocking = " + i2 + ", parked = " + i3 + ", retired = " + i4 + ", terminated = " + i5 + "}, running workers queues = " + arrayList + ", global queue size = " + this.o0.b() + ", Control State Workers {created = " + ((int) (2097151 & j)) + ", blocking = " + ((int) ((j & M0) >> 21)) + "}]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(b bVar) {
        long j;
        long j2;
        int b2;
        if (bVar.d() == D0) {
            do {
                j = this.parkedWorkersStack;
                int i = (int) (2097151 & j);
                j2 = (2097152 + j) & Q0;
                b2 = bVar.b();
                if (s0.a()) {
                    if (!(b2 != 0)) {
                        throw new AssertionError();
                    }
                }
                bVar.a(this.q0[i]);
            } while (!w0.compareAndSet(this, j, b2 | j2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0068, code lost:
        if (r9 != null) goto L_0x0073;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(long r9) {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = kotlinx.coroutines.scheduling.CoroutineScheduler.y0
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            kotlinx.coroutines.scheduling.CoroutineScheduler$b r0 = r8.W()
            kotlinx.coroutines.scheduling.CoroutineScheduler$b[] r3 = r8.q0
            monitor-enter(r3)
            long r4 = r8.controlState     // Catch: all -> 0x00a1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r5 = (int) r4
            monitor-exit(r3)
            if (r2 > r5) goto L_0x005d
            r3 = 1
        L_0x001d:
            kotlinx.coroutines.scheduling.CoroutineScheduler$b[] r4 = r8.q0
            r4 = r4[r3]
            if (r4 != 0) goto L_0x0026
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x0026:
            if (r4 == r0) goto L_0x0058
        L_0x0028:
            boolean r6 = r4.isAlive()
            if (r6 == 0) goto L_0x0035
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r9)
            goto L_0x0028
        L_0x0035:
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r6 = r4.getState()
            boolean r7 = kotlinx.coroutines.s0.a()
            if (r7 == 0) goto L_0x004f
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r7 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            if (r6 != r7) goto L_0x0045
            r6 = 1
            goto L_0x0046
        L_0x0045:
            r6 = 0
        L_0x0046:
            if (r6 == 0) goto L_0x0049
            goto L_0x004f
        L_0x0049:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L_0x004f:
            kotlinx.coroutines.scheduling.WorkQueue r4 = r4.c()
            kotlinx.coroutines.scheduling.d r6 = r8.o0
            r4.a(r6)
        L_0x0058:
            if (r3 == r5) goto L_0x005d
            int r3 = r3 + 1
            goto L_0x001d
        L_0x005d:
            kotlinx.coroutines.scheduling.d r9 = r8.o0
            r9.a()
        L_0x0062:
            if (r0 == 0) goto L_0x006b
            kotlinx.coroutines.scheduling.h r9 = r0.a()
            if (r9 == 0) goto L_0x006b
            goto L_0x0073
        L_0x006b:
            kotlinx.coroutines.scheduling.d r9 = r8.o0
            java.lang.Object r9 = r9.e()
            kotlinx.coroutines.scheduling.h r9 = (kotlinx.coroutines.scheduling.h) r9
        L_0x0073:
            if (r9 == 0) goto L_0x0079
            r8.a(r9)
            goto L_0x0062
        L_0x0079:
            if (r0 == 0) goto L_0x0080
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r9 = kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState.TERMINATED
            r0.b(r9)
        L_0x0080:
            boolean r9 = kotlinx.coroutines.s0.a()
            if (r9 == 0) goto L_0x009a
            java.util.concurrent.Semaphore r9 = r8.p0
            int r9 = r9.availablePermits()
            int r10 = r8.s0
            if (r9 != r10) goto L_0x0091
            r1 = 1
        L_0x0091:
            if (r1 == 0) goto L_0x0094
            goto L_0x009a
        L_0x0094:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L_0x009a:
            r9 = 0
            r8.parkedWorkersStack = r9
            r8.controlState = r9
            return
        L_0x00a1:
            r9 = move-exception
            monitor-exit(r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.scheduling.CoroutineScheduler.m(long):void");
    }

    private final int a(b bVar) {
        Object d2 = bVar.d();
        while (d2 != D0) {
            if (d2 == null) {
                return 0;
            }
            b bVar2 = (b) d2;
            int b2 = bVar2.b();
            if (b2 != 0) {
                return b2;
            }
            d2 = bVar2.d();
        }
        return -1;
    }

    public static /* synthetic */ void a(CoroutineScheduler coroutineScheduler, Runnable runnable, i iVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            iVar = g.p0;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        coroutineScheduler.a(runnable, iVar, z);
    }

    public final void a(@NotNull Runnable block, @NotNull i taskContext, boolean z) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        n3 b2 = o3.b();
        if (b2 != null) {
            b2.f();
        }
        h a2 = a(block, taskContext);
        int a3 = a(a2, z);
        if (a3 == -1) {
            return;
        }
        if (a3 != 1) {
            e0();
        } else if (this.o0.a((d) a2)) {
            e0();
        } else {
            throw new RejectedExecutionException(this.v0 + " was terminated");
        }
    }

    @NotNull
    public final h a(@NotNull Runnable block, @NotNull i taskContext) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        long a2 = k.h.a();
        if (!(block instanceof h)) {
            return new j(block, a2, taskContext);
        }
        h hVar = (h) block;
        hVar.o0 = a2;
        hVar.p0 = taskContext;
        return hVar;
    }

    public /* synthetic */ CoroutineScheduler(int i, int i2, long j, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? k.g : j, (i3 & 8) != 0 ? k.f10245a : str);
    }

    private final int a(h hVar, boolean z) {
        boolean z2;
        b W = W();
        if (W == null || W.getState() == WorkerState.TERMINATED) {
            return 1;
        }
        int i = -1;
        if (hVar.b() == TaskMode.NON_BLOCKING) {
            if (W.g()) {
                i = 0;
            } else if (!W.i()) {
                return 1;
            }
        }
        if (z) {
            z2 = W.c().b(hVar, this.o0);
        } else {
            z2 = W.c().a(hVar, this.o0);
        }
        if (!z2 || W.c().a() > k.f10247c) {
            return 0;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread thread = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(thread, "thread");
                thread.getUncaughtExceptionHandler().uncaughtException(thread, th);
                n3 b2 = o3.b();
                if (b2 == null) {
                }
            } finally {
                n3 b3 = o3.b();
                if (b3 != null) {
                    b3.d();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar, int i, int i2) {
        int i3;
        while (true) {
            long j = this.parkedWorkersStack;
            int i4 = (int) (2097151 & j);
            long j2 = (2097152 + j) & Q0;
            if (i4 == i) {
                i3 = i2 == 0 ? a(bVar) : i2;
            } else {
                i3 = i4;
            }
            if (i3 >= 0 && w0.compareAndSet(this, j, j2 | i3)) {
                return;
            }
        }
    }
}
