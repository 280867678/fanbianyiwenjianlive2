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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u00002\u00020\u00012\u00020\u0002:\u00044567B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0010\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00162\n\u0010\r\u001a\u00060\u0007j\u0002`\bH\u0004¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0014¢\u0006\u0004\b-\u0010\u0004R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00138T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00168T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0018¨\u00068"}, m3936d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "isCompleted", "Z", "isEmpty", "()Z", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bn  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f31960a = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");

    /* renamed from: b */
    private static final AtomicReferenceFieldUpdater f31961b = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    private volatile boolean isCompleted;
    private volatile Object _queue = null;
    private volatile Object _delayed = null;

    @Override // kotlinx.coroutines.Delay
    @Nullable
    /* renamed from: a */
    public Object mo2266a(long j, @NotNull Continuation<? super Unit> continuation) {
        return Delay.C5961a.m3813a(this, j, continuation);
    }

    @NotNull
    /* renamed from: a */
    public DisposableHandle mo2267a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return Delay.C5961a.m3814a(this, j, block);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: d */
    public boolean mo3724d() {
        Symbol abVar;
        if (!m3735j()) {
            return false;
        }
        C5972d dVar = (C5972d) this._delayed;
        if (dVar != null && !dVar.m2402b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj == null) {
            return true;
        }
        if (obj instanceof LockFreeTaskQueueCore) {
            return ((LockFreeTaskQueueCore) obj).m2293a();
        }
        abVar = C5974bq.f31976h;
        return obj == abVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: e */
    public long mo3723e() {
        AbstractRunnableC5971c d;
        Symbol abVar;
        if (super.mo3723e() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C5974bq.f31976h;
                return obj == abVar ? Long.MAX_VALUE : 0L;
            } else if (!((LockFreeTaskQueueCore) obj).m2293a()) {
                return 0L;
            }
        }
        C5972d dVar = (C5972d) this._delayed;
        if (dVar == null || (d = dVar.m2396d()) == null) {
            return Long.MAX_VALUE;
        }
        long j = d.f31966b;
        TimeSource a = C6088do.m2927a();
        return RangesKt.coerceAtLeast(j - (a != null ? a.m2932b() : System.nanoTime()), 0L);
    }

    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: k */
    protected void mo3722k() {
        ThreadLocalEventLoop.f32153a.m2943c();
        this.isCompleted = true;
        m3720n();
        do {
        } while (mo3726c() <= 0);
        m3719o();
    }

    @Override // kotlinx.coroutines.Delay
    /* renamed from: a */
    public void mo2265a(long j, @NotNull CancellableContinuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        long a = C5974bq.m3710a(j);
        if (a < 4611686018427387903L) {
            TimeSource a2 = C6088do.m2927a();
            long b = a2 != null ? a2.m2932b() : System.nanoTime();
            C5969a aVar = new C5969a(this, a + b, continuation);
            C6354q.m2208a(continuation, aVar);
            m3734a(b, (AbstractRunnableC5971c) aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    /* renamed from: b */
    public final DisposableHandle m3728b(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        long a = C5974bq.m3710a(j);
        if (a >= 4611686018427387903L) {
            return NonDisposableHandle.f32136a;
        }
        TimeSource a2 = C6088do.m2927a();
        long b = a2 != null ? a2.m2932b() : System.nanoTime();
        C5970b bVar = new C5970b(a + b, block);
        m3734a(b, (AbstractRunnableC5971c) bVar);
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    @Override // kotlinx.coroutines.EventLoop
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo3726c() {
        /*
            r7 = this;
            boolean r0 = r7.m3739f()
            if (r0 == 0) goto L_0x000b
            long r0 = r7.mo3723e()
            return r0
        L_0x000b:
            java.lang.Object r0 = r7._delayed
            kotlinx.coroutines.bn$d r0 = (kotlinx.coroutines.EventLoopImplBase.C5972d) r0
            if (r0 == 0) goto L_0x0051
            boolean r1 = r0.m2402b()
            if (r1 != 0) goto L_0x0051
            kotlinx.coroutines.dn r1 = kotlinx.coroutines.C6088do.m2927a()
            if (r1 == 0) goto L_0x0022
            long r1 = r1.m2932b()
            goto L_0x0026
        L_0x0022:
            long r1 = java.lang.System.nanoTime()
        L_0x0026:
            monitor-enter(r0)
            kotlinx.coroutines.internal.al r3 = r0.m2393f()     // Catch: all -> 0x004e
            r4 = 0
            if (r3 == 0) goto L_0x0048
            kotlinx.coroutines.bn$c r3 = (kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC5971c) r3     // Catch: all -> 0x004e
            boolean r5 = r3.m3718a(r1)     // Catch: all -> 0x004e
            r6 = 0
            if (r5 == 0) goto L_0x003e
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: all -> 0x004e
            boolean r3 = r7.m3727b(r3)     // Catch: all -> 0x004e
            goto L_0x003f
        L_0x003e:
            r3 = 0
        L_0x003f:
            if (r3 == 0) goto L_0x0046
            kotlinx.coroutines.internal.al r3 = r0.m2407a(r6)     // Catch: all -> 0x004e
            r4 = r3
        L_0x0046:
            monitor-exit(r0)
            goto L_0x0049
        L_0x0048:
            monitor-exit(r0)
        L_0x0049:
            kotlinx.coroutines.bn$c r4 = (kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC5971c) r4
            if (r4 == 0) goto L_0x0051
            goto L_0x0026
        L_0x004e:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x0051:
            java.lang.Runnable r0 = r7.m3729b()
            if (r0 == 0) goto L_0x005a
            r0.run()
        L_0x005a:
            long r0 = r7.mo3723e()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.EventLoopImplBase.mo3726c():long");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: a */
    public final void mo1971a(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        m3733a(block);
    }

    /* renamed from: a */
    public final void m3733a(@NotNull Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        if (m3727b(task)) {
            m3714m();
        } else {
            DefaultExecutor.f31912b.m3733a(task);
        }
    }

    /* renamed from: n */
    private final void m3720n() {
        Symbol abVar;
        Symbol abVar2;
        if (!Debug.m3839a() || this.isCompleted) {
            while (true) {
                Object obj = this._queue;
                if (obj == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f31960a;
                    abVar = C5974bq.f31976h;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, abVar)) {
                        return;
                    }
                } else if (obj instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore) obj).m2281c();
                    return;
                } else {
                    abVar2 = C5974bq.f31976h;
                    if (obj != abVar2) {
                        LockFreeTaskQueueCore nVar = new LockFreeTaskQueueCore(8, true);
                        if (obj != null) {
                            nVar.m2289a((LockFreeTaskQueueCore) ((Runnable) obj));
                            if (f31960a.compareAndSet(this, obj, nVar)) {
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
    public final void m3734a(long j, @NotNull AbstractRunnableC5971c delayedTask) {
        Intrinsics.checkParameterIsNotNull(delayedTask, "delayedTask");
        switch (m3725c(j, delayedTask)) {
            case 0:
                if (m3732a(delayedTask)) {
                    m3714m();
                    return;
                }
                return;
            case 1:
                m3715b(j, delayedTask);
                return;
            case 2:
                return;
            default:
                throw new IllegalStateException("unexpected result".toString());
        }
    }

    /* renamed from: a */
    private final boolean m3732a(AbstractRunnableC5971c cVar) {
        C5972d dVar = (C5972d) this._delayed;
        return (dVar != null ? dVar.m2396d() : null) == cVar;
    }

    /* renamed from: c */
    private final int m3725c(long j, AbstractRunnableC5971c cVar) {
        if (this.isCompleted) {
            return 1;
        }
        C5972d dVar = (C5972d) this._delayed;
        if (dVar == null) {
            EventLoopImplBase bnVar = this;
            f31961b.compareAndSet(bnVar, null, new C5972d(j));
            Object obj = bnVar._delayed;
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            dVar = (C5972d) obj;
        }
        return cVar.m3717a(j, dVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final void m3721l() {
        this._queue = null;
        this._delayed = null;
    }

    /* renamed from: o */
    private final void m3719o() {
        AbstractRunnableC5971c e;
        TimeSource a = C6088do.m2927a();
        long b = a != null ? a.m2932b() : System.nanoTime();
        while (true) {
            C5972d dVar = (C5972d) this._delayed;
            if (dVar != null && (e = dVar.m2394e()) != null) {
                m3715b(b, e);
            } else {
                return;
            }
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m3936d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", FirebaseAnalytics.C4012b.f22911Y, "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC5971c implements Comparable<AbstractRunnableC5971c>, Runnable, DisposableHandle, ThreadSafeHeapNode {

        /* renamed from: a */
        private Object f31965a;
        @JvmPlatformAnnotations

        /* renamed from: b */
        public long f31966b;

        /* renamed from: c */
        private int f31967c = -1;

        public AbstractRunnableC5971c(long j) {
            this.f31966b = j;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        @Nullable
        /* renamed from: b */
        public ThreadSafeHeap<?> mo2389b() {
            Object obj = this.f31965a;
            if (!(obj instanceof ThreadSafeHeap)) {
                obj = null;
            }
            return (ThreadSafeHeap) obj;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: a */
        public void mo2390a(@Nullable ThreadSafeHeap<?> akVar) {
            Symbol abVar;
            Object obj = this.f31965a;
            abVar = C5974bq.f31969a;
            if (obj != abVar) {
                this.f31965a = akVar;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: a */
        public void mo2391a(int i) {
            this.f31967c = i;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: c */
        public int mo2388c() {
            return this.f31967c;
        }

        /* renamed from: a */
        public int compareTo(@NotNull AbstractRunnableC5971c other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            int i = ((this.f31966b - other.f31966b) > 0L ? 1 : ((this.f31966b - other.f31966b) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i < 0 ? -1 : 0;
        }

        /* renamed from: a */
        public final boolean m3718a(long j) {
            return j - this.f31966b >= 0;
        }

        /* renamed from: a */
        public final synchronized int m3717a(long j, @NotNull C5972d delayed, @NotNull EventLoopImplBase eventLoop) {
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(delayed, "delayed");
            Intrinsics.checkParameterIsNotNull(eventLoop, "eventLoop");
            Object obj = this.f31965a;
            abVar = C5974bq.f31969a;
            if (obj == abVar) {
                return 2;
            }
            AbstractRunnableC5971c cVar = this;
            synchronized (delayed) {
                AbstractRunnableC5971c f = delayed.m2393f();
                if (eventLoop.isCompleted) {
                    return 1;
                }
                if (f == null) {
                    delayed.f31968a = j;
                } else {
                    long j2 = f.f31966b;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - delayed.f31968a > 0) {
                        delayed.f31968a = j;
                    }
                }
                if (this.f31966b - delayed.f31968a < 0) {
                    this.f31966b = delayed.f31968a;
                }
                delayed.m2397c((C5972d) cVar);
                return 0;
            }
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public final synchronized void mo2037a() {
            Symbol abVar;
            Symbol abVar2;
            Object obj = this.f31965a;
            abVar = C5974bq.f31969a;
            if (obj != abVar) {
                if (!(obj instanceof C5972d)) {
                    obj = null;
                }
                C5972d dVar = (C5972d) obj;
                if (dVar != null) {
                    dVar.m2400b((C5972d) this);
                }
                abVar2 = C5974bq.f31969a;
                this.f31965a = abVar2;
            }
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.f31966b + ']';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventLoop.common.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m3936d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$a */
    /* loaded from: classes2.dex */
    public final class C5969a extends AbstractRunnableC5971c {

        /* renamed from: a */
        final /* synthetic */ EventLoopImplBase f31962a;

        /* renamed from: c */
        private final CancellableContinuation<Unit> f31963c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5969a(EventLoopImplBase bnVar, long j, @NotNull CancellableContinuation<? super Unit> cont) {
            super(j);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f31962a = bnVar;
            this.f31963c = cont;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f31963c.mo2228a((CoroutineDispatcher) this.f31962a, (EventLoopImplBase) Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC5971c
        @NotNull
        public String toString() {
            return super.toString() + this.f31963c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventLoop.common.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(JLjava/lang/Runnable;)V", "run", "", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$b */
    /* loaded from: classes2.dex */
    public static final class C5970b extends AbstractRunnableC5971c {

        /* renamed from: a */
        private final Runnable f31964a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5970b(long j, @NotNull Runnable block) {
            super(j);
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f31964a = block;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f31964a.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.AbstractRunnableC5971c
        @NotNull
        public String toString() {
            return super.toString() + this.f31964a.toString();
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3936d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.bn$d */
    /* loaded from: classes2.dex */
    public static final class C5972d extends ThreadSafeHeap<AbstractRunnableC5971c> {
        @JvmPlatformAnnotations

        /* renamed from: a */
        public long f31968a;

        public C5972d(long j) {
            this.f31968a = j;
        }
    }

    /* renamed from: b */
    private final boolean m3727b(Runnable runnable) {
        Symbol abVar;
        while (true) {
            Object obj = this._queue;
            if (this.isCompleted) {
                return false;
            }
            if (obj == null) {
                if (f31960a.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C5974bq.f31976h;
                if (obj == abVar) {
                    return false;
                }
                LockFreeTaskQueueCore nVar = new LockFreeTaskQueueCore(8, true);
                if (obj != null) {
                    nVar.m2289a((LockFreeTaskQueueCore) ((Runnable) obj));
                    nVar.m2289a((LockFreeTaskQueueCore) runnable);
                    if (f31960a.compareAndSet(this, obj, nVar)) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                LockFreeTaskQueueCore nVar2 = (LockFreeTaskQueueCore) obj;
                switch (nVar2.m2289a((LockFreeTaskQueueCore) runnable)) {
                    case 0:
                        return true;
                    case 1:
                        f31960a.compareAndSet(this, obj, nVar2.m2279e());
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
    private final Runnable m3729b() {
        Symbol abVar;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                abVar = C5974bq.f31976h;
                if (obj == abVar) {
                    return null;
                }
                if (f31960a.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) obj;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                LockFreeTaskQueueCore nVar = (LockFreeTaskQueueCore) obj;
                Object d = nVar.m2280d();
                if (d != LockFreeTaskQueueCore.f32589o) {
                    return (Runnable) d;
                }
                f31960a.compareAndSet(this, obj, nVar.m2279e());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }
}
