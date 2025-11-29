package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.j0;
import kotlinx.coroutines.internal.k0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.y0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EventLoop.common.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u00002\u00020\u00012\u00020\u0002:\u00044567B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0010\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00162\n\u0010\r\u001a\u00060\u0007j\u0002`\bH\u0004¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0014¢\u0006\u0004\b-\u0010\u0004R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00138T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00168T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0018¨\u00068"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "isCompleted", "Z", "isEmpty", "()Z", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public abstract class n1 extends o1 implements y0 {
    private static final AtomicReferenceFieldUpdater r0 = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_queue");
    private static final AtomicReferenceFieldUpdater s0 = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_delayed");
    private volatile boolean isCompleted;
    private volatile Object _queue = null;
    private volatile Object _delayed = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public final class a extends c {
        private final n<Unit> r0;
        final /* synthetic */ n1 s0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(n1 n1Var, @NotNull long j, n<? super Unit> cont) {
            super(j);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.s0 = n1Var;
            this.r0 = cont;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.r0.a((k0) this.s0, (n1) Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.n1.c
        @NotNull
        public String toString() {
            return super.toString() + this.r0.toString();
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    private static final class b extends c {
        private final Runnable r0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, @NotNull Runnable block) {
            super(j);
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.r0 = block;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.r0.run();
        }

        @Override // kotlinx.coroutines.n1.c
        @NotNull
        public String toString() {
            return super.toString() + this.r0.toString();
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public static abstract class c implements Runnable, Comparable<c>, i1, k0 {
        private Object o0;
        private int p0 = -1;
        @JvmField
        public long q0;

        public c(long j) {
            this.q0 = j;
        }

        @Override // kotlinx.coroutines.internal.k0
        @Nullable
        public j0<?> a() {
            Object obj = this.o0;
            if (!(obj instanceof j0)) {
                obj = null;
            }
            return (j0) obj;
        }

        @Override // kotlinx.coroutines.i1
        public final synchronized void b() {
            a0 a0Var;
            a0 a0Var2;
            Object obj = this.o0;
            a0Var = q1.f10228a;
            if (obj != a0Var) {
                if (!(obj instanceof d)) {
                    obj = null;
                }
                d dVar = (d) obj;
                if (dVar != null) {
                    dVar.c((d) this);
                }
                a0Var2 = q1.f10228a;
                this.o0 = a0Var2;
            }
        }

        @Override // kotlinx.coroutines.internal.k0
        public int getIndex() {
            return this.p0;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.q0 + ']';
        }

        @Override // kotlinx.coroutines.internal.k0
        public void a(@Nullable j0<?> j0Var) {
            a0 a0Var;
            Object obj = this.o0;
            a0Var = q1.f10228a;
            if (obj != a0Var) {
                this.o0 = j0Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // kotlinx.coroutines.internal.k0
        public void a(int i) {
            this.p0 = i;
        }

        /* renamed from: a */
        public int compareTo(@NotNull c other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            int i = ((this.q0 - other.q0) > 0L ? 1 : ((this.q0 - other.q0) == 0L ? 0 : -1));
            if (i > 0) {
                return 1;
            }
            return i < 0 ? -1 : 0;
        }

        public final boolean a(long j) {
            return j - this.q0 >= 0;
        }

        public final synchronized int a(long j, @NotNull d delayed, @NotNull n1 eventLoop) {
            a0 a0Var;
            Intrinsics.checkParameterIsNotNull(delayed, "delayed");
            Intrinsics.checkParameterIsNotNull(eventLoop, "eventLoop");
            Object obj = this.o0;
            a0Var = q1.f10228a;
            if (obj == a0Var) {
                return 2;
            }
            synchronized (delayed) {
                c b2 = delayed.b();
                if (eventLoop.isCompleted) {
                    return 1;
                }
                if (b2 == null) {
                    delayed.f10223b = j;
                } else {
                    long j2 = b2.q0;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - delayed.f10223b > 0) {
                        delayed.f10223b = j;
                    }
                }
                if (this.q0 - delayed.f10223b < 0) {
                    this.q0 = delayed.f10223b;
                }
                delayed.a((d) this);
                return 0;
            }
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j0<c> {
        @JvmField

        /* renamed from: b  reason: collision with root package name */
        public long f10223b;

        public d(long j) {
            this.f10223b = j;
        }
    }

    private final int c(long j, c cVar) {
        if (this.isCompleted) {
            return 1;
        }
        d dVar = (d) this._delayed;
        if (dVar == null) {
            s0.compareAndSet(this, null, new d(j));
            Object obj = this._delayed;
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            dVar = (d) obj;
        }
        return cVar.a(j, dVar, this);
    }

    private final void l0() {
        a0 a0Var;
        a0 a0Var2;
        if (!s0.a() || this.isCompleted) {
            while (true) {
                Object obj = this._queue;
                if (obj == null) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r0;
                    a0Var = q1.h;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, a0Var)) {
                        return;
                    }
                } else if (obj instanceof m) {
                    ((m) obj).a();
                    return;
                } else {
                    a0Var2 = q1.h;
                    if (obj != a0Var2) {
                        m mVar = new m(8, true);
                        if (obj != null) {
                            mVar.a((m) ((Runnable) obj));
                            if (r0.compareAndSet(this, obj, mVar)) {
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

    private final Runnable m0() {
        a0 a0Var;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof m)) {
                a0Var = q1.h;
                if (obj == a0Var) {
                    return null;
                }
                if (r0.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) obj;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                m mVar = (m) obj;
                Object f = mVar.f();
                if (f != m.s) {
                    return (Runnable) f;
                }
                r0.compareAndSet(this, obj, mVar.e());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    private final void n0() {
        c f;
        n3 b2 = o3.b();
        long c2 = b2 != null ? b2.c() : System.nanoTime();
        while (true) {
            d dVar = (d) this._delayed;
            if (dVar != null && (f = dVar.f()) != null) {
                a(c2, f);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public final i1 b(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        long b2 = q1.b(j);
        if (b2 >= 4611686018427387903L) {
            return r2.o0;
        }
        n3 b3 = o3.b();
        long c2 = b3 != null ? b3.c() : System.nanoTime();
        b bVar = new b(b2 + c2, block);
        b(c2, (c) bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.m1
    public long b0() {
        c e;
        long coerceAtLeast;
        a0 a0Var;
        if (super.b0() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof m)) {
                a0Var = q1.h;
                return obj == a0Var ? Long.MAX_VALUE : 0L;
            } else if (!((m) obj).d()) {
                return 0L;
            }
        }
        d dVar = (d) this._delayed;
        if (dVar == null || (e = dVar.e()) == null) {
            return Long.MAX_VALUE;
        }
        long j = e.q0;
        n3 b2 = o3.b();
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j - (b2 != null ? b2.c() : System.nanoTime()), 0L);
        return coerceAtLeast;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.m1
    public boolean c0() {
        a0 a0Var;
        if (!e0()) {
            return false;
        }
        d dVar = (d) this._delayed;
        if (dVar != null && !dVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof m) {
                return ((m) obj).d();
            }
            a0Var = q1.h;
            if (obj != a0Var) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    @Override // kotlinx.coroutines.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f0() {
        /*
            r7 = this;
            boolean r0 = r7.g0()
            if (r0 == 0) goto L_0x000b
            long r0 = r7.b0()
            return r0
        L_0x000b:
            java.lang.Object r0 = r7._delayed
            kotlinx.coroutines.n1$d r0 = (kotlinx.coroutines.n1.d) r0
            if (r0 == 0) goto L_0x004f
            boolean r1 = r0.d()
            if (r1 != 0) goto L_0x004f
            kotlinx.coroutines.n3 r1 = kotlinx.coroutines.o3.b()
            if (r1 == 0) goto L_0x0022
            long r1 = r1.c()
            goto L_0x0026
        L_0x0022:
            long r1 = java.lang.System.nanoTime()
        L_0x0026:
            monitor-enter(r0)
            kotlinx.coroutines.internal.k0 r3 = r0.b()     // Catch: all -> 0x004c
            r4 = 0
            if (r3 == 0) goto L_0x0046
            kotlinx.coroutines.n1$c r3 = (kotlinx.coroutines.n1.c) r3     // Catch: all -> 0x004c
            boolean r5 = r3.a(r1)     // Catch: all -> 0x004c
            r6 = 0
            if (r5 == 0) goto L_0x003c
            boolean r3 = r7.b(r3)     // Catch: all -> 0x004c
            goto L_0x003d
        L_0x003c:
            r3 = 0
        L_0x003d:
            if (r3 == 0) goto L_0x0044
            kotlinx.coroutines.internal.k0 r3 = r0.a(r6)     // Catch: all -> 0x004c
            r4 = r3
        L_0x0044:
            monitor-exit(r0)
            goto L_0x0047
        L_0x0046:
            monitor-exit(r0)
        L_0x0047:
            kotlinx.coroutines.n1$c r4 = (kotlinx.coroutines.n1.c) r4
            if (r4 == 0) goto L_0x004f
            goto L_0x0026
        L_0x004c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L_0x004f:
            java.lang.Runnable r0 = r7.m0()
            if (r0 == 0) goto L_0x0058
            r0.run()
        L_0x0058:
            long r0 = r7.b0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.n1.f0():long");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void k0() {
        this._queue = null;
        this._delayed = null;
    }

    @Override // kotlinx.coroutines.m1
    protected void shutdown() {
        k3.f10217b.c();
        this.isCompleted = true;
        l0();
        do {
        } while (f0() <= 0);
        n0();
    }

    @Override // kotlinx.coroutines.y0
    @Nullable
    public Object a(long j, @NotNull Continuation<? super Unit> continuation) {
        return y0.a.a(this, j, continuation);
    }

    @Override // kotlinx.coroutines.y0
    @NotNull
    public i1 a(long j, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return y0.a.a(this, j, block);
    }

    @Override // kotlinx.coroutines.y0
    public void a(long j, @NotNull n<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        long b2 = q1.b(j);
        if (b2 < 4611686018427387903L) {
            n3 b3 = o3.b();
            long c2 = b3 != null ? b3.c() : System.nanoTime();
            a aVar = new a(this, b2 + c2, continuation);
            q.a(continuation, aVar);
            b(c2, (c) aVar);
        }
    }

    public final void b(long j, @NotNull c delayedTask) {
        Intrinsics.checkParameterIsNotNull(delayedTask, "delayedTask");
        int c2 = c(j, delayedTask);
        if (c2 != 0) {
            if (c2 == 1) {
                a(j, delayedTask);
            } else if (c2 != 2) {
                throw new IllegalStateException("unexpected result".toString());
            }
        } else if (a(delayedTask)) {
            j0();
        }
    }

    private final boolean b(Runnable runnable) {
        a0 a0Var;
        while (true) {
            Object obj = this._queue;
            if (this.isCompleted) {
                return false;
            }
            if (obj == null) {
                if (r0.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof m)) {
                a0Var = q1.h;
                if (obj == a0Var) {
                    return false;
                }
                m mVar = new m(8, true);
                if (obj != null) {
                    mVar.a((m) ((Runnable) obj));
                    mVar.a((m) runnable);
                    if (r0.compareAndSet(this, obj, mVar)) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                m mVar2 = (m) obj;
                int a2 = mVar2.a((m) runnable);
                if (a2 == 0) {
                    return true;
                }
                if (a2 == 1) {
                    r0.compareAndSet(this, obj, mVar2.e());
                } else if (a2 == 2) {
                    return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    @Override // kotlinx.coroutines.k0
    public final void a(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        a(block);
    }

    public final void a(@NotNull Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        if (b(task)) {
            j0();
        } else {
            u0.A0.a(task);
        }
    }

    private final boolean a(c cVar) {
        d dVar = (d) this._delayed;
        return (dVar != null ? dVar.e() : null) == cVar;
    }
}
