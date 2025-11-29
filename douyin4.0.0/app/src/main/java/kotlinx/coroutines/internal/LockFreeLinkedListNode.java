package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1708j;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.TypeCastException;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LockFreeLinkedList.kt */
@InternalCoroutinesApi
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001:\u0004KLMNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0007\u0010\bJ,\u0010\f\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u00060\u0000j\u0002`\u0004\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\n2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u0004¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u00042\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\f\b\u0000\u0010\u001e*\u00060\u0000j\u0002`\u00042\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\f\u0012\b\u0012\u00060\u0000j\u0002`\u00040\"¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b'\u0010\bJ\u001b\u0010(\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b)\u0010\u0003J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0003J,\u0010,\u001a\u00020+2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\u000e\b\u0004\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0081\b¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00060\u0000j\u0002`\u0004H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u0001H\u0086\b¢\u0006\u0004\b1\u00102J.\u00103\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u001e\u0018\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u000eH\u0086\b¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b5\u0010&J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J/\u0010>\u001a\u00020=2\n\u0010\u0005\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u00042\u0006\u0010<\u001a\u00020+H\u0001¢\u0006\u0004\b>\u0010?J'\u0010C\u001a\u00020\u00062\n\u0010@\u001a\u00060\u0000j\u0002`\u00042\n\u0010\u0014\u001a\u00060\u0000j\u0002`\u0004H\u0000¢\u0006\u0004\bA\u0010BR\u0013\u0010D\u001a\u00020\n8F@\u0006¢\u0006\u0006\u001a\u0004\bD\u00100R\u0013\u0010\u0014\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bE\u00102R\u0017\u0010G\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bF\u0010&R\u0013\u0010@\u001a\u00020\u00018F@\u0006¢\u0006\u0006\u001a\u0004\bH\u00102R\u0017\u0010J\u001a\u00060\u0000j\u0002`\u00048F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010&¨\u0006O"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "Lkotlinx/coroutines/internal/Node;", "node", "", "addLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "Lkotlin/Function0;", "", "condition", "addLastIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Z", "Lkotlin/Function1;", "predicate", "addLastIfPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;)Z", "addLastIfPrevAndIf", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "next", "addNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "addOneIfEmpty", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Z", "_prev", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "correctPrev", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", ExifInterface.f6164ex, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeAddLast", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "describeRemoveFirst", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "findHead", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "finishAdd", "finishRemove", "helpDelete", "helpRemove", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "makeCondAddOp", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "markPrev", "remove", "()Z", "removeFirstIfIsInstanceOf", "()Ljava/lang/Object;", "removeFirstIfIsInstanceOfOrPeekIf", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "removeFirstOrNull", "Lkotlinx/coroutines/internal/Removed;", "removed", "()Lkotlinx/coroutines/internal/Removed;", "", "toString", "()Ljava/lang/String;", "condAdd", "", "tryCondAddNext", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I", "prev", "validateNode$kotlinx_coroutines_core", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "validateNode", "isRemoved", "getNext", "getNextNode", "nextNode", "getPrev", "getPrevNode", "prevNode", "AbstractAtomicDesc", "AddLastDesc", "CondAddOp", "RemoveFirstDesc", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.l  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class LockFreeLinkedListNode {
    volatile Object _next = this;
    volatile Object _prev = this;
    private volatile Object _removedRef = null;

    /* renamed from: e */
    static final AtomicReferenceFieldUpdater f36078e = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* renamed from: f */
    static final AtomicReferenceFieldUpdater f36079f = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* renamed from: a */
    private static final AtomicReferenceFieldUpdater f36077a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final Removed m2332c() {
        Removed vVar = (Removed) this._removedRef;
        if (vVar != null) {
            return vVar;
        }
        Removed vVar2 = new Removed(this);
        f36077a.lazySet(this, vVar2);
        return vVar2;
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b!\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\u0011\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0002j\u0002`\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0014\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "newNode", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "oldNext", "complete", "", "affected", "failure", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    @PublishedApi
    /* renamed from: kotlinx.coroutines.internal.l$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7414c extends AtomicOp<LockFreeLinkedListNode> {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: d */
        public LockFreeLinkedListNode f36086d;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: e */
        public final LockFreeLinkedListNode f36087e;

        public AbstractC7414c(@NotNull LockFreeLinkedListNode newNode) {
            Intrinsics.checkParameterIsNotNull(newNode, "newNode");
            this.f36087e = newNode;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo2084a(@NotNull LockFreeLinkedListNode affected, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            boolean z = obj == null;
            LockFreeLinkedListNode lVar = z ? this.f36087e : this.f36086d;
            if (lVar != null && LockFreeLinkedListNode.f36078e.compareAndSet(affected, this, lVar) && z) {
                LockFreeLinkedListNode lVar2 = this.f36087e;
                LockFreeLinkedListNode lVar3 = this.f36086d;
                if (lVar3 == null) {
                    Intrinsics.throwNpe();
                }
                lVar2.m2327e(lVar3);
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007"}, m3940d2 = {"kotlinx/coroutines/internal/LockFreeLinkedListNode$makeCondAddOp$1", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;", "prepare", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$e */
    /* loaded from: classes2.dex */
    public static final class C7416e extends AbstractC7414c {

        /* renamed from: a */
        final /* synthetic */ Functions f36091a;

        /* renamed from: b */
        final /* synthetic */ LockFreeLinkedListNode f36092b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7416e(Functions function0, LockFreeLinkedListNode lVar, LockFreeLinkedListNode lVar2) {
            super(lVar2);
            this.f36091a = function0;
            this.f36092b = lVar;
        }

        @Nullable
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Object mo2029a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (((Boolean) this.f36091a.invoke()).booleanValue()) {
                return null;
            }
            return LockFreeLinkedList.m2350e();
        }
    }

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public final AbstractC7414c m2343a(@NotNull LockFreeLinkedListNode node, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        return new C7416e(condition, node, node);
    }

    /* renamed from: g */
    public final boolean m2324g() {
        return m2323h() instanceof Removed;
    }

    @NotNull
    /* renamed from: i */
    public final LockFreeLinkedListNode m2322i() {
        return LockFreeLinkedList.m2354a(m2323h());
    }

    @NotNull
    /* renamed from: k */
    public final LockFreeLinkedListNode m2320k() {
        return LockFreeLinkedList.m2354a(m2321j());
    }

    /* renamed from: a */
    public final boolean m2344a(@NotNull LockFreeLinkedListNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        f36079f.lazySet(node, this);
        f36078e.lazySet(node, this);
        while (m2323h() == this) {
            if (f36078e.compareAndSet(this, this, node)) {
                node.m2327e(this);
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final void m2335b(@NotNull LockFreeLinkedListNode node) {
        Object j;
        Intrinsics.checkParameterIsNotNull(node, "node");
        do {
            j = m2321j();
            if (j == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!((LockFreeLinkedListNode) j).m2340a(node, this));
    }

    @NotNull
    /* renamed from: c */
    public final <T extends LockFreeLinkedListNode> C7413b<T> m2331c(@NotNull T node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        return new C7413b<>(this, node);
    }

    /* renamed from: a */
    public final boolean m2342a(@NotNull LockFreeLinkedListNode node, @NotNull Function1<? super LockFreeLinkedListNode, Boolean> predicate) {
        LockFreeLinkedListNode lVar;
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        do {
            Object j = m2321j();
            if (j != null) {
                lVar = (LockFreeLinkedListNode) j;
                if (!predicate.invoke(lVar).booleanValue()) {
                    return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!lVar.m2340a(node, this));
        return true;
    }

    @PublishedApi
    /* renamed from: a */
    public final boolean m2340a(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        f36079f.lazySet(node, this);
        f36078e.lazySet(node, next);
        if (!f36078e.compareAndSet(this, next, node)) {
            return false;
        }
        node.m2327e(next);
        return true;
    }

    @PublishedApi
    /* renamed from: a */
    public final int m2339a(@NotNull LockFreeLinkedListNode node, @NotNull LockFreeLinkedListNode next, @NotNull AbstractC7414c condAdd) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(next, "next");
        Intrinsics.checkParameterIsNotNull(condAdd, "condAdd");
        f36079f.lazySet(node, this);
        f36078e.lazySet(node, next);
        condAdd.f36086d = next;
        if (!f36078e.compareAndSet(this, next, condAdd)) {
            return 0;
        }
        return condAdd.mo2031c(this) == null ? 1 : 2;
    }

    public boolean ar_() {
        Object h;
        LockFreeLinkedListNode lVar;
        do {
            h = m2323h();
            if ((h instanceof Removed) || h == this) {
                return false;
            }
            if (h != null) {
                lVar = (LockFreeLinkedListNode) h;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!f36078e.compareAndSet(this, h, lVar.m2332c()));
        m2325f(lVar);
        return true;
    }

    /* renamed from: l */
    public final void m2319l() {
        Object h = m2323h();
        if (!(h instanceof Removed)) {
            h = null;
        }
        Removed vVar = (Removed) h;
        if (vVar != null) {
            m2325f(vVar.f36125a);
            return;
        }
        throw new IllegalStateException("Must be invoked on a removed node".toString());
    }

    @Nullable
    /* renamed from: m */
    public final LockFreeLinkedListNode m2318m() {
        while (true) {
            Object h = m2323h();
            if (h != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h;
                if (lVar == this) {
                    return null;
                }
                if (lVar.ar_()) {
                    return lVar;
                }
                lVar.m2315p();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    @NotNull
    /* renamed from: n */
    public final C7415d<LockFreeLinkedListNode> m2317n() {
        return new C7415d<>(this);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlinx.coroutines.internal.l] */
    /* JADX WARN: Unknown variable types count: 1 */
    @org.jetbrains.annotations.Nullable
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ <T> T m2316o() {
        /*
            r4 = this;
        L_0x0000:
            java.lang.Object r0 = r4.m2323h()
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
            boolean r1 = r0.ar_()
            if (r1 == 0) goto L_0x0021
            return r0
        L_0x0021:
            r0.m2315p()
            goto L_0x0000
        L_0x0025:
            kotlin.TypeCastException r0 = new kotlin.TypeCastException
        */
        //  java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        /*
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeLinkedListNode.m2316o():java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlinx.coroutines.internal.l, java.lang.Object] */
    @Nullable
    /* renamed from: b */
    public final /* synthetic */ <T> T m2336b(@NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        while (true) {
            Object h = m2323h();
            if (h != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) h;
                if (lVar == this) {
                    return null;
                }
                Intrinsics.reifiedOperationMarker(3, ExifInterface.f6164ex);
                if (!(lVar instanceof Object)) {
                    return null;
                }
                if (predicate.invoke(lVar).booleanValue() || lVar.ar_()) {
                    return lVar;
                }
                lVar.m2315p();
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0003*\u00060\u0001j\u0002`\u00022\u00020\u0004B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\f\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\n\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\r2\n\u0010\t\u001a\u00060\u0001j\u0002`\u00022\n\u0010\n\u001a\u00060\u0001j\u0002`\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u000fR\u001e\u0010\u001a\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00028\u00008\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001e\u0010\u001d\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00028D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\u0005\u001a\u00060\u0001j\u0002`\u00028\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001b¨\u0006\u001e"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", ExifInterface.f6164ex, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "queue", "node", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "next", "", "finishOnSuccess", "", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getOriginalNext", "originalNext", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$b */
    /* loaded from: classes2.dex */
    public static class C7413b<T extends LockFreeLinkedListNode> extends AbstractC7411a {

        /* renamed from: c */
        private static final AtomicReferenceFieldUpdater f36083c = AtomicReferenceFieldUpdater.newUpdater(C7413b.class, Object.class, "_affectedNode");
        private volatile Object _affectedNode;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: a */
        public final LockFreeLinkedListNode f36084a;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: b */
        public final T f36085b;

        public C7413b(@NotNull LockFreeLinkedListNode queue, @NotNull T node) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            Intrinsics.checkParameterIsNotNull(node, "node");
            this.f36084a = queue;
            this.f36085b = node;
            if (C7025as.m3837a()) {
                Object obj = this.f36085b._next;
                T t = this.f36085b;
                if (!(obj == t && t._prev == this.f36085b)) {
                    throw new AssertionError();
                }
            }
            this._affectedNode = null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @NotNull
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2307a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                Object obj = this.f36084a._prev;
                if (obj != null) {
                    LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                    Object obj2 = lVar._next;
                    LockFreeLinkedListNode lVar2 = this.f36084a;
                    if (obj2 == lVar2 || obj2 == op) {
                        return lVar;
                    }
                    if (obj2 instanceof OpDescriptor) {
                        ((OpDescriptor) obj2).mo2031c(lVar);
                    } else {
                        LockFreeLinkedListNode a = lVar2.m2337a(lVar, op);
                        if (a != null) {
                            return a;
                        }
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                }
            }
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2312a() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: b */
        protected final LockFreeLinkedListNode mo2306b() {
            return this.f36084a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        /* renamed from: a */
        protected boolean mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next != this.f36084a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: b */
        protected Object mo2305b(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            f36083c.compareAndSet(this, null, affected);
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @NotNull
        /* renamed from: c */
        protected Object mo2303c(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            LockFreeLinkedListNode.f36079f.compareAndSet(this.f36085b, this.f36085b, affected);
            LockFreeLinkedListNode.f36078e.compareAndSet(this.f36085b, this.f36085b, this.f36084a);
            return this.f36085b;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        /* renamed from: a */
        public void mo2308a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            this.f36085b.m2327e(this.f36084a);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\r2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\f\u001a\u00020\tH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0003j\u0002`\u00042\n\u0010\f\u001a\u00060\u0003j\u0002`\u0004H\u0004¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010!\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0006@\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0019\u0010'\u001a\u00028\u00008F@\u0006¢\u0006\f\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006("}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", ExifInterface.f6164ex, "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "queue", "<init>", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "affected", "", "failure", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "next", "", "finishOnSuccess", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "onPrepare", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Ljava/lang/Object;", "", "retry", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "takeAffectedNode", "(Lkotlinx/coroutines/internal/OpDescriptor;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "updatedNext", "node", "validatePrepared", "(Ljava/lang/Object;)Z", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "affectedNode", "getOriginalNext", "originalNext", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "getResult", "()Ljava/lang/Object;", "result$annotations", "()V", C1708j.f11548c, "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$d */
    /* loaded from: classes2.dex */
    public static class C7415d<T> extends AbstractC7411a {

        /* renamed from: a */
        private static final AtomicReferenceFieldUpdater f36088a = AtomicReferenceFieldUpdater.newUpdater(C7415d.class, Object.class, "_affectedNode");

        /* renamed from: b */
        private static final AtomicReferenceFieldUpdater f36089b = AtomicReferenceFieldUpdater.newUpdater(C7415d.class, Object.class, "_originalNext");
        private volatile Object _affectedNode = null;
        private volatile Object _originalNext = null;
        @JvmPlatformAnnotations
        @NotNull

        /* renamed from: c */
        public final LockFreeLinkedListNode f36090c;

        /* renamed from: c */
        public static /* synthetic */ void m2304c() {
        }

        /* renamed from: a */
        protected boolean mo2311a(T t) {
            return true;
        }

        public C7415d(@NotNull LockFreeLinkedListNode queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.f36090c = queue;
        }

        /* renamed from: d */
        public final T m2302d() {
            LockFreeLinkedListNode a = mo2312a();
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return (T) a;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @NotNull
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2307a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            Object h = this.f36090c.m2323h();
            if (h != null) {
                return (LockFreeLinkedListNode) h;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: a */
        protected final LockFreeLinkedListNode mo2312a() {
            return (LockFreeLinkedListNode) this._affectedNode;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: b */
        protected final LockFreeLinkedListNode mo2306b() {
            return (LockFreeLinkedListNode) this._originalNext;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: a */
        protected Object mo2310a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            if (affected == this.f36090c) {
                return LockFreeLinkedList.m2346i();
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        /* renamed from: a */
        protected final boolean mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (!(next instanceof Removed)) {
                return false;
            }
            affected.m2315p();
            return true;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @Nullable
        /* renamed from: b */
        protected final Object mo2305b(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            if (C7025as.m3837a()) {
                if (!(!(affected instanceof LockFreeLinkedListHead))) {
                    throw new AssertionError();
                }
            }
            if (!mo2311a((C7415d<T>) affected)) {
                return LockFreeLinkedList.m2345j();
            }
            f36088a.compareAndSet(this, null, affected);
            f36089b.compareAndSet(this, null, next);
            return null;
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        @NotNull
        /* renamed from: c */
        protected final Object mo2303c(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return next.m2332c();
        }

        @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode.AbstractC7411a
        /* renamed from: a */
        protected final void mo2308a(@NotNull LockFreeLinkedListNode affected, @NotNull LockFreeLinkedListNode next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            affected.m2325f(next);
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u0005H\u0014J \u0010\u0011\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\"\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rJ\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0014J\u0014\u0010\u0017\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u0018H\u0014J \u0010\u0019\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0012\u001a\u00060\u0004j\u0002`\u0005H$R\u001a\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X¤\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "()V", "affectedNode", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "getAffectedNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "originalNext", "getOriginalNext", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "", "affected", "finishOnSuccess", "next", "onPrepare", "prepare", "retry", "", "takeAffectedNode", "Lkotlinx/coroutines/internal/OpDescriptor;", "updatedNext", "PrepareOp", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.internal.l$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7411a extends AtomicDesc {
        @Nullable
        /* renamed from: a */
        protected Object mo2310a(@NotNull LockFreeLinkedListNode affected) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            return null;
        }

        @Nullable
        /* renamed from: a */
        protected abstract LockFreeLinkedListNode mo2312a();

        /* renamed from: a */
        protected abstract void mo2308a(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        /* renamed from: a */
        protected boolean mo2309a(@NotNull LockFreeLinkedListNode affected, @NotNull Object next) {
            Intrinsics.checkParameterIsNotNull(affected, "affected");
            Intrinsics.checkParameterIsNotNull(next, "next");
            return false;
        }

        @Nullable
        /* renamed from: b */
        protected abstract Object mo2305b(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        @Nullable
        /* renamed from: b */
        protected abstract LockFreeLinkedListNode mo2306b();

        @NotNull
        /* renamed from: c */
        protected abstract Object mo2303c(@NotNull LockFreeLinkedListNode lVar, @NotNull LockFreeLinkedListNode lVar2);

        @NotNull
        /* renamed from: a */
        protected LockFreeLinkedListNode mo2307a(@NotNull OpDescriptor op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            LockFreeLinkedListNode a = mo2312a();
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return a;
        }

        /* compiled from: LockFreeLinkedList.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m3940d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "next", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/internal/Node;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "desc", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/AtomicOp;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AbstractAtomicDesc;)V", "perform", "", "affected", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.internal.l$a$a */
        /* loaded from: classes2.dex */
        private static final class C7412a extends OpDescriptor {
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: a */
            public final LockFreeLinkedListNode f36080a;
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: b */
            public final AtomicOp<LockFreeLinkedListNode> f36081b;
            @JvmPlatformAnnotations
            @NotNull

            /* renamed from: c */
            public final AbstractC7411a f36082c;

            /* JADX WARN: Multi-variable type inference failed */
            public C7412a(@NotNull LockFreeLinkedListNode next, @NotNull AtomicOp<? super LockFreeLinkedListNode> op, @NotNull AbstractC7411a desc) {
                Intrinsics.checkParameterIsNotNull(next, "next");
                Intrinsics.checkParameterIsNotNull(op, "op");
                Intrinsics.checkParameterIsNotNull(desc, "desc");
                this.f36080a = next;
                this.f36081b = op;
                this.f36082c = desc;
            }

            @Override // kotlinx.coroutines.internal.OpDescriptor
            @Nullable
            /* renamed from: c */
            public Object mo2031c(@Nullable Object obj) {
                if (obj != null) {
                    LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                    Object b = this.f36082c.mo2305b(lVar, this.f36080a);
                    if (b != null) {
                        if (b == LockFreeLinkedList.m2345j()) {
                            if (LockFreeLinkedListNode.f36078e.compareAndSet(lVar, this, this.f36080a.m2332c())) {
                                lVar.m2315p();
                            }
                        } else {
                            this.f36081b.m2379b(b);
                            LockFreeLinkedListNode.f36078e.compareAndSet(lVar, this, this.f36080a);
                        }
                        return b;
                    }
                    LockFreeLinkedListNode.f36078e.compareAndSet(lVar, this, this.f36081b.m2380a() ? this.f36080a : this.f36081b);
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }

        @Override // kotlinx.coroutines.internal.AtomicDesc
        @Nullable
        /* renamed from: a */
        public final Object mo2033a(@NotNull AtomicOp<?> op) {
            Object c;
            Intrinsics.checkParameterIsNotNull(op, "op");
            while (true) {
                LockFreeLinkedListNode a = mo2307a((OpDescriptor) op);
                Object obj = a._next;
                if (obj == op || op.m2380a()) {
                    return null;
                }
                if (obj instanceof OpDescriptor) {
                    ((OpDescriptor) obj).mo2031c(a);
                } else {
                    Object a2 = mo2310a(a);
                    if (a2 != null) {
                        return a2;
                    }
                    if (mo2309a(a, obj)) {
                        continue;
                    } else if (obj != null) {
                        C7412a aVar = new C7412a((LockFreeLinkedListNode) obj, op, this);
                        if (LockFreeLinkedListNode.f36078e.compareAndSet(a, obj, aVar) && (c = aVar.mo2031c(a)) != LockFreeLinkedList.m2345j()) {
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
        public final void mo2032a(@NotNull AtomicOp<?> op, @Nullable Object obj) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            boolean z = obj == null;
            LockFreeLinkedListNode a = mo2312a();
            if (a != null) {
                LockFreeLinkedListNode b = mo2306b();
                if (b != null) {
                    if (LockFreeLinkedListNode.f36078e.compareAndSet(a, op, z ? mo2303c(a, b) : b) && z) {
                        mo2308a(a, b);
                    }
                } else if (C7025as.m3837a() && !(!z)) {
                    throw new AssertionError();
                }
            } else if (C7025as.m3837a() && !(!z)) {
                throw new AssertionError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m2325f(LockFreeLinkedListNode lVar) {
        m2315p();
        lVar.m2337a(LockFreeLinkedList.m2354a(this._prev), (OpDescriptor) null);
    }

    /* renamed from: q */
    private final LockFreeLinkedListNode m2314q() {
        LockFreeLinkedListNode lVar = this;
        LockFreeLinkedListNode lVar2 = lVar;
        while (!(lVar2 instanceof LockFreeLinkedListHead)) {
            lVar2 = lVar2.m2322i();
            if (C7025as.m3837a()) {
                if (!(lVar2 != lVar)) {
                    throw new AssertionError();
                }
            }
        }
        return lVar2;
    }

    @PublishedApi
    /* renamed from: p */
    public final void m2315p() {
        LockFreeLinkedListNode lVar = null;
        LockFreeLinkedListNode f = m2326f();
        Object obj = this._next;
        if (obj != null) {
            LockFreeLinkedListNode lVar2 = ((Removed) obj).f36125a;
            LockFreeLinkedListNode lVar3 = lVar;
            while (true) {
                Object h = lVar2.m2323h();
                if (h instanceof Removed) {
                    lVar2.m2326f();
                    lVar2 = ((Removed) h).f36125a;
                } else {
                    Object h2 = f.m2323h();
                    if (h2 instanceof Removed) {
                        if (lVar3 != null) {
                            f.m2326f();
                            f36078e.compareAndSet(lVar3, f, ((Removed) h2).f36125a);
                            f = lVar3;
                            lVar3 = lVar;
                        } else {
                            f = LockFreeLinkedList.m2354a(f._prev);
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
                    } else if (f36078e.compareAndSet(f, this, lVar2)) {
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
    public final LockFreeLinkedListNode m2337a(LockFreeLinkedListNode lVar, OpDescriptor tVar) {
        LockFreeLinkedListNode lVar2 = null;
        LockFreeLinkedListNode lVar3 = lVar2;
        while (true) {
            Object obj = lVar._next;
            if (obj == tVar) {
                return lVar;
            }
            if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).mo2031c(lVar);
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
                    if (f36079f.compareAndSet(this, obj2, lVar) && !(lVar._prev instanceof Removed)) {
                        return null;
                    }
                }
            } else if (lVar3 != null) {
                lVar.m2326f();
                f36078e.compareAndSet(lVar3, lVar, ((Removed) obj).f36125a);
                lVar = lVar3;
                lVar3 = lVar2;
            } else {
                lVar = LockFreeLinkedList.m2354a(lVar._prev);
            }
        }
    }

    /* renamed from: b */
    public final void m2333b(@NotNull LockFreeLinkedListNode prev, @NotNull LockFreeLinkedListNode next) {
        Intrinsics.checkParameterIsNotNull(prev, "prev");
        Intrinsics.checkParameterIsNotNull(next, "next");
        boolean z = true;
        if (C7025as.m3837a()) {
            if (!(prev == this._prev)) {
                throw new AssertionError();
            }
        }
        if (C7025as.m3837a()) {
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
    public final Object m2323h() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).mo2031c(this);
        }
    }

    @NotNull
    /* renamed from: j */
    public final Object m2321j() {
        while (true) {
            Object obj = this._prev;
            if (obj instanceof Removed) {
                return obj;
            }
            if (obj != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) obj;
                if (lVar.m2323h() == this) {
                    return obj;
                }
                m2337a(lVar, (OpDescriptor) null);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        }
    }

    /* renamed from: b */
    public final boolean m2334b(@NotNull LockFreeLinkedListNode node, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        C7416e eVar = new C7416e(condition, node, node);
        while (true) {
            Object j = m2321j();
            if (j != null) {
                switch (((LockFreeLinkedListNode) j).m2339a(node, this, (AbstractC7414c) eVar)) {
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
    public final boolean m2341a(@NotNull LockFreeLinkedListNode node, @NotNull Function1<? super LockFreeLinkedListNode, Boolean> predicate, @NotNull Functions<Boolean> condition) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        Intrinsics.checkParameterIsNotNull(predicate, "predicate");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        C7416e eVar = new C7416e(condition, node, node);
        while (true) {
            Object j = m2321j();
            if (j != null) {
                LockFreeLinkedListNode lVar = (LockFreeLinkedListNode) j;
                if (!predicate.invoke(lVar).booleanValue()) {
                    return false;
                }
                switch (lVar.m2339a(node, this, (AbstractC7414c) eVar)) {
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
    public final void m2327e(LockFreeLinkedListNode lVar) {
        Object obj;
        do {
            obj = lVar._prev;
            if ((obj instanceof Removed) || m2323h() != lVar) {
                return;
            }
        } while (!f36079f.compareAndSet(lVar, obj, this));
        if (!(m2323h() instanceof Removed)) {
            return;
        }
        if (obj != null) {
            lVar.m2337a((LockFreeLinkedListNode) obj, (OpDescriptor) null);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* renamed from: f */
    private final LockFreeLinkedListNode m2326f() {
        Object obj;
        LockFreeLinkedListNode lVar;
        do {
            obj = this._prev;
            if (obj instanceof Removed) {
                return ((Removed) obj).f36125a;
            }
            if (obj == this) {
                lVar = m2314q();
            } else if (obj != null) {
                lVar = (LockFreeLinkedListNode) obj;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!f36079f.compareAndSet(this, obj, lVar.m2332c()));
        return (LockFreeLinkedListNode) obj;
    }
}
