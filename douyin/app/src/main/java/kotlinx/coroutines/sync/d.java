package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.internal.j;
import kotlinx.coroutines.internal.k;
import kotlinx.coroutines.internal.s;
import kotlinx.coroutines.n;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Mutex.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0002:\u0006$%&'()B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJT\u0010\u0015\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00032\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00028V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/selects/SelectClause2;", "", "", "locked", "<init>", "(Z)V", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class d implements kotlinx.coroutines.sync.c, kotlinx.coroutines.selects.e<Object, kotlinx.coroutines.sync.c> {
    static final AtomicReferenceFieldUpdater o0 = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_state");
    volatile Object _state;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    public static final class a extends c {
        @JvmField
        @NotNull
        public final n<Unit> s0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@Nullable Object obj, @NotNull n<? super Unit> cont) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.s0 = cont;
        }

        @Override // kotlinx.coroutines.sync.d.c
        public void d(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.s0.a(token);
        }

        @Override // kotlinx.coroutines.sync.d.c
        @Nullable
        public Object r() {
            return n.a.a(this.s0, Unit.INSTANCE, null, 2, null);
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "LockCont[" + this.r0 + ", " + this.s0 + ']';
        }
    }

    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    private static final class b<R> extends c {
        @JvmField
        @NotNull
        public final kotlinx.coroutines.sync.c s0;
        @JvmField
        @NotNull
        public final kotlinx.coroutines.selects.f<R> t0;
        @JvmField
        @NotNull
        public final Function2<kotlinx.coroutines.sync.c, Continuation<? super R>, Object> u0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(@Nullable Object obj, @NotNull kotlinx.coroutines.sync.c mutex, @NotNull kotlinx.coroutines.selects.f<? super R> select, @NotNull Function2<? super kotlinx.coroutines.sync.c, ? super Continuation<? super R>, ? extends Object> block) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.s0 = mutex;
            this.t0 = select;
            this.u0 = block;
        }

        @Override // kotlinx.coroutines.sync.d.c
        public void d(@NotNull Object token) {
            a0 a0Var;
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (s0.a()) {
                a0Var = MutexKt.f10260d;
                if (!(token == a0Var)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.u0, this.s0, this.t0.f());
        }

        @Override // kotlinx.coroutines.sync.d.c
        @Nullable
        public Object r() {
            a0 a0Var;
            if (!this.t0.b(null)) {
                return null;
            }
            a0Var = MutexKt.f10260d;
            return a0Var;
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "LockSelect[" + this.r0 + ", " + this.s0 + ", " + this.t0 + ']';
        }
    }

    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    private static abstract class c extends k implements i1 {
        @JvmField
        @Nullable
        public final Object r0;

        public c(@Nullable Object obj) {
            this.r0 = obj;
        }

        @Override // kotlinx.coroutines.i1
        public final void b() {
            o();
        }

        public abstract void d(@NotNull Object obj);

        @Nullable
        public abstract Object r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    /* renamed from: kotlinx.coroutines.sync.d$d  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0382d extends i {
        @JvmField
        @NotNull
        public Object r0;

        public C0382d(@NotNull Object owner) {
            Intrinsics.checkParameterIsNotNull(owner, "owner");
            this.r0 = owner;
        }

        @Override // kotlinx.coroutines.internal.k
        @NotNull
        public String toString() {
            return "LockedQueue[" + this.r0 + ']';
        }
    }

    /* compiled from: Mutex.kt */
    /* loaded from: classes2.dex */
    private static final class f extends s {
        @JvmField
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final C0382d f10269a;

        public f(@NotNull C0382d queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f10269a = queue;
        }

        @Override // kotlinx.coroutines.internal.s
        @Nullable
        public Object a(@Nullable Object obj) {
            a0 a0Var;
            Object obj2 = this.f10269a.r() ? MutexKt.h : this.f10269a;
            if (obj != null) {
                d dVar = (d) obj;
                d.o0.compareAndSet(dVar, this, obj2);
                if (dVar._state != this.f10269a) {
                    return null;
                }
                a0Var = MutexKt.f10259c;
                return a0Var;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class g extends k.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f10270d;
        final /* synthetic */ Object e;
        final /* synthetic */ n f;
        final /* synthetic */ a g;
        final /* synthetic */ d h;
        final /* synthetic */ Object i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar, k kVar2, Object obj, n nVar, a aVar, d dVar, Object obj2) {
            super(kVar2);
            this.f10270d = kVar;
            this.e = obj;
            this.f = nVar;
            this.g = aVar;
            this.h = dVar;
            this.i = obj2;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.h._state == this.e) {
                return null;
            }
            return j.i();
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class h extends k.c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k f10271d;
        final /* synthetic */ d e;
        final /* synthetic */ Object f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar, k kVar2, d dVar, Object obj) {
            super(kVar2);
            this.f10271d = kVar;
            this.e = dVar;
            this.f = obj;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.e._state == this.f) {
                return null;
            }
            return j.i();
        }
    }

    public d(boolean z) {
        this._state = z ? MutexKt.g : MutexKt.h;
    }

    @Override // kotlinx.coroutines.sync.c
    @Nullable
    public Object a(@Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        return a(obj) ? Unit.INSTANCE : b(obj, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0088, code lost:
        r0 = r10.e();
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
        if (r0 != r1) goto L_0x0095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
        return r0;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object b(@org.jetbrains.annotations.Nullable java.lang.Object r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            r16 = this;
            r8 = r16
            r9 = r17
            kotlinx.coroutines.o r10 = new kotlinx.coroutines.o
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r18)
            r11 = 0
            r10.<init>(r0, r11)
            kotlinx.coroutines.sync.d$a r12 = new kotlinx.coroutines.sync.d$a
            r12.<init>(r9, r10)
        L_0x0013:
            java.lang.Object r3 = r8._state
            boolean r0 = r3 instanceof kotlinx.coroutines.sync.b
            if (r0 == 0) goto L_0x0051
            r0 = r3
            kotlinx.coroutines.sync.b r0 = (kotlinx.coroutines.sync.b) r0
            java.lang.Object r1 = r0.f10264a
            kotlinx.coroutines.internal.a0 r2 = kotlinx.coroutines.sync.MutexKt.n()
            if (r1 == r2) goto L_0x0031
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.sync.d.o0
            kotlinx.coroutines.sync.d$d r2 = new kotlinx.coroutines.sync.d$d
            java.lang.Object r0 = r0.f10264a
            r2.<init>(r0)
            r1.compareAndSet(r8, r3, r2)
            goto L_0x0013
        L_0x0031:
            if (r9 != 0) goto L_0x0038
            kotlinx.coroutines.sync.b r0 = kotlinx.coroutines.sync.MutexKt.i()
            goto L_0x003d
        L_0x0038:
            kotlinx.coroutines.sync.b r0 = new kotlinx.coroutines.sync.b
            r0.<init>(r9)
        L_0x003d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = kotlinx.coroutines.sync.d.o0
            boolean r0 = r1.compareAndSet(r8, r3, r0)
            if (r0 == 0) goto L_0x0013
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.Result.m22constructorimpl(r0)
            r10.resumeWith(r0)
            goto L_0x0088
        L_0x0051:
            boolean r0 = r3 instanceof kotlinx.coroutines.sync.d.C0382d
            if (r0 == 0) goto L_0x00b9
            r13 = r3
            kotlinx.coroutines.sync.d$d r13 = (kotlinx.coroutines.sync.d.C0382d) r13
            java.lang.Object r0 = r13.r0
            r14 = 1
            if (r0 == r9) goto L_0x005f
            r0 = 1
            goto L_0x0060
        L_0x005f:
            r0 = 0
        L_0x0060:
            if (r0 == 0) goto L_0x009e
            kotlinx.coroutines.sync.d$g r15 = new kotlinx.coroutines.sync.d$g
            r0 = r15
            r1 = r12
            r2 = r12
            r4 = r10
            r5 = r12
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
        L_0x0070:
            java.lang.Object r0 = r13.j()
            if (r0 == 0) goto L_0x0096
            kotlinx.coroutines.internal.k r0 = (kotlinx.coroutines.internal.k) r0
            int r0 = r0.a(r12, r13, r15)
            if (r0 == r14) goto L_0x0083
            r1 = 2
            if (r0 == r1) goto L_0x0082
            goto L_0x0070
        L_0x0082:
            r14 = 0
        L_0x0083:
            if (r14 == 0) goto L_0x0013
            kotlinx.coroutines.q.a(r10, r12)
        L_0x0088:
            java.lang.Object r0 = r10.e()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L_0x0095
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r18)
        L_0x0095:
            return r0
        L_0x0096:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        L_0x009e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Already locked by "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x00b9:
            boolean r0 = r3 instanceof kotlinx.coroutines.internal.s
            if (r0 == 0) goto L_0x00c4
            kotlinx.coroutines.internal.s r3 = (kotlinx.coroutines.internal.s) r3
            r3.a(r8)
            goto L_0x0013
        L_0x00c4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Illegal state "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.d.b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.sync.c
    @NotNull
    public kotlinx.coroutines.selects.e<Object, kotlinx.coroutines.sync.c> b() {
        return this;
    }

    public final boolean c() {
        Object obj = this._state;
        return (obj instanceof C0382d) && ((C0382d) obj).r();
    }

    @NotNull
    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.sync.b) {
                return "Mutex[" + ((kotlinx.coroutines.sync.b) obj).f10264a + ']';
            } else if (obj instanceof s) {
                ((s) obj).a(this);
            } else if (obj instanceof C0382d) {
                return "Mutex[" + ((C0382d) obj).r0 + ']';
            } else {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    private static final class e extends kotlinx.coroutines.internal.b {
        @JvmField
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final d f10265a;
        @JvmField
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final Object f10266b;

        /* compiled from: Mutex.kt */
        /* loaded from: classes2.dex */
        private final class a extends s {

            /* renamed from: a  reason: collision with root package name */
            private final kotlinx.coroutines.internal.d<?> f10267a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ e f10268b;

            public a(@NotNull e eVar, kotlinx.coroutines.internal.d<?> op) {
                Intrinsics.checkParameterIsNotNull(op, "op");
                this.f10268b = eVar;
                this.f10267a = op;
            }

            @Override // kotlinx.coroutines.internal.s
            @Nullable
            public Object a(@Nullable Object obj) {
                Object obj2 = this.f10267a.a() ? MutexKt.h : this.f10267a;
                if (obj != null) {
                    d.o0.compareAndSet((d) obj, this, obj2);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
        }

        public e(@NotNull d mutex, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            this.f10265a = mutex;
            this.f10266b = obj;
        }

        @Override // kotlinx.coroutines.internal.b
        @Nullable
        public Object a(@NotNull kotlinx.coroutines.internal.d<?> op) {
            kotlinx.coroutines.sync.b bVar;
            a0 a0Var;
            Intrinsics.checkParameterIsNotNull(op, "op");
            a aVar = new a(this, op);
            d dVar = this.f10265a;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.o0;
            bVar = MutexKt.h;
            if (atomicReferenceFieldUpdater.compareAndSet(dVar, bVar, aVar)) {
                return aVar.a(this.f10265a);
            }
            a0Var = MutexKt.f10257a;
            return a0Var;
        }

        @Override // kotlinx.coroutines.internal.b
        public void a(@NotNull kotlinx.coroutines.internal.d<?> op, @Nullable Object obj) {
            kotlinx.coroutines.sync.b bVar;
            Intrinsics.checkParameterIsNotNull(op, "op");
            if (obj != null) {
                bVar = MutexKt.h;
            } else {
                Object obj2 = this.f10266b;
                bVar = obj2 == null ? MutexKt.g : new kotlinx.coroutines.sync.b(obj2);
            }
            d.o0.compareAndSet(this.f10265a, op, bVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
        if (r3 == false) goto L_0x000a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
        r8.a(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
        return;
     */
    @Override // kotlinx.coroutines.selects.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <R> void a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.f<? super R> r8, @org.jetbrains.annotations.Nullable java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.sync.c, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.d.a(kotlinx.coroutines.selects.f, java.lang.Object, kotlin.jvm.functions.Function2):void");
    }

    @Override // kotlinx.coroutines.sync.c
    public boolean c(@NotNull Object owner) {
        Intrinsics.checkParameterIsNotNull(owner, "owner");
        Object obj = this._state;
        if (obj instanceof kotlinx.coroutines.sync.b) {
            if (((kotlinx.coroutines.sync.b) obj).f10264a != owner) {
                return false;
            }
        } else if (!(obj instanceof C0382d) || ((C0382d) obj).r0 != owner) {
            return false;
        }
        return true;
    }

    @Override // kotlinx.coroutines.sync.c
    public void b(@Nullable Object obj) {
        kotlinx.coroutines.sync.b bVar;
        a0 a0Var;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof kotlinx.coroutines.sync.b) {
                if (obj == null) {
                    Object obj3 = ((kotlinx.coroutines.sync.b) obj2).f10264a;
                    a0Var = MutexKt.f;
                    if (obj3 == a0Var) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    kotlinx.coroutines.sync.b bVar2 = (kotlinx.coroutines.sync.b) obj2;
                    if (bVar2.f10264a != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar2.f10264a + " but expected " + obj).toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o0;
                bVar = MutexKt.h;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                    return;
                }
            } else if (obj2 instanceof s) {
                ((s) obj2).a(this);
            } else if (obj2 instanceof C0382d) {
                if (obj != null) {
                    C0382d dVar = (C0382d) obj2;
                    if (dVar.r0 != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + dVar.r0 + " but expected " + obj).toString());
                    }
                }
                C0382d dVar2 = (C0382d) obj2;
                k q = dVar2.q();
                if (q == null) {
                    f fVar = new f(dVar2);
                    if (o0.compareAndSet(this, obj2, fVar) && fVar.a(this) == null) {
                        return;
                    }
                } else {
                    c cVar = (c) q;
                    Object r = cVar.r();
                    if (r != null) {
                        Object obj4 = cVar.r0;
                        if (obj4 == null) {
                            obj4 = MutexKt.e;
                        }
                        dVar2.r0 = obj4;
                        cVar.d(r);
                        return;
                    }
                }
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    @Override // kotlinx.coroutines.sync.c
    public boolean a() {
        a0 a0Var;
        while (true) {
            Object obj = this._state;
            if (obj instanceof kotlinx.coroutines.sync.b) {
                Object obj2 = ((kotlinx.coroutines.sync.b) obj).f10264a;
                a0Var = MutexKt.f;
                return obj2 != a0Var;
            } else if (obj instanceof C0382d) {
                return true;
            } else {
                if (obj instanceof s) {
                    ((s) obj).a(this);
                } else {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.c
    public boolean a(@Nullable Object obj) {
        a0 a0Var;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof kotlinx.coroutines.sync.b) {
                Object obj3 = ((kotlinx.coroutines.sync.b) obj2).f10264a;
                a0Var = MutexKt.f;
                if (obj3 != a0Var) {
                    return false;
                }
                if (o0.compareAndSet(this, obj2, obj == null ? MutexKt.g : new kotlinx.coroutines.sync.b(obj))) {
                    return true;
                }
            } else if (obj2 instanceof C0382d) {
                if (((C0382d) obj2).r0 == obj) {
                    z = false;
                }
                if (z) {
                    return false;
                }
                throw new IllegalStateException(("Already locked by " + obj).toString());
            } else if (obj2 instanceof s) {
                ((s) obj2).a(this);
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }
}
