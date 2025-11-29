package kotlinx.coroutines;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EventLoop.common.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u00002\u00020\u00012\u00020\u0002:\u00044567B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0010\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00162\n\u0010\r\u001a\u00060\u0007j\u0002`\bH\u0004¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0014¢\u0006\u0004\b-\u0010\u0004R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00138T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00168T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0018¨\u00068"}, m3940d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "isCompleted", "Z", "isEmpty", "()Z", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bn  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f35478a = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");

    /* renamed from: b */
    private static final AtomicReferenceFieldUpdater f35479b = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    private volatile boolean isCompleted;
    private volatile Object _queue = null;
    private volatile Object _delayed = null;

    @Override // kotlinx.coroutines.Delay
    @Nullable
    /* renamed from: a */
    public Object mo2265a(long j, @NotNull Continuation<? super Unit> continuation) {
        return Delay.C7029a.m3811a(this, j, continuation);
    }

    @NotNull
    /* renamed from: a */
    public DisposableHandle mo2266a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return Delay.C7029a.m3812a(this, j, block);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: d */
    public boolean mo3722d() {
        Symbol abVar;
        if (!m3733j()) {
            return false;
        }
        C7040d dVar = (C7040d) this._delayed;
        if (dVar != null && !dVar.m2401b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj == null) {
            return true;
        }
        if (obj instanceof LockFreeTaskQueueCore) {
            return ((LockFreeTaskQueueCore) obj).m2292a();
        }
        abVar = C7042bq.f35494h;
        return obj == abVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: e */
    public long mo3721e() {
        AbstractRunnableC7039c d;
        Symbol abVar;
        if (super.mo3721e() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C7042bq.f35494h;
                return obj == abVar ? Long.MAX_VALUE : 0L;
            } else if (!((LockFreeTaskQueueCore) obj).m2292a()) {
                return 0L;
            }
        }
        C7040d dVar = (C7040d) this._delayed;
        if (dVar == null || (d = dVar.m2395d()) == null) {
            return Long.MAX_VALUE;
        }
        long j = d.f35484b;
        TimeSource a = C7156do.m2926a();
        return RangesKt.coerceAtLeast(j - (a != null ? a.m2931b() : System.nanoTime()), 0L);
    }

    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: k */
    protected void mo3720k() {
        ThreadLocalEventLoop.f35671a.m2942c();
        this.isCompleted = true;
        m3718n();
        do {
        } while (mo3724c() <= 0);
        m3717o();
    }

    @Override // kotlinx.coroutines.Delay
    /* renamed from: a */
    public void mo2264a(long j, @NotNull CancellableContinuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        long a = C7042bq.m3708a(j);
        if (a < 4611686018427387903L) {
            TimeSource a2 = C7156do.m2926a();
            long b = a2 != null ? a2.m2931b() : System.nanoTime();
            C7037a aVar = new C7037a(this, a + b, continuation);
            C7422q.m2207a(continuation, aVar);
            m3732a(b, (AbstractRunnableC7039c) aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public final DisposableHandle m3726b(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        long a = C7042bq.m3708a(j);
        if (a >= 4611686018427387903L) {
            return NonDisposableHandle.f35654a;
        }
        TimeSource a2 = C7156do.m2926a();
        long b = a2 != null ? a2.m2931b() : System.nanoTime();
        C7038b bVar = new C7038b(a + b, block);
        m3732a(b, (AbstractRunnableC7039c) bVar);
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo3724c() {
        /*
            r7 = this;
            boolean r0 = r7.m3737f()
            if (r0 == 0) goto L_0x000b
            long r0 = r7.mo3721e()
            return r0
        L_0x000b:
            java.lang.Object r0 = r7._delayed
            kotlinx.coroutines.bn$d r0 = (kotlinx.coroutines.EventLoopImplBase.C7040d) r0
            if (r0 == 0) goto L_0x0051
            boolean r1 = r0.m2401b()
            if (r1 != 0) goto L_0x0051
            kotlinx.coroutines.dn r1 = kotlinx.coroutines.C7156do.m2926a()
            if (r1 == 0) goto L_0x0022
            long r1 = r1.m2931b()
            goto L_0x0026
        L_0x0022:
            long r1 = java.lang.System.nanoTime()
        L_0x0026:
            monitor-enter(r0)
            kotlinx.coroutines.internal.al r3 = r0.m2392f()     // Catch: all -> 0x004e
            r4 = 0
            if (r3 == 0) goto L_0x0048
            kotlinx.coroutines.bn$c r3 = (kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC7039c) r3     // Catch: all -> 0x004e
            boolean r5 = r3.m3716a(r1)     // Catch: all -> 0x004e
            r6 = 0
            if (r5 == 0) goto L_0x003e
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: all -> 0x004e
            boolean r3 = r7.m3725b(r3)     // Catch: all -> 0x004e
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            if (r3 == 0) goto L_0x0046
            kotlinx.coroutines.internal.al r3 = r0.m2406a(r6)     // Catch: all -> 0x004e
            r4 = r3
        L_0x0046:
            monitor-exit(r0)
            goto L_0x0049
        L_0x0048:
            monitor-exit(r0)
        L_0x0049:
            kotlinx.coroutines.bn$c r4 = (kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC7039c) r4
            if (r4 == 0) goto L_0x0051
            goto L_0x0026
        L_0x004e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x0051:
            java.lang.Runnable r0 = r7.m3727b()
            if (r0 == 0) goto L_0x005a
            r0.run()
        L_0x005a:
            long r0 = r7.mo3721e()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.EventLoopImplBase.mo3724c():long");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: a */
    public final void mo1970a(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        m3731a(block);
    }

    /* renamed from: a */
    public final void m3731a(@NotNull Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        if (m3725b(task)) {
            m3712m();
        } else {
            DefaultExecutor.f35430b.m3731a(task);
        }
    }

    /* renamed from: n */
    private final void m3718n() {
        Symbol abVar;
        Symbol abVar2;
        if (!C7025as.m3837a() || this.isCompleted) {
            while (true) {
                Object obj = this._queue;
                if (obj == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35478a;
                    abVar = C7042bq.f35494h;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, abVar)) {
                        return;
                    }
                } else if (obj instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore) obj).m2280c();
                    return;
                } else {
                    abVar2 = C7042bq.f35494h;
                    if (obj != abVar2) {
                        LockFreeTaskQueueCore nVar = new LockFreeTaskQueueCore(8, true);
                        if (obj != null) {
                            nVar.m2288a((LockFreeTaskQueueCore) ((Runnable) obj));
                            if (f35478a.compareAndSet(this, obj, nVar)) {
                                return;
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                        }
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public final void m3732a(long j, @NotNull AbstractRunnableC7039c delayedTask) {
        Intrinsics.checkParameterIsNotNull(delayedTask, "delayedTask");
        switch (m3723c(j, delayedTask)) {
            case 0:
                if (m3730a(delayedTask)) {
                    m3712m();
                    return;
                }
                return;
            case 1:
                m3713b(j, delayedTask);
                return;
            case 2:
                return;
            default:
                throw new IllegalStateException("unexpected result".toString());
        }
    }

    /* renamed from: a */
    private final boolean m3730a(AbstractRunnableC7039c cVar) {
        C7040d dVar = (C7040d) this._delayed;
        return (dVar != null ? dVar.m2395d() : null) == cVar;
    }

    /* renamed from: c */
    private final int m3723c(long j, AbstractRunnableC7039c cVar) {
        if (this.isCompleted) {
            return 1;
        }
        C7040d dVar = (C7040d) this._delayed;
        if (dVar == null) {
            EventLoopImplBase bnVar = this;
            f35479b.compareAndSet(bnVar, null, new C7040d(j));
            Object obj = bnVar._delayed;
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            dVar = (C7040d) obj;
        }
        return cVar.m3715a(j, dVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final void m3719l() {
        this._queue = null;
        this._delayed = null;
    }

    /* renamed from: o */
    private final void m3717o() {
        AbstractRunnableC7039c e;
        TimeSource a = C7156do.m2926a();
        long b = a != null ? a.m2931b() : System.nanoTime();
        while (true) {
            C7040d dVar = (C7040d) this._delayed;
            if (dVar != null && (e = dVar.m2393e()) != null) {
                m3713b(b, e);
            } else {
                return;
            }
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m3940d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", FirebaseAnalytics.C4375b.f24937Y, "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC7039c implements Comparable<AbstractRunnableC7039c>, Runnable, DisposableHandle, ThreadSafeHeapNode {

        /* renamed from: a */
        private Object f35483a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public long f35484b;

        /* renamed from: c */
        private int f35485c = -1;

        public AbstractRunnableC7039c(long j) {
            this.f35484b = j;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        @Nullable
        /* renamed from: b */
        public ThreadSafeHeap<?> mo2388b() {
            Object obj = this.f35483a;
            if (!(obj instanceof ThreadSafeHeap)) {
                obj = null;
            }
            return (ThreadSafeHeap) obj;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: a */
        public void mo2389a(@Nullable ThreadSafeHeap<?> akVar) {
            Symbol abVar;
            Object obj = this.f35483a;
            abVar = C7042bq.f35487a;
            if (obj != abVar) {
                this.f35483a = akVar;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: a */
        public void mo2390a(int i) {
            this.f35485c = i;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: c */
        public int mo2387c() {
            return this.f35485c;
        }

        /* renamed from: a */
        public int compareTo(@NotNull AbstractRunnableC7039c other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            int i = ((this.f35484b - other.f35484b) > 0L ? 1 : ((this.f35484b - other.f35484b) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i < 0 ? -1 : 0;
        }

        /* renamed from: a */
        public final boolean m3716a(long j) {
            return j - this.f35484b >= 0;
        }

        /* renamed from: a */
        public final synchronized int m3715a(long j, @NotNull C7040d delayed, @NotNull EventLoopImplBase eventLoop) {
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(delayed, "delayed");
            Intrinsics.checkParameterIsNotNull(eventLoop, "eventLoop");
            Object obj = this.f35483a;
            abVar = C7042bq.f35487a;
            if (obj == abVar) {
                return 2;
            }
            AbstractRunnableC7039c cVar = this;
            synchronized (delayed) {
                AbstractRunnableC7039c f = delayed.m2392f();
                if (eventLoop.isCompleted) {
                    return 1;
                }
                if (f == null) {
                    delayed.f35486a = j;
                } else {
                    long j2 = f.f35484b;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - delayed.f35486a > 0) {
                        delayed.f35486a = j;
                    }
                }
                if (this.f35484b - delayed.f35486a < 0) {
                    this.f35484b = delayed.f35486a;
                }
                delayed.m2396c((C7040d) cVar);
                return 0;
            }
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public final synchronized void mo2036a() {
            Symbol abVar;
            Symbol abVar2;
            Object obj = this.f35483a;
            abVar = C7042bq.f35487a;
            if (obj != abVar) {
                if (!(obj instanceof C7040d)) {
                    obj = null;
                }
                C7040d dVar = (C7040d) obj;
                if (dVar != null) {
                    dVar.m2399b((C7040d) this);
                }
                abVar2 = C7042bq.f35487a;
                this.f35483a = abVar2;
            }
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.f35484b + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventLoop.common.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m3940d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$a */
    /* loaded from: classes2.dex */
    public final class C7037a extends AbstractRunnableC7039c {

        /* renamed from: a */
        final /* synthetic */ EventLoopImplBase f35480a;

        /* renamed from: c */
        private final CancellableContinuation<Unit> f35481c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C7037a(EventLoopImplBase bnVar, long j, @NotNull CancellableContinuation<? super Unit> cont) {
            super(j);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f35480a = bnVar;
            this.f35481c = cont;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35481c.mo2227a((CoroutineDispatcher) this.f35480a, (EventLoopImplBase) Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC7039c
        @NotNull
        public String toString() {
            return super.toString() + this.f35481c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventLoop.common.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m3940d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(JLjava/lang/Runnable;)V", "run", "", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$b */
    /* loaded from: classes2.dex */
    public static final class C7038b extends AbstractRunnableC7039c {

        /* renamed from: a */
        private final Runnable f35482a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7038b(long j, @NotNull Runnable block) {
            super(j);
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f35482a = block;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35482a.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC7039c
        @NotNull
        public String toString() {
            return super.toString() + this.f35482a.toString();
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$d */
    /* loaded from: classes2.dex */
    public static final class C7040d extends ThreadSafeHeap<AbstractRunnableC7039c> {
        @JvmPlatformAnnotations

        /* renamed from: a */
        public long f35486a;

        public C7040d(long j) {
            this.f35486a = j;
        }
    }

    /* renamed from: b */
    private final boolean m3725b(Runnable runnable) {
        Symbol abVar;
        while (true) {
            Object obj = this._queue;
            if (this.isCompleted) {
                return false;
            }
            if (obj == null) {
                if (f35478a.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C7042bq.f35494h;
                if (obj == abVar) {
                    return false;
                }
                LockFreeTaskQueueCore nVar = new LockFreeTaskQueueCore(8, true);
                if (obj != null) {
                    nVar.m2288a((LockFreeTaskQueueCore) ((Runnable) obj));
                    nVar.m2288a((LockFreeTaskQueueCore) runnable);
                    if (f35478a.compareAndSet(this, obj, nVar)) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                LockFreeTaskQueueCore nVar2 = (LockFreeTaskQueueCore) obj;
                switch (nVar2.m2288a((LockFreeTaskQueueCore) runnable)) {
                    case 0:
                        return true;
                    case 1:
                        f35478a.compareAndSet(this, obj, nVar2.m2278e());
                        continue;
                    case 2:
                        return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    /* renamed from: b */
    private final Runnable m3727b() {
        Symbol abVar;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C7042bq.f35494h;
                if (obj == abVar) {
                    return null;
                }
                if (f35478a.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) obj;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                LockFreeTaskQueueCore nVar = (LockFreeTaskQueueCore) obj;
                Object d = nVar.m2279d();
                if (d != LockFreeTaskQueueCore.f36107o) {
                    return (Runnable) d;
                }
                f35478a.compareAndSet(this, obj, nVar.m2278e());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }
}
