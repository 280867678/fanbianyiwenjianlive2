package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1496j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.TypeCastException;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Debug;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeLinkedList.kt */
@InternalCoroutinesApi
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001:\u0004KLMNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\f\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\f\b\u0000\u0010\u001e*\u00060\u0000j\u0002`\u00042\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00040\"¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b'\u0010\bJ\u001b\u0010(\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0003J,\u0010,\u001a\u00020+2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0081\b¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u0001H\u0086\b¢\u0006\u0004\b1\u00102J.\u00103\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b5\u0010&J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J/\u0010>\u001a\u00020=2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010<\u001a\u00020+H\u0001¢\u0006\u0004\b>\u0010?J'\u0010C\u001a\u00020\u00062\n\u0010@\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0000¢\u0006\u0004\bA\u0010BR\u0013\u0010D\u001a\u00020\n8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u00100R\u0013\u0010\u0014\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bE\u00102R\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010&R\u0013\u0010@\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bH\u00102R\u0017\u0010J\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010&¨\u0006O"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lkotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "_prev", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", ExifInterface.f4753er, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "findHead", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "finishRemove", "helpDelete", "helpRemove", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "markPrev", "remove", "()Z", "removeFirstIfIsInstanceOf", "()Ljava/lang/Object;", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "Lkotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "getNext", "getNextNode", "nextNode", "getPrev", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "RemoveFirstDesc", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class LockFreeLinkedListNode {
    volatile Object _next = this;
    volatile Object _prev = this;
    private volatile Object _removedRef = null;

    /* renamed from: e */
    static final AtomicReferenceFieldUpdater f32560e = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* renamed from: f */
    static final AtomicReferenceFieldUpdater f32561f = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f32559a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final Removed m2333c() {
        Removed vVar = (Removed) this._removedRef;
        if (vVar != null) {
            return vVar;
        }
        Removed vVar2 = new Removed(this);
        f32559a.lazySet(this, vVar2);
        return vVar2;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    @PublishedApi
    /* renamed from: kotlinx.coroutines.internal.l$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6346c extends AtomicOp<LockFreeLinkedListNode> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: d */
        public LockFreeLinkedListNode f32568d;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: e */
        public final LockFreeLinkedListNode f32569e;

        public AbstractC6346c(@NotNull LockFreeLinkedListNode newNode) {
            Intrinsics.checkParameterIsNotNull(newNode, "newNode");
            this.f32569e = newNode;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo2085a(@NotNull LockFreeLinkedListNode affected, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            boolean z = obj == null;
            LockFreeLinkedListNode lVar = z ? this.f32569e : this.f32568d;
            if (lVar != null && LockFreeLinkedListNode.f32560e.compareAndSet(affected, this, lVar) && z) {
                LockFreeLinkedListNode lVar2 = this.f32569e;
                LockFreeLinkedListNode lVar3 = this.f32568d;
                if (lVar3 == null) {
                    Intrinsics.throwNpe();
                }
                lVar2.m2328e(lVar3);
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007"}, m3936d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$e */
    /* loaded from: classes2.dex */
    public static final class C6348e extends AbstractC6346c {

        /* renamed from: a */
        final /* synthetic */ Functions f32573a;

        /* renamed from: b */
        final /* synthetic */ LockFreeLinkedListNode f32574b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6348e(Functions function0, LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2) {
            super(lVar2);
            this.f32573a = function0;
            this.f32574b = lVar;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2030a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (((Boolean) this.f32573a.invoke()).booleanValue()) {
                return null;
            }
            return LockFreeLinkedList.m2351e();
        }
    }

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public final AbstractC6346c m2344a(@NotNull LockFreeLinkedListNode node, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        return new C6348e(condition, node, node);
    }

    /* renamed from: g */
    public final boolean m2325g() {
        return m2324h() instanceof Removed;
    }

    @NotNull
    /* renamed from: i */
    public final LockFreeLinkedListNode m2323i() {
        return LockFreeLinkedList.m2355a(m2324h());
    }

    @NotNull
    /* renamed from: k */
    public final LockFreeLinkedListNode m2321k() {
        return LockFreeLinkedList.m2355a(m2322j());
    }

    /* renamed from: a */
    public final boolean m2345a(@NotNull LockFreeLinkedListNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        f32561f.lazySet(node, this);
        f32560e.lazySet(node, this);
        while (m2324h() == this) {
            if (f32560e.compareAndSet(this, this, node)) {
                node.m2328e(this);
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m2336b(@NotNull LockFreeLinkedListNode node) {
        Object j;
        Intrinsics.checkParameterIsNotNull(node, "node");
        do {
            j = m2322j();
            if (j == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!((LockFreeLinkedListNode) j).m2341a(node, this));
    }

    @NotNull
    /* renamed from: c */
    public final <T extends LockFreeLinkedListNode> C6345b<T> m2332c(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        return new C6345b<>(this, node);
    }

    /* renamed from: a */
    public final boolean m2343a(@NotNull LockFreeLinkedListNode node, @NotNull Function1<? super LockFreeLinkedListNode, Boolean> predicate) {
        LockFreeLinkedListNode lVar;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        do {
            Object j = m2322j();
            if (j != null) {
                lVar = (LockFreeLinkedListNode) j;
                if (!predicate.invoke(lVar).booleanValue()) {
                    return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!lVar.m2341a(node, this));
        return true;
    }

    @PublishedApi
    /* renamed from: a */
    public final boolean m2341a(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        f32561f.lazySet(node, this);
        f32560e.lazySet(node, next);
        if (!f32560e.compareAndSet(this, next, node)) {
            return false;
        }
        node.m2328e(next);
        return true;
    }

    @PublishedApi
    /* renamed from: a */
    public final int m2340a(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next, @NotNull AbstractC6346c condAdd) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        Intrinsics.checkParameterIsNotNull(condAdd, "condAdd");
        f32561f.lazySet(node, this);
        f32560e.lazySet(node, next);
        condAdd.f32568d = next;
        if (!f32560e.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return condAdd.mo2032c(this) == null ? 1 : 2;
    }

    public boolean ap_() {
        Object h;
        LockFreeLinkedListNode lVar;
        do {
            h = m2324h();
            if ((h instanceof Removed) || h == this) {
                return false;
            }
            if (h != null) {
                lVar = (LockFreeLinkedListNode) h;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!f32560e.compareAndSet(this, h, lVar.m2333c()));
        m2326f(lVar);
        return true;
    }

    /* renamed from: l */
    public final void m2320l() {
        Object h = m2324h();
        if (!(h instanceof Removed)) {
            h = null;
        }
        Removed vVar = (Removed) h;
        if (vVar != null) {
            m2326f(vVar.f32607a);
            return;
        }
        throw new IllegalStateException("Must be invoked on a removed node".toString());
    }

    @Nullable
    /* renamed from: m */
    public final LockFreeLinkedListNode m2319m() {
        while (true) {
            Object h = m2324h();
            if (h != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h;
                if (lVar == this) {
                    return null;
                }
                if (lVar.ap_()) {
                    return lVar;
                }
                lVar.m2316p();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    @NotNull
    /* renamed from: n */
    public final C6347d<LockFreeLinkedListNode> m2318n() {
        return new C6347d<>(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlinx.coroutines.internal.l] */
    /* JADX WARN: Unknown variable types count: 1 */
    @org.jetbrains.annotations.Nullable
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ <T> T m2317o() {
        /*
            r4 = this;
        L_0x0000:
            java.lang.Object r0 = r4.m2324h()
            if (r0 == 0) goto L_0x0025
            kotlinx.coroutines.internal.l r0 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r0
            r1 = r4
            kotlinx.coroutines.internal.l r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r2 = 0
            if (r0 != r1) goto L_0x000f
            return r2
        L_0x000f:
            r1 = 3
            java.lang.String r3 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r1, r3)
            boolean r1 = r0 instanceof java.lang.Object
            if (r1 != 0) goto L_0x001a
            return r2
        L_0x001a:
            boolean r1 = r0.ap_()
            if (r1 == 0) goto L_0x0021
            return r0
        L_0x0021:
            r0.m2316p()
            goto L_0x0000
        L_0x0025:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.m2317o():java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlinx.coroutines.internal.l, java.lang.Object] */
    @Nullable
    /* renamed from: b */
    public final /* synthetic */ <T> T m2337b(@NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        while (true) {
            Object h = m2324h();
            if (h != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h;
                if (lVar == this) {
                    return null;
                }
                Intrinsics.reifiedOperationMarker(3, ExifInterface.f4753er);
                if (!(lVar instanceof Object)) {
                    return null;
                }
                if (predicate.invoke(lVar).booleanValue() || lVar.ap_()) {
                    return lVar;
                }
                lVar.m2316p();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\f\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\n\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u000fR\u001e\u0010\u001a\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00028\u00008\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001e\u0010\u001d\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\u0005\u001a\u00060\u0001j\u0002`\u00028\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001e"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", ExifInterface.f4753er, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "queue", "node", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "next", "", "finishOnSuccess", "", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getOriginalNext", "originalNext", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$b */
    /* loaded from: classes2.dex */
    public static class C6345b<T extends LockFreeLinkedListNode> extends AbstractC6343a {

        /* renamed from: c */
        private static final AtomicReferenceFieldUpdater f32565c = AtomicReferenceFieldUpdater.newUpdater(C6345b.class, Object.class, "_affectedNode");
        private volatile Object _affectedNode;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final LockFreeLinkedListNode f32566a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final T f32567b;

        public C6345b(@NotNull LockFreeLinkedListNode queue, @NotNull T node) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            Intrinsics.checkParameterIsNotNull(node, "node");
            this.f32566a = queue;
            this.f32567b = node;
            if (Debug.m3839a()) {
                Object obj = this.f32567b._next;
                T t = this.f32567b;
                if (!(obj == t && t._prev == this.f32567b)) {
                    throw new AssertionError();
                }
            }
            this._affectedNode = null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @NotNull
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2308a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                Object obj = this.f32566a._prev;
                if (obj != null) {
                    LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                    Object obj2 = lVar._next;
                    LockFreeLinkedListNode lVar2 = this.f32566a;
                    if (obj2 == lVar2 || obj2 == op) {
                        return lVar;
                    }
                    if (obj2 instanceof OpDescriptor) {
                        ((OpDescriptor) obj2).mo2032c(lVar);
                    } else {
                        LockFreeLinkedListNode a = lVar2.m2338a(lVar, op);
                        if (a != null) {
                            return a;
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2313a() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: b */
        protected final LockFreeLinkedListNode mo2307b() {
            return this.f32566a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        /* renamed from: a */
        protected boolean mo2310a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next != this.f32566a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: b */
        protected Object mo2306b(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            f32565c.compareAndSet(this, null, affected);
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @NotNull
        /* renamed from: c */
        protected Object mo2304c(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            LockFreeLinkedListNode.f32561f.compareAndSet(this.f32567b, this.f32567b, affected);
            LockFreeLinkedListNode.f32560e.compareAndSet(this.f32567b, this.f32567b, this.f32566a);
            return this.f32567b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        /* renamed from: a */
        public void mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            this.f32567b.m2328e(this.f32566a);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\f\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010!\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0019\u0010'\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006("}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", ExifInterface.f4753er, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "queue", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "", "failure", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "next", "", "finishOnSuccess", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "node", "validatePrepared", "(Ljava/lang/Object;)Z", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "getOriginalNext", "originalNext", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getResult", "()Ljava/lang/Object;", "result$annotations", "()V", C1496j.f10018c, "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$d */
    /* loaded from: classes2.dex */
    public static class C6347d<T> extends AbstractC6343a {

        /* renamed from: a */
        private static final AtomicReferenceFieldUpdater f32570a = AtomicReferenceFieldUpdater.newUpdater(C6347d.class, Object.class, "_affectedNode");

        /* renamed from: b */
        private static final AtomicReferenceFieldUpdater f32571b = AtomicReferenceFieldUpdater.newUpdater(C6347d.class, Object.class, "_originalNext");
        private volatile Object _affectedNode = null;
        private volatile Object _originalNext = null;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final LockFreeLinkedListNode f32572c;

        /* renamed from: c */
        public static /* synthetic */ void m2305c() {
        }

        /* renamed from: a */
        protected boolean mo2312a(T t) {
            return true;
        }

        public C6347d(@NotNull LockFreeLinkedListNode queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f32572c = queue;
        }

        /* renamed from: d */
        public final T m2303d() {
            LockFreeLinkedListNode a = mo2313a();
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return (T) a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @NotNull
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2308a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            Object h = this.f32572c.m2324h();
            if (h != null) {
                return (LockFreeLinkedListNode) h;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2313a() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: b */
        protected final LockFreeLinkedListNode mo2307b() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: a */
        protected Object mo2311a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected == this.f32572c) {
                return LockFreeLinkedList.m2347i();
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        /* renamed from: a */
        protected final boolean mo2310a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (!(next instanceof Removed)) {
                return false;
            }
            affected.m2316p();
            return true;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @Nullable
        /* renamed from: b */
        protected final Object mo2306b(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (Debug.m3839a()) {
                if (!(!(affected instanceof LockFreeLinkedListHead))) {
                    throw new AssertionError();
                }
            }
            if (!mo2312a((C6347d<T>) affected)) {
                return LockFreeLinkedList.m2346j();
            }
            f32570a.compareAndSet(this, null, affected);
            f32571b.compareAndSet(this, null, next);
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        @NotNull
        /* renamed from: c */
        protected final Object mo2304c(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next.m2333c();
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC6343a
        /* renamed from: a */
        protected final void mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            affected.m2326f(next);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0014J \u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\"\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0014\u0010\u0017\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u0018H\u0014J \u0010\u0019\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$R\u001a\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "()V", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "originalNext", "getOriginalNext", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "", "affected", "finishOnSuccess", "next", "onPrepare", "prepare", "retry", "", "takeAffectedNode", "Lkotlinx/coroutines/internal/OpDescriptor;", "updatedNext", "PrepareOp", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6343a extends AtomicDesc {
        @Nullable
        /* renamed from: a */
        protected Object mo2311a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return null;
        }

        @Nullable
        /* renamed from: a */
        protected abstract LockFreeLinkedListNode mo2313a();

        /* renamed from: a */
        protected abstract void mo2309a(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        /* renamed from: a */
        protected boolean mo2310a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return false;
        }

        @Nullable
        /* renamed from: b */
        protected abstract Object mo2306b(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        @Nullable
        /* renamed from: b */
        protected abstract LockFreeLinkedListNode mo2307b();

        @NotNull
        /* renamed from: c */
        protected abstract Object mo2304c(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        @NotNull
        /* renamed from: a */
        protected LockFreeLinkedListNode mo2308a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            LockFreeLinkedListNode a = mo2313a();
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return a;
        }

        /* compiled from: LockFreeLinkedList.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3936d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "next", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "desc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/AtomicOp;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.internal.l$a$a */
        /* loaded from: classes2.dex */
        private static final class C6344a extends OpDescriptor {
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: a */
            public final LockFreeLinkedListNode f32562a;
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: b */
            public final AtomicOp<LockFreeLinkedListNode> f32563b;
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: c */
            public final AbstractC6343a f32564c;

            /* JADX WARN: Multi-variable type inference failed */
            public C6344a(@NotNull LockFreeLinkedListNode next, @NotNull AtomicOp<? super LockFreeLinkedListNode> op, @NotNull AbstractC6343a desc) {
                Intrinsics.checkParameterIsNotNull(next, "next");
                Intrinsics.checkParameterIsNotNull(op, "op");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.f32562a = next;
                this.f32563b = op;
                this.f32564c = desc;
            }

            @Override // kotlinx.coroutines.internal.OpDescriptor
            @Nullable
            /* renamed from: c */
            public Object mo2032c(@Nullable Object obj) {
                if (obj != null) {
                    LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                    Object b = this.f32564c.mo2306b(lVar, this.f32562a);
                    if (b != null) {
                        if (b == LockFreeLinkedList.m2346j()) {
                            if (LockFreeLinkedListNode.f32560e.compareAndSet(lVar, this, this.f32562a.m2333c())) {
                                lVar.m2316p();
                            }
                        } else {
                            this.f32563b.m2380b(b);
                            LockFreeLinkedListNode.f32560e.compareAndSet(lVar, this, this.f32562a);
                        }
                        return b;
                    }
                    LockFreeLinkedListNode.f32560e.compareAndSet(lVar, this, this.f32563b.m2381a() ? this.f32562a : this.f32563b);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        @Nullable
        /* renamed from: a */
        public final Object mo2034a(@NotNull AtomicOp<?> op) {
            Object c;
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                LockFreeLinkedListNode a = mo2308a((OpDescriptor) op);
                Object obj = a._next;
                if (obj == op || op.m2381a()) {
                    return null;
                }
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2032c(a);
                } else {
                    Object a2 = mo2311a(a);
                    if (a2 != null) {
                        return a2;
                    }
                    if (mo2310a(a, obj)) {
                        continue;
                    } else if (obj != null) {
                        C6344a aVar = new C6344a((LockFreeLinkedListNode) obj, op, this);
                        if (LockFreeLinkedListNode.f32560e.compareAndSet(a, obj, aVar) && (c = aVar.mo2032c(a)) != LockFreeLinkedList.m2346j()) {
                            return c;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                }
            }
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        /* renamed from: a */
        public final void mo2033a(@NotNull AtomicOp<?> op, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            boolean z = obj == null;
            LockFreeLinkedListNode a = mo2313a();
            if (a != null) {
                LockFreeLinkedListNode b = mo2307b();
                if (b != null) {
                    if (LockFreeLinkedListNode.f32560e.compareAndSet(a, op, z ? mo2304c(a, b) : b) && z) {
                        mo2309a(a, b);
                    }
                } else if (Debug.m3839a() && !(!z)) {
                    throw new AssertionError();
                }
            } else if (Debug.m3839a() && !(!z)) {
                throw new AssertionError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m2326f(LockFreeLinkedListNode lVar) {
        m2316p();
        lVar.m2338a(LockFreeLinkedList.m2355a(this._prev), (OpDescriptor) null);
    }

    /* renamed from: q */
    private final LockFreeLinkedListNode m2315q() {
        LockFreeLinkedListNode lVar = this;
        LockFreeLinkedListNode lVar2 = lVar;
        while (!(lVar2 instanceof LockFreeLinkedListHead)) {
            lVar2 = lVar2.m2323i();
            if (Debug.m3839a()) {
                if (!(lVar2 != lVar)) {
                    throw new AssertionError();
                }
            }
        }
        return lVar2;
    }

    @PublishedApi
    /* renamed from: p */
    public final void m2316p() {
        LockFreeLinkedListNode lVar = null;
        LockFreeLinkedListNode f = m2327f();
        Object obj = this._next;
        if (obj != null) {
            LockFreeLinkedListNode lVar2 = ((Removed) obj).f32607a;
            LockFreeLinkedListNode lVar3 = lVar;
            while (true) {
                Object h = lVar2.m2324h();
                if (h instanceof Removed) {
                    lVar2.m2327f();
                    lVar2 = ((Removed) h).f32607a;
                } else {
                    Object h2 = f.m2324h();
                    if (h2 instanceof Removed) {
                        if (lVar3 != null) {
                            f.m2327f();
                            f32560e.compareAndSet(lVar3, f, ((Removed) h2).f32607a);
                            f = lVar3;
                            lVar3 = lVar;
                        } else {
                            f = LockFreeLinkedList.m2355a(f._prev);
                        }
                    } else if (h2 != this) {
                        if (h2 != null) {
                            LockFreeLinkedListNode lVar4 = (LockFreeLinkedListNode) h2;
                            if (lVar4 != lVar2) {
                                lVar3 = f;
                                f = lVar4;
                            } else {
                                return;
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                        }
                    } else if (f32560e.compareAndSet(f, this, lVar2)) {
                        return;
                    }
                }
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Removed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final LockFreeLinkedListNode m2338a(LockFreeLinkedListNode lVar, OpDescriptor tVar) {
        LockFreeLinkedListNode lVar2 = null;
        LockFreeLinkedListNode lVar3 = lVar2;
        while (true) {
            Object obj = lVar._next;
            if (obj == tVar) {
                return lVar;
            }
            if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).mo2032c(lVar);
            } else if (!(obj instanceof Removed)) {
                Object obj2 = this._prev;
                if (obj2 instanceof Removed) {
                    return null;
                }
                if (obj != this) {
                    if (obj != null) {
                        lVar3 = lVar;
                        lVar = (LockFreeLinkedListNode) obj;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                } else if (obj2 == lVar) {
                    return null;
                } else {
                    if (f32561f.compareAndSet(this, obj2, lVar) && !(lVar._prev instanceof Removed)) {
                        return null;
                    }
                }
            } else if (lVar3 != null) {
                lVar.m2327f();
                f32560e.compareAndSet(lVar3, lVar, ((Removed) obj).f32607a);
                lVar = lVar3;
                lVar3 = lVar2;
            } else {
                lVar = LockFreeLinkedList.m2355a(lVar._prev);
            }
        }
    }

    /* renamed from: b */
    public final void m2334b(@NotNull LockFreeLinkedListNode prev, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(prev, "prev");
        Intrinsics.checkParameterIsNotNull(next, "next");
        boolean z = true;
        if (Debug.m3839a()) {
            if (!(prev == this._prev)) {
                throw new AssertionError();
            }
        }
        if (Debug.m3839a()) {
            if (next != this._next) {
                z = false;
            }
            if (!z) {
                throw new AssertionError();
            }
        }
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '@' + Integer.toHexString(System.identityHashCode(this));
    }

    @NotNull
    /* renamed from: h */
    public final Object m2324h() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).mo2032c(this);
        }
    }

    @NotNull
    /* renamed from: j */
    public final Object m2322j() {
        while (true) {
            Object obj = this._prev;
            if (obj instanceof Removed) {
                return obj;
            }
            if (obj != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                if (lVar.m2324h() == this) {
                    return obj;
                }
                m2338a(lVar, (OpDescriptor) null);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* renamed from: b */
    public final boolean m2335b(@NotNull LockFreeLinkedListNode node, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        C6348e eVar = new C6348e(condition, node, node);
        while (true) {
            Object j = m2322j();
            if (j != null) {
                switch (((LockFreeLinkedListNode) j).m2340a(node, this, (AbstractC6346c) eVar)) {
                    case 1:
                        return true;
                    case 2:
                        return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* renamed from: a */
    public final boolean m2342a(@NotNull LockFreeLinkedListNode node, @NotNull Function1<? super LockFreeLinkedListNode, Boolean> predicate, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        C6348e eVar = new C6348e(condition, node, node);
        while (true) {
            Object j = m2322j();
            if (j != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) j;
                if (!predicate.invoke(lVar).booleanValue()) {
                    return false;
                }
                switch (lVar.m2340a(node, this, (AbstractC6346c) eVar)) {
                    case 1:
                        return true;
                    case 2:
                        return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m2328e(LockFreeLinkedListNode lVar) {
        Object obj;
        do {
            obj = lVar._prev;
            if ((obj instanceof Removed) || m2324h() != lVar) {
                return;
            }
        } while (!f32561f.compareAndSet(lVar, obj, this));
        if (!(m2324h() instanceof Removed)) {
            return;
        }
        if (obj != null) {
            lVar.m2338a((LockFreeLinkedListNode) obj, (OpDescriptor) null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* renamed from: f */
    private final LockFreeLinkedListNode m2327f() {
        Object obj;
        LockFreeLinkedListNode lVar;
        do {
            obj = this._prev;
            if (obj instanceof Removed) {
                return ((Removed) obj).f32607a;
            }
            if (obj == this) {
                lVar = m2315q();
            } else if (obj != null) {
                lVar = (LockFreeLinkedListNode) obj;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!f32561f.compareAndSet(this, obj, lVar.m2333c()));
        return (LockFreeLinkedListNode) obj;
    }
}
