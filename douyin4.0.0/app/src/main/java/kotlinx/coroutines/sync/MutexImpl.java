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
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.CancellableContinuation;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0002:\u0006$%&'()B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJT\u0010\u0015\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00032\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00028V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/selects/SelectClause2;", "", "", "locked", "<init>", "(Z)V", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.sync.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MutexImpl implements SelectClause2<Object, Mutex>, Mutex {

    /* renamed from: a */
    static final AtomicReferenceFieldUpdater f36236a = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    volatile Object _state;

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\t"}, m3940d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core", "kotlinx/coroutines/sync/MutexImpl$$special$$inlined$addLastIf$1", "kotlinx/coroutines/sync/MutexImpl$$special$$inlined$loop$lambda$1"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$g */
    /* loaded from: classes2.dex */
    public static final class C7446g extends LockFreeLinkedListNode.AbstractC7414c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f36248a;

        /* renamed from: b */
        final /* synthetic */ Object f36249b;

        /* renamed from: c */
        final /* synthetic */ CancellableContinuation f36250c;

        /* renamed from: f */
        final /* synthetic */ C7439a f36251f;

        /* renamed from: g */
        final /* synthetic */ MutexImpl f36252g;

        /* renamed from: h */
        final /* synthetic */ Object f36253h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7446g(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, Object obj, CancellableContinuation nVar, C7439a aVar, MutexImpl dVar, Object obj2) {
            super(lVar2);
            this.f36248a = lVar;
            this.f36249b = obj;
            this.f36250c = nVar;
            this.f36251f = aVar;
            this.f36252g = dVar;
            this.f36253h = obj2;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2029a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f36252g._state == this.f36249b) {
                return null;
            }
            return LockFreeLinkedList.m2350e();
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$h */
    /* loaded from: classes2.dex */
    public static final class C7447h extends LockFreeLinkedListNode.AbstractC7414c {

        /* renamed from: a */
        final /* synthetic */ LockFreeLinkedListNode f36254a;

        /* renamed from: b */
        final /* synthetic */ MutexImpl f36255b;

        /* renamed from: c */
        final /* synthetic */ Object f36256c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7447h(LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2, MutexImpl dVar, Object obj) {
            super(lVar2);
            this.f36254a = lVar;
            this.f36255b = dVar;
            this.f36256c = obj;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2029a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (this.f36255b._state == this.f36256c) {
                return null;
            }
            return LockFreeLinkedList.m2350e();
        }
    }

    public MutexImpl(boolean z) {
        this._state = z ? C7448e.f36263g : C7448e.f36264h;
    }

    /* renamed from: c */
    public final boolean m2038c() {
        Object obj = this._state;
        return (obj instanceof C7442d) && ((C7442d) obj).m2357c();
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @Nullable
    /* renamed from: a */
    public Object mo2043a(@Nullable Object obj, @NotNull Continuation<? super Unit> continuation) {
        return mo2044a(obj) ? Unit.INSTANCE : m2039b(obj, continuation);
    }

    @Override // kotlinx.coroutines.sync.Mutex
    @NotNull
    /* renamed from: b */
    public SelectClause2<Object, Mutex> mo2041b() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[LOOP_START] */
    @Override // kotlinx.coroutines.selects.SelectClause2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <R> void mo2042a(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<? super R> r8, @org.jetbrains.annotations.Nullable java.lang.Object r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.sync.Mutex, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.mo2042a(kotlinx.coroutines.selects.f, java.lang.Object, kotlin.jvm.functions.Function2):void");
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$e */
    /* loaded from: classes2.dex */
    private static final class C7443e extends AtomicDesc {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final MutexImpl f36243a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public final Object f36244b;

        public C7443e(@NotNull MutexImpl mutex, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            this.f36243a = mutex;
            this.f36244b = obj;
        }

        /* compiled from: Mutex.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.sync.d$e$a */
        /* loaded from: classes2.dex */
        private final class C7444a extends OpDescriptor {

            /* renamed from: a */
            final /* synthetic */ C7443e f36245a;

            /* renamed from: b */
            private final AtomicOp<?> f36246b;

            public C7444a(C7443e eVar, @NotNull AtomicOp<?> op) {
                Intrinsics.checkParameterIsNotNull(op, "op");
                this.f36245a = eVar;
                this.f36246b = op;
            }

            @Override // kotlinx.coroutines.internal.OpDescriptor
            @Nullable
            /* renamed from: c */
            public Object mo2031c(@Nullable Object obj) {
                Object obj2 = this.f36246b.m2380a() ? C7448e.f36264h : this.f36246b;
                if (obj != null) {
                    MutexImpl.f36236a.compareAndSet((MutexImpl) obj, this, obj2);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        @Nullable
        /* renamed from: a */
        public Object mo2033a(@NotNull AtomicOp<?> op) {
            Empty bVar;
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(op, "op");
            C7444a aVar = new C7444a(this, op);
            MutexImpl dVar = this.f36243a;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = MutexImpl.f36236a;
            bVar = C7448e.f36264h;
            if (atomicReferenceFieldUpdater.compareAndSet(dVar, bVar, aVar)) {
                return aVar.mo2031c(this.f36243a);
            }
            abVar = C7448e.f36257a;
            return abVar;
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        /* renamed from: a */
        public void mo2032a(@NotNull AtomicOp<?> op, @Nullable Object obj) {
            Empty bVar;
            Intrinsics.checkParameterIsNotNull(op, "op");
            if (obj != null) {
                bVar = C7448e.f36264h;
            } else {
                Object obj2 = this.f36244b;
                bVar = obj2 == null ? C7448e.f36263g : new Empty(obj2);
            }
            MutexImpl.f36236a.compareAndSet(this.f36243a, op, bVar);
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: b */
    public boolean mo2040b(@NotNull Object owner) {
        Intrinsics.checkParameterIsNotNull(owner, "owner");
        Object obj = this._state;
        return obj instanceof Empty ? ((Empty) obj).f36235a == owner : (obj instanceof C7442d) && ((C7442d) obj).f36242a == owner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$d */
    /* loaded from: classes2.dex */
    public static final class C7442d extends LockFreeLinkedListHead {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public Object f36242a;

        public C7442d(@NotNull Object owner) {
            Intrinsics.checkParameterIsNotNull(owner, "owner");
            this.f36242a = owner;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockedQueue[" + this.f36242a + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&J\u0006\u0010\t\u001a\u00020\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H&R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "owner", "", "(Ljava/lang/Object;)V", "completeResumeLockWaiter", "", "token", "dispose", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$c */
    /* loaded from: classes2.dex */
    private static abstract class AbstractC7441c extends LockFreeLinkedListNode implements DisposableHandle {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: d */
        public final Object f36241d;

        /* renamed from: a */
        public abstract void mo2035a(@NotNull Object obj);

        @Nullable
        /* renamed from: b */
        public abstract Object mo2034b();

        public AbstractC7441c(@Nullable Object obj) {
            this.f36241d = obj;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        /* renamed from: a */
        public final void mo2036a() {
            ar_();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockCont;", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$a */
    /* loaded from: classes2.dex */
    public static final class C7439a extends AbstractC7441c {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final CancellableContinuation<Unit> f36237a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C7439a(@Nullable Object obj, @NotNull CancellableContinuation<? super Unit> cont) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            this.f36237a = cont;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC7441c
        @Nullable
        /* renamed from: b */
        public Object mo2034b() {
            return CancellableContinuation.C7420a.m2241a(this.f36237a, Unit.INSTANCE, null, 2, null);
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC7441c
        /* renamed from: a */
        public void mo2035a(@NotNull Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.f36237a.mo2237a(token);
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockCont[" + this.f36241d + ", " + this.f36237a + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BL\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\nø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R1\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/sync/Mutex;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$b */
    /* loaded from: classes2.dex */
    private static final class C7440b<R> extends AbstractC7441c {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final Mutex f36238a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final SelectInstance<R> f36239b;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final Function2<Mutex, Continuation<? super R>, Object> f36240c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C7440b(@Nullable Object obj, @NotNull Mutex mutex, @NotNull SelectInstance<? super R> select, @NotNull Function2<? super Mutex, ? super Continuation<? super R>, ? extends Object> block) {
            super(obj);
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            this.f36238a = mutex;
            this.f36239b = select;
            this.f36240c = block;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC7441c
        @Nullable
        /* renamed from: b */
        public Object mo2034b() {
            Symbol abVar;
            if (!this.f36239b.mo2079a((Object) null)) {
                return null;
            }
            abVar = C7448e.f36260d;
            return abVar;
        }

        @Override // kotlinx.coroutines.sync.MutexImpl.AbstractC7441c
        /* renamed from: a */
        public void mo2035a(@NotNull Object token) {
            Symbol abVar;
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (C7025as.m3837a()) {
                abVar = C7448e.f36260d;
                if (!(token == abVar)) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine(this.f36240c, this.f36238a, this.f36239b.mo2080a());
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
        @NotNull
        public String toString() {
            return "LockSelect[" + this.f36241d + ", " + this.f36238a + ", " + this.f36239b + ']';
        }
    }

    /* compiled from: Mutex.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m3940d2 = {"Lkotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "queue", "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.sync.d$f */
    /* loaded from: classes2.dex */
    private static final class C7445f extends OpDescriptor {
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final C7442d f36247a;

        public C7445f(@NotNull C7442d queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f36247a = queue;
        }

        @Override // kotlinx.coroutines.internal.OpDescriptor
        @Nullable
        /* renamed from: c */
        public Object mo2031c(@Nullable Object obj) {
            Symbol abVar;
            Object obj2 = this.f36247a.m2357c() ? C7448e.f36264h : this.f36247a;
            if (obj != null) {
                MutexImpl dVar = (MutexImpl) obj;
                MutexImpl.f36236a.compareAndSet(dVar, this, obj2);
                if (dVar._state != this.f36247a) {
                    return null;
                }
                abVar = C7448e.f36259c;
                return abVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: a */
    public boolean mo2045a() {
        Symbol abVar;
        while (true) {
            Object obj = this._state;
            if (obj instanceof Empty) {
                Object obj2 = ((Empty) obj).f36235a;
                abVar = C7448e.f36262f;
                return obj2 != abVar;
            } else if (obj instanceof C7442d) {
                return true;
            } else {
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2031c(this);
                } else {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: a */
    public boolean mo2044a(@Nullable Object obj) {
        Symbol abVar;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof Empty) {
                Object obj3 = ((Empty) obj2).f36235a;
                abVar = C7448e.f36262f;
                if (obj3 != abVar) {
                    return false;
                }
                if (f36236a.compareAndSet(this, obj2, obj == null ? C7448e.f36263g : new Empty(obj))) {
                    return true;
                }
            } else if (obj2 instanceof C7442d) {
                if (((C7442d) obj2).f36242a == obj) {
                    z = false;
                }
                if (z) {
                    return false;
                }
                throw new IllegalStateException(("Already locked by " + obj).toString());
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).mo2031c(this);
            } else {
                throw new IllegalStateException(("Illegal state " + obj2).toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0095, code lost:
        r0 = r10.m2215g();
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
    final /* synthetic */ java.lang.Object m2039b(@org.jetbrains.annotations.Nullable java.lang.Object r18, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexImpl.m2039b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.sync.Mutex
    /* renamed from: c */
    public void mo2037c(@Nullable Object obj) {
        Empty bVar;
        Symbol abVar;
        while (true) {
            Object obj2 = this._state;
            boolean z = true;
            if (obj2 instanceof Empty) {
                if (obj == null) {
                    Object obj3 = ((Empty) obj2).f36235a;
                    abVar = C7448e.f36262f;
                    if (obj3 == abVar) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    Empty bVar2 = (Empty) obj2;
                    if (bVar2.f36235a != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar2.f36235a + " but expected " + obj).toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36236a;
                bVar = C7448e.f36264h;
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                    return;
                }
            } else if (obj2 instanceof OpDescriptor) {
                ((OpDescriptor) obj2).mo2031c(this);
            } else if (obj2 instanceof C7442d) {
                if (obj != null) {
                    C7442d dVar = (C7442d) obj2;
                    if (dVar.f36242a != obj) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalStateException(("Mutex is locked by " + dVar.f36242a + " but expected " + obj).toString());
                    }
                }
                C7442d dVar2 = (C7442d) obj2;
                LockFreeLinkedListNode m = dVar2.m2318m();
                if (m == null) {
                    C7445f fVar = new C7445f(dVar2);
                    if (f36236a.compareAndSet(this, obj2, fVar) && fVar.mo2031c(this) == null) {
                        return;
                    }
                } else {
                    AbstractC7441c cVar = (AbstractC7441c) m;
                    Object b = cVar.mo2034b();
                    if (b != null) {
                        Object obj4 = cVar.f36241d;
                        if (obj4 == null) {
                            obj4 = C7448e.f36261e;
                        }
                        dVar2.f36242a = obj4;
                        cVar.mo2035a(b);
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
                return "Mutex[" + ((Empty) obj).f36235a + ']';
            } else if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).mo2031c(this);
            } else if (obj instanceof C7442d) {
                return "Mutex[" + ((C7442d) obj).f36242a + ']';
            } else {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
        }
    }
}
