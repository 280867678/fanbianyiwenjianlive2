package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeLinkedList.kt */
@InternalCoroutinesApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001:\u0004KLMNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\f\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\f\b\u0000\u0010\u001e*\u00060\u0000j\u0002`\u00042\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00040\"¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b'\u0010\bJ\u001b\u0010(\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0003J,\u0010,\u001a\u00020+2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0081\b¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u0001H\u0086\b¢\u0006\u0004\b1\u00102J.\u00103\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b5\u0010&J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J/\u0010>\u001a\u00020=2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010<\u001a\u00020+H\u0001¢\u0006\u0004\b>\u0010?J'\u0010C\u001a\u00020\u00062\n\u0010@\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0000¢\u0006\u0004\bA\u0010BR\u0013\u0010D\u001a\u00020\n8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u00100R\u0013\u0010\u0014\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bE\u00102R\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010&R\u0013\u0010@\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bH\u00102R\u0017\u0010J\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010&¨\u0006O"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lkotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "_prev", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", ExifInterface.d5, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "findHead", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "finishRemove", "helpDelete", "helpRemove", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "markPrev", "remove", "()Z", "removeFirstIfIsInstanceOf", "()Ljava/lang/Object;", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "Lkotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "getNext", "getNextNode", "nextNode", "getPrev", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "RemoveFirstDesc", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public class k {
    static final AtomicReferenceFieldUpdater o0 = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next");
    static final AtomicReferenceFieldUpdater p0 = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_prev");
    private static final AtomicReferenceFieldUpdater q0 = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_removedRef");
    volatile Object _next = this;
    volatile Object _prev = this;
    private volatile Object _removedRef = null;

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0014J \u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\"\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0014\u0010\u0017\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u0018H\u0014J \u0010\u0019\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$R\u001a\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "()V", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "originalNext", "getOriginalNext", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "", "affected", "finishOnSuccess", "next", "onPrepare", "prepare", "retry", "", "takeAffectedNode", "Lkotlinx/coroutines/internal/OpDescriptor;", "updatedNext", "PrepareOp", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static abstract class a extends kotlinx.coroutines.internal.b {

        /* compiled from: LockFreeLinkedList.kt */
        /* renamed from: kotlinx.coroutines.internal.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        private static final class C0379a extends s {
            @JvmField
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public final k f10176a;
            @JvmField
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            public final kotlinx.coroutines.internal.d<k> f10177b;
            @JvmField
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            public final a f10178c;

            /* JADX WARN: Multi-variable type inference failed */
            public C0379a(@NotNull k next, @NotNull kotlinx.coroutines.internal.d<? super k> op, @NotNull a desc) {
                Intrinsics.checkParameterIsNotNull(next, "next");
                Intrinsics.checkParameterIsNotNull(op, "op");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.f10176a = next;
                this.f10177b = op;
                this.f10178c = desc;
            }

            @Override // kotlinx.coroutines.internal.s
            @Nullable
            public Object a(@Nullable Object obj) {
                if (obj != null) {
                    k kVar = (k) obj;
                    Object b2 = this.f10178c.b(kVar, this.f10176a);
                    if (b2 != null) {
                        if (b2 == j.g()) {
                            if (k.o0.compareAndSet(kVar, this, this.f10176a.t())) {
                                kVar.l();
                            }
                        } else {
                            this.f10177b.c(b2);
                            k.o0.compareAndSet(kVar, this, this.f10176a);
                        }
                        return b2;
                    }
                    k.o0.compareAndSet(kVar, this, this.f10177b.a() ? this.f10176a : this.f10177b);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }

        @Nullable
        protected Object a(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return null;
        }

        @Nullable
        protected abstract k a();

        @NotNull
        protected k a(@NotNull s op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            k a2 = a();
            if (a2 == null) {
                Intrinsics.throwNpe();
            }
            return a2;
        }

        protected abstract void a(@NotNull k kVar, @NotNull k kVar2);

        protected boolean a(@NotNull k affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return false;
        }

        @Nullable
        protected abstract Object b(@NotNull k kVar, @NotNull k kVar2);

        @Nullable
        protected abstract k b();

        @NotNull
        protected abstract Object c(@NotNull k kVar, @NotNull k kVar2);

        @Override // kotlinx.coroutines.internal.b
        @Nullable
        public final Object a(@NotNull kotlinx.coroutines.internal.d<?> op) {
            Object a2;
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                k a3 = a((s) op);
                Object obj = a3._next;
                if (obj == op || op.a()) {
                    return null;
                }
                if (obj instanceof s) {
                    ((s) obj).a(a3);
                } else {
                    Object a4 = a(a3);
                    if (a4 != null) {
                        return a4;
                    }
                    if (a(a3, obj)) {
                        continue;
                    } else if (obj != null) {
                        C0379a aVar = new C0379a((k) obj, op, this);
                        if (k.o0.compareAndSet(a3, obj, aVar) && (a2 = aVar.a(a3)) != j.g()) {
                            return a2;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                }
            }
        }

        @Override // kotlinx.coroutines.internal.b
        public final void a(@NotNull kotlinx.coroutines.internal.d<?> op, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            boolean z = obj == null;
            k a2 = a();
            if (a2 != null) {
                k b2 = b();
                if (b2 != null) {
                    if (k.o0.compareAndSet(a2, op, z ? c(a2, b2) : b2) && z) {
                        a(a2, b2);
                    }
                } else if (s0.a() && !(!z)) {
                    throw new AssertionError();
                }
            } else if (s0.a() && !(!z)) {
                throw new AssertionError();
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static class b<T extends k> extends a {

        /* renamed from: c  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f10179c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_affectedNode");
        private volatile Object _affectedNode;
        @JvmField
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final k f10180a;
        @JvmField
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final T f10181b;

        public b(@NotNull k queue, @NotNull T node) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            Intrinsics.checkParameterIsNotNull(node, "node");
            this.f10180a = queue;
            this.f10181b = node;
            if (s0.a()) {
                Object obj = this.f10181b._next;
                T t = this.f10181b;
                if (!(obj == t && t._prev == this.f10181b)) {
                    throw new AssertionError();
                }
            }
            this._affectedNode = null;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @NotNull
        protected final k a(@NotNull s op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                Object obj = this.f10180a._prev;
                if (obj != null) {
                    k kVar = (k) obj;
                    Object obj2 = kVar._next;
                    k kVar2 = this.f10180a;
                    if (obj2 == kVar2 || obj2 == op) {
                        return kVar;
                    }
                    if (obj2 instanceof s) {
                        ((s) obj2).a(kVar);
                    } else {
                        k a2 = kVar2.a(kVar, op);
                        if (a2 != null) {
                            return a2;
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
            }
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected final k b() {
            return this.f10180a;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @NotNull
        protected Object c(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            T t = this.f10181b;
            k.p0.compareAndSet(t, t, affected);
            T t2 = this.f10181b;
            k.o0.compareAndSet(t2, t2, this.f10180a);
            return this.f10181b;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected Object b(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            f10179c.compareAndSet(this, null, affected);
            return null;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected final k a() {
            return (k) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.k.a
        protected boolean a(@NotNull k affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next != this.f10180a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.k.a
        public void a(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            this.f10181b.e(this.f10180a);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @PublishedApi
    /* loaded from: classes2.dex */
    public static abstract class c extends kotlinx.coroutines.internal.d<k> {
        @JvmField
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public k f10182b;
        @JvmField
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final k f10183c;

        public c(@NotNull k newNode) {
            Intrinsics.checkParameterIsNotNull(newNode, "newNode");
            this.f10183c = newNode;
        }

        public void a(@NotNull k affected, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            boolean z = obj == null;
            k kVar = z ? this.f10183c : this.f10182b;
            if (kVar != null && k.o0.compareAndSet(affected, this, kVar) && z) {
                k kVar2 = this.f10183c;
                k kVar3 = this.f10182b;
                if (kVar3 == null) {
                    Intrinsics.throwNpe();
                }
                kVar2.e(kVar3);
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static class d<T> extends a {

        /* renamed from: b  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f10184b = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_affectedNode");

        /* renamed from: c  reason: collision with root package name */
        private static final AtomicReferenceFieldUpdater f10185c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_originalNext");
        private volatile Object _affectedNode = null;
        private volatile Object _originalNext = null;
        @JvmField
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final k f10186a;

        public d(@NotNull k queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f10186a = queue;
        }

        public static /* synthetic */ void d() {
        }

        @Override // kotlinx.coroutines.internal.k.a
        @NotNull
        protected final k a(@NotNull s op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            Object h = this.f10186a.h();
            if (h != null) {
                return (k) h;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }

        protected boolean a(T t) {
            return true;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected final k b() {
            return (k) this._originalNext;
        }

        public final T c() {
            T t = (T) a();
            if (t == null) {
                Intrinsics.throwNpe();
            }
            return t;
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected final k a() {
            return (k) this._affectedNode;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected final Object b(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (s0.a() && !(!(affected instanceof i))) {
                throw new AssertionError();
            } else if (!a((d<T>) affected)) {
                return j.g();
            } else {
                f10184b.compareAndSet(this, null, affected);
                f10185c.compareAndSet(this, null, next);
                return null;
            }
        }

        @Override // kotlinx.coroutines.internal.k.a
        @NotNull
        protected final Object c(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next.t();
        }

        @Override // kotlinx.coroutines.internal.k.a
        @Nullable
        protected Object a(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected == this.f10186a) {
                return j.j();
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.k.a
        protected final boolean a(@NotNull k affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (!(next instanceof u)) {
                return false;
            }
            affected.l();
            return true;
        }

        @Override // kotlinx.coroutines.internal.k.a
        protected final void a(@NotNull k affected, @NotNull k next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            affected.f(next);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes2.dex */
    public static final class e extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function0 f10187d;
        final /* synthetic */ k e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Function0 function0, k kVar, k kVar2) {
            super(kVar2);
            this.f10187d = function0;
            this.e = kVar;
        }

        @Nullable
        /* renamed from: a */
        public Object b(@NotNull k affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (((Boolean) this.f10187d.invoke()).booleanValue()) {
                return null;
            }
            return j.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(k kVar) {
        Object obj;
        do {
            obj = kVar._prev;
            if ((obj instanceof u) || h() != kVar) {
                return;
            }
        } while (!p0.compareAndSet(kVar, obj, this));
        if (!(h() instanceof u)) {
            return;
        }
        if (obj != null) {
            kVar.a((k) obj, (s) null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(k kVar) {
        l();
        kVar.a(j.a(this._prev), (s) null);
    }

    private final k r() {
        k kVar = this;
        while (!(kVar instanceof i)) {
            kVar = kVar.i();
            if (s0.a()) {
                if (!(kVar != this)) {
                    throw new AssertionError();
                }
            }
        }
        return kVar;
    }

    private final k s() {
        Object obj;
        k kVar;
        do {
            obj = this._prev;
            if (obj instanceof u) {
                return ((u) obj).f10202a;
            }
            if (obj == this) {
                kVar = r();
            } else if (obj != null) {
                kVar = (k) obj;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!p0.compareAndSet(this, obj, kVar.t()));
        return (k) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u t() {
        u uVar = (u) this._removedRef;
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(this);
        q0.lazySet(this, uVar2);
        return uVar2;
    }

    @PublishedApi
    @NotNull
    public final c b(@NotNull k node, @NotNull Function0<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        return new e(condition, node, node);
    }

    @NotNull
    public final d<k> g() {
        return new d<>(this);
    }

    @NotNull
    public final Object h() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof s)) {
                return obj;
            }
            ((s) obj).a(this);
        }
    }

    @NotNull
    public final k i() {
        return j.a(h());
    }

    @NotNull
    public final Object j() {
        while (true) {
            Object obj = this._prev;
            if (obj instanceof u) {
                return obj;
            }
            if (obj != null) {
                k kVar = (k) obj;
                if (kVar.h() == this) {
                    return obj;
                }
                a(kVar, (s) null);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    @NotNull
    public final k k() {
        return j.a(j());
    }

    @PublishedApi
    public final void l() {
        Object h;
        k s = s();
        Object obj = this._next;
        if (obj != null) {
            k kVar = ((u) obj).f10202a;
            k kVar2 = null;
            while (true) {
                while (true) {
                    Object h2 = kVar.h();
                    if (h2 instanceof u) {
                        kVar.s();
                        kVar = ((u) h2).f10202a;
                    } else {
                        h = s.h();
                        if (h instanceof u) {
                            if (kVar2 != null) {
                                break;
                            }
                            s = j.a(s._prev);
                        } else if (h != this) {
                            if (h != null) {
                                k kVar3 = (k) h;
                                if (kVar3 != kVar) {
                                    kVar2 = s;
                                    s = kVar3;
                                } else {
                                    return;
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                            }
                        } else if (o0.compareAndSet(s, this, kVar)) {
                            return;
                        }
                    }
                }
                s.s();
                o0.compareAndSet(kVar2, s, ((u) h).f10202a);
                s = kVar2;
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Removed");
        }
    }

    public final void m() {
        Object h = h();
        if (!(h instanceof u)) {
            h = null;
        }
        u uVar = (u) h;
        if (uVar != null) {
            f(uVar.f10202a);
            return;
        }
        throw new IllegalStateException("Must be invoked on a removed node".toString());
    }

    public final boolean n() {
        return h() instanceof u;
    }

    public boolean o() {
        Object h;
        k kVar;
        do {
            h = h();
            if ((h instanceof u) || h == this) {
                return false;
            }
            if (h != null) {
                kVar = (k) h;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!o0.compareAndSet(this, h, kVar.t()));
        f(kVar);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlinx.coroutines.internal.k] */
    /* JADX WARN: Unknown variable types count: 1 */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ <T> T p() {
        /*
            r4 = this;
        L_0x0000:
            java.lang.Object r0 = r4.h()
            if (r0 == 0) goto L_0x0022
            kotlinx.coroutines.internal.k r0 = (kotlinx.coroutines.internal.k) r0
            r1 = 0
            if (r0 != r4) goto L_0x000c
            return r1
        L_0x000c:
            r2 = 3
            java.lang.String r3 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r3)
            boolean r2 = r0 instanceof java.lang.Object
            if (r2 != 0) goto L_0x0017
            return r1
        L_0x0017:
            boolean r1 = r0.o()
            if (r1 == 0) goto L_0x001e
            return r0
        L_0x001e:
            r0.l()
            goto L_0x0000
        L_0x0022:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.k.p():java.lang.Object");
    }

    @Nullable
    public final k q() {
        while (true) {
            Object h = h();
            if (h != null) {
                k kVar = (k) h;
                if (kVar == this) {
                    return null;
                }
                if (kVar.o()) {
                    return kVar;
                }
                kVar.l();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }

    public final void a(@NotNull k node) {
        Object j;
        Intrinsics.checkParameterIsNotNull(node, "node");
        do {
            j = j();
            if (j == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!((k) j).a(node, this));
    }

    public final boolean b(@NotNull k node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        p0.lazySet(node, this);
        o0.lazySet(node, this);
        while (h() == this) {
            if (o0.compareAndSet(this, this, node)) {
                node.e(this);
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final <T extends k> b<T> c(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        return new b<>(this, node);
    }

    public final boolean a(@NotNull k node, @NotNull Function1<? super k, Boolean> predicate) {
        k kVar;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        do {
            Object j = j();
            if (j != null) {
                kVar = (k) j;
                if (!predicate.invoke(kVar).booleanValue()) {
                    return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!kVar.a(node, this));
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object, kotlinx.coroutines.internal.k] */
    @Nullable
    public final /* synthetic */ <T> T b(@NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        while (true) {
            Object h = h();
            if (h != null) {
                k kVar = (k) h;
                if (kVar == this) {
                    return null;
                }
                Intrinsics.reifiedOperationMarker(3, ExifInterface.d5);
                if (!(kVar instanceof Object)) {
                    return null;
                }
                if (predicate.invoke(kVar).booleanValue() || kVar.o()) {
                    return kVar;
                }
                kVar.l();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    @PublishedApi
    public final boolean a(@NotNull k node, @NotNull k next) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        p0.lazySet(node, this);
        o0.lazySet(node, next);
        if (!o0.compareAndSet(this, next, node)) {
            return false;
        }
        node.e(next);
        return true;
    }

    @PublishedApi
    public final int a(@NotNull k node, @NotNull k next, @NotNull c condAdd) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        Intrinsics.checkParameterIsNotNull(condAdd, "condAdd");
        p0.lazySet(node, this);
        o0.lazySet(node, next);
        condAdd.f10182b = next;
        if (!o0.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return condAdd.a(this) == null ? 1 : 2;
    }

    public final void b(@NotNull k prev, @NotNull k next) {
        Intrinsics.checkParameterIsNotNull(prev, "prev");
        Intrinsics.checkParameterIsNotNull(next, "next");
        boolean z = true;
        if (s0.a()) {
            if (!(prev == this._prev)) {
                throw new AssertionError();
            }
        }
        if (s0.a()) {
            if (next != this._next) {
                z = false;
            }
            if (!z) {
                throw new AssertionError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k a(k kVar, s sVar) {
        Object obj;
        while (true) {
            k kVar2 = null;
            while (true) {
                obj = kVar._next;
                if (obj == sVar) {
                    return kVar;
                }
                if (obj instanceof s) {
                    ((s) obj).a(kVar);
                } else if (!(obj instanceof u)) {
                    Object obj2 = this._prev;
                    if (obj2 instanceof u) {
                        return null;
                    }
                    if (obj != this) {
                        if (obj != null) {
                            kVar2 = kVar;
                            kVar = (k) obj;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                        }
                    } else if (obj2 == kVar) {
                        return null;
                    } else {
                        if (p0.compareAndSet(this, obj2, kVar) && !(kVar._prev instanceof u)) {
                            return null;
                        }
                    }
                } else if (kVar2 != null) {
                    break;
                } else {
                    kVar = j.a(kVar._prev);
                }
            }
            kVar.s();
            o0.compareAndSet(kVar2, kVar, ((u) obj).f10202a);
            kVar = kVar2;
        }
    }

    public final boolean a(@NotNull k node, @NotNull Function0<Boolean> condition) {
        int a2;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        e eVar = new e(condition, node, node);
        do {
            Object j = j();
            if (j != null) {
                a2 = ((k) j).a(node, this, (c) eVar);
                if (a2 == 1) {
                    return true;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (a2 != 2);
        return false;
    }

    public final boolean a(@NotNull k node, @NotNull Function1<? super k, Boolean> predicate, @NotNull Function0<Boolean> condition) {
        int a2;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        e eVar = new e(condition, node, node);
        do {
            Object j = j();
            if (j != null) {
                k kVar = (k) j;
                if (!predicate.invoke(kVar).booleanValue()) {
                    return false;
                }
                a2 = kVar.a(node, this, (c) eVar);
                if (a2 == 1) {
                    return true;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (a2 != 2);
        return false;
    }
}
