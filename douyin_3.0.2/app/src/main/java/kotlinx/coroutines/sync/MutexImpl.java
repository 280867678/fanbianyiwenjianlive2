package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Mutex.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0002:\u0006$%&'()B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJT\u0010\u0015\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00032\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00028V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/selects/SelectClause2;", "", "", "locked", "<init>", "(Z)V", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.sync.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MutexImpl implements SelectClause2<Object, Mutex>, Mutex {

    /* renamed from: a */
    static final AtomicReferenceFieldUpdater f32718a = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    volatile Object _state;

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\t"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core", "kotlinx/coroutines/sync/MutexImpl$$special$$inlined$addLastIf$1", "kotlinx/coroutines/sync/MutexImpl$$special$$inlined$loop$lambda$1"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$g */
    /* loaded from: classes2.dex */
    public static final class C6378g extends LockFreeLinkedListNode.AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f32730a;

        /* renamed from: b */
        final /* synthetic */ Object f32731b;

        /* renamed from: c */
        final /* synthetic */ CancellableContinuation f32732c;

        /* renamed from: f */
        final /* synthetic */ C6371a f32733f;

        /* renamed from: g */
        final /* synthetic */ MutexImpl f32734g;

        /* renamed from: h */
        final /* synthetic */ Object f32735h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6378g(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, Object obj, CancellableContinuation nVar, C6371a aVar, MutexImpl dVar, Object obj2) {
            super(lVar2);
            this.f32730a = lVar;
            this.f32731b = obj;
            this.f32732c = nVar;
            this.f32733f = aVar;
            this.f32734g = dVar;
            this.f32735h = obj2;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f32734g._state == this.f32731b) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$h */
    /* loaded from: classes2.dex */
    public static final class C6379h extends LockFreeLinkedListNode.AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f32736a;

        /* renamed from: b */
        final /* synthetic */ MutexImpl f32737b;

        /* renamed from: c */
        final /* synthetic */ Object f32738c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6379h(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, MutexImpl dVar, Object obj) {
            super(lVar2);
            this.f32736a = lVar;
            this.f32737b = dVar;
            this.f32738c = obj;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f32737b._state == this.f32738c) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    public MutexImpl(boolean z) {
        this._state = z ? C6380e.f32745g : C6380e.f32746h;
    }

    /* renamed from: c */
    public final boolean m2039c() {
        Object obj = this._state;
        return (obj instanceof C6374d) && ((C6374d) obj).m2358c();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @Nullable
    /* renamed from: a */
    public Object mo2044a(@Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        return mo2045a(obj) ? Unit.INSTANCE : m2040b(obj, continuation);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @NotNull
    /* renamed from: b */
    public SelectClause2<Object, Mutex> mo2042b() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[LOOP_START] */
    @Override // kotlinx.coroutines.selects.SelectClause2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <R> void mo2043a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<? super R> r8, @org.jetbrains.annotations.Nullable java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.sync.Mutex, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.mo2043a(kotlinx.coroutines.selects.f, java.lang.Object, kotlin.jvm.functions.Function2):void");
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$e */
    /* loaded from: classes2.dex */
    private static final class C6375e extends AtomicDesc {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final MutexImpl f32725a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public final Object f32726b;

        public C6375e(@NotNull MutexImpl mutex, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            this.f32725a = mutex;
            this.f32726b = obj;
        }

        /* compiled from: Mutex.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.sync.d$e$a */
        /* loaded from: classes2.dex */
        private final class C6376a extends OpDescriptor {

            /* renamed from: a */
            final /* synthetic */ C6375e f32727a;

            /* renamed from: b */
            private final AtomicOp<?> f32728b;

            public C6376a(C6375e eVar, @NotNull AtomicOp<?> op) {
                Intrinsics.checkParameterIsNotNull(op, "op");
                this.f32727a = eVar;
                this.f32728b = op;
            }

            @Override // kotlinx.coroutines.internal.OpDescriptor
            @Nullable
            /* renamed from: c */
            public Object mo2032c(@Nullable Object obj) {
                Object obj2 = this.f32728b.m2381a() ? C6380e.f32746h : this.f32728b;
                if (obj != null) {
                    MutexImpl.f32718a.compareAndSet((MutexImpl) obj, this, obj2);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        @Nullable
        /* renamed from: a */
        public Object mo2034a(@NotNull AtomicOp<?> op) {
            Empty bVar;
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(op, "op");
            C6376a aVar = new C6376a(this, op);
            MutexImpl dVar = this.f32725a;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = MutexImpl.f32718a;
            bVar = C6380e.f32746h;
            if (atomicReferenceFieldUpdater.compareAndSet(dVar, bVar, aVar)) {
                return aVar.mo2032c(this.f32725a);
            }
            abVar = C6380e.f32739a;
            return abVar;
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        /* renamed from: a */
        public void mo2033a(@NotNull AtomicOp<?> op, @Nullable Object obj) {
            Empty bVar;
            Intrinsics.checkParameterIsNotNull(op, "op");
            if (obj != null) {
                bVar = C6380e.f32746h;
            } else {
                Object obj2 = this.f32726b;
                bVar = obj2 == null ? C6380e.f32745g : new Empty(obj2);
            }
            MutexImpl.f32718a.compareAndSet(this.f32725a, op, bVar);
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: b */
    public boolean mo2041b(@NotNull Object owner) {
        Intrinsics.checkParameterIsNotNull(owner, "owner");
        Object obj = this._state;
        return obj instanceof Empty ? ((Empty) obj).f32717a == owner : (obj instanceof C6374d) && ((C6374d) obj).f32724a == owner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$d */
    /* loaded from: classes2.dex */
    public static final class C6374d extends LockFreeLinkedListHead {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public Object f32724a;

        public C6374d(@NotNull Object owner) {
            Intrinsics.checkParameterIsNotNull(owner, "owner");
            this.f32724a = owner;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockedQueue[" + this.f32724a + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&J\u0006\u0010\t\u001a\u00020\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H&R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "owner", "", "(Ljava/lang/Object;)V", "completeResumeLockWaiter", "", "token", "dispose", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$c */
    /* loaded from: classes2.dex */
    private static abstract class AbstractC6373c extends LockFreeLinkedListNode implements DisposableHandle {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: d */
        public final Object f32723d;

        /* renamed from: a */
        public abstract void mo2036a(@NotNull Object obj);

        @Nullable
        /* renamed from: b */
        public abstract Object mo2035b();

        public AbstractC6373c(@Nullable Object obj) {
            this.f32723d = obj;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public final void mo2037a() {
            ap_();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockCont;", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$a */
    /* loaded from: classes2.dex */
    public static final class C6371a extends AbstractC6373c {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final CancellableContinuation<Unit> f32719a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6371a(@Nullable Object obj, @NotNull CancellableContinuation<? super Unit> cont) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f32719a = cont;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC6373c
        @Nullable
        /* renamed from: b */
        public Object mo2035b() {
            return CancellableContinuation.C6352a.m2242a(this.f32719a, Unit.INSTANCE, null, 2, null);
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC6373c
        /* renamed from: a */
        public void mo2036a(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.f32719a.mo2238a(token);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockCont[" + this.f32723d + ", " + this.f32719a + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BL\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\nø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R1\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/sync/Mutex;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$b */
    /* loaded from: classes2.dex */
    private static final class C6372b<R> extends AbstractC6373c {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final Mutex f32720a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final SelectInstance<R> f32721b;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final Function2<Mutex, Continuation<? super R>, Object> f32722c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6372b(@Nullable Object obj, @NotNull Mutex mutex, @NotNull SelectInstance<? super R> select, @NotNull Function2<? super Mutex, ? super Continuation<? super R>, ? extends Object> block) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f32720a = mutex;
            this.f32721b = select;
            this.f32722c = block;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC6373c
        @Nullable
        /* renamed from: b */
        public Object mo2035b() {
            Symbol abVar;
            if (!this.f32721b.mo2080a((Object) null)) {
                return null;
            }
            abVar = C6380e.f32742d;
            return abVar;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC6373c
        /* renamed from: a */
        public void mo2036a(@NotNull Object token) {
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (Debug.m3839a()) {
                abVar = C6380e.f32742d;
                if (!(token == abVar)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.f32722c, this.f32720a, this.f32721b.mo2081a());
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockSelect[" + this.f32723d + ", " + this.f32720a + ", " + this.f32721b + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m3936d2 = {"Lkotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "queue", "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$f */
    /* loaded from: classes2.dex */
    private static final class C6377f extends OpDescriptor {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final C6374d f32729a;

        public C6377f(@NotNull C6374d queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f32729a = queue;
        }

        @Override // kotlinx.coroutines.internal.OpDescriptor
        @Nullable
        /* renamed from: c */
        public Object mo2032c(@Nullable Object obj) {
            Symbol abVar;
            Object obj2 = this.f32729a.m2358c() ? C6380e.f32746h : this.f32729a;
            if (obj != null) {
                MutexImpl dVar = (MutexImpl) obj;
                MutexImpl.f32718a.compareAndSet(dVar, this, obj2);
                if (dVar._state != this.f32729a) {
                    return null;
                }
                abVar = C6380e.f32741c;
                return abVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: a */
    public boolean mo2046a() {
        Symbol abVar;
        while (true) {
            Object obj = this._state;
            if (obj instanceof Empty) {
                Object obj2 = ((Empty) obj).f32717a;
                abVar = C6380e.f32744f;
                return obj2 != abVar;
            } else if (obj instanceof C6374d) {
                return true;
            } else {
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2032c(this);
                } else {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: a */
    public boolean mo2045a(@Nullable Object obj) {
        Symbol abVar;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof Empty) {
                Object obj3 = ((Empty) obj2).f32717a;
                abVar = C6380e.f32744f;
                if (obj3 != abVar) {
                    return false;
                }
                if (f32718a.compareAndSet(this, obj2, obj == null ? C6380e.f32745g : new Empty(obj))) {
                    return true;
                }
            } else if (obj2 instanceof C6374d) {
                if (((C6374d) obj2).f32724a == obj) {
                    z = false;
                }
                if (z) {
                    return false;
                }
                throw new IllegalStateException(("Already locked by " + obj).toString());
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).mo2032c(this);
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
        r0 = r10.m2216g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
        if (r0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L_0x00a2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
        kotlin.coroutines.jvm.internal.DebugProbes.probeCoroutineSuspended(r19);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[LOOP_START] */
    @org.jetbrains.annotations.Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object m2040b(@org.jetbrains.annotations.Nullable java.lang.Object r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.m2040b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: c */
    public void mo2038c(@Nullable Object obj) {
        Empty bVar;
        Symbol abVar;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof Empty) {
                if (obj == null) {
                    Object obj3 = ((Empty) obj2).f32717a;
                    abVar = C6380e.f32744f;
                    if (obj3 == abVar) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    Empty bVar2 = (Empty) obj2;
                    if (bVar2.f32717a != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar2.f32717a + " but expected " + obj).toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32718a;
                bVar = C6380e.f32746h;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                    return;
                }
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).mo2032c(this);
            } else if (obj2 instanceof C6374d) {
                if (obj != null) {
                    C6374d dVar = (C6374d) obj2;
                    if (dVar.f32724a != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + dVar.f32724a + " but expected " + obj).toString());
                    }
                }
                C6374d dVar2 = (C6374d) obj2;
                LockFreeLinkedListNode m = dVar2.m2319m();
                if (m == null) {
                    C6377f fVar = new C6377f(dVar2);
                    if (f32718a.compareAndSet(this, obj2, fVar) && fVar.mo2032c(this) == null) {
                        return;
                    }
                } else {
                    AbstractC6373c cVar = (AbstractC6373c) m;
                    Object b = cVar.mo2035b();
                    if (b != null) {
                        Object obj4 = cVar.f32723d;
                        if (obj4 == null) {
                            obj4 = C6380e.f32743e;
                        }
                        dVar2.f32724a = obj4;
                        cVar.mo2036a(b);
                        return;
                    }
                }
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    @NotNull
    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof Empty) {
                return "Mutex[" + ((Empty) obj).f32717a + ']';
            } else if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).mo2032c(this);
            } else if (obj instanceof C6374d) {
                return "Mutex[" + ((C6374d) obj).f32724a + ']';
            } else {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
        }
    }
}
