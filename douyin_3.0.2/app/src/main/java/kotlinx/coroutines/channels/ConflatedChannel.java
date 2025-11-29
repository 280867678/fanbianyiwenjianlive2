package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.AbstractSendChannel;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflatedChannel.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002J\u0015\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00028\u00002\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0014¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u001b\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u001c"}, m3936d2 = {"Lkotlinx/coroutines/channels/ConflatedChannel;", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/AbstractChannel;", "()V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "conflatePreviousSendBuffered", "", "node", "Lkotlinx/coroutines/channels/AbstractSendChannel$SendBuffered;", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "onClosedIdempotent", "closed", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "sendConflated", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.v  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class ConflatedChannel<E> extends AbstractChannel<E> {
    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: a */
    protected final boolean mo3119a() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: b */
    protected final boolean mo3116b() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: s */
    protected final boolean mo3115s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: t */
    protected final boolean mo3114t() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: a */
    protected void mo3125a(@NotNull LockFreeLinkedListNode closed) {
        Intrinsics.checkParameterIsNotNull(closed, "closed");
        LockFreeLinkedListNode k = closed.m2321k();
        if (!(k instanceof AbstractSendChannel.C6003a)) {
            k = null;
        }
        AbstractSendChannel.C6003a<? extends E> aVar = (AbstractSendChannel.C6003a) k;
        if (aVar != null) {
            m3126a((AbstractSendChannel.C6003a) aVar);
        }
    }

    /* renamed from: g */
    private final ReceiveOrClosed<?> m3124g(E e) {
        LockFreeLinkedListNode lVar;
        AbstractSendChannel.C6003a<? extends E> aVar = new AbstractSendChannel.C6003a<>(e);
        LockFreeLinkedListHead r = m3557r();
        do {
            Object j = r.m2322j();
            if (j != null) {
                lVar = (LockFreeLinkedListNode) j;
                if (lVar instanceof ReceiveOrClosed) {
                    return (ReceiveOrClosed) lVar;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
            }
        } while (!lVar.m2341a(aVar, r));
        m3126a((AbstractSendChannel.C6003a) aVar);
        return null;
    }

    /* renamed from: a */
    private final void m3126a(AbstractSendChannel.C6003a<? extends E> aVar) {
        for (LockFreeLinkedListNode k = aVar.m2321k(); k instanceof AbstractSendChannel.C6003a; k = k.m2321k()) {
            if (!k.ap_()) {
                k.m2320l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3118a(E e) {
        ReceiveOrClosed<?> g;
        do {
            Object a = super.mo3118a((ConflatedChannel<E>) e);
            if (a == C6002b.f32028d) {
                return C6002b.f32028d;
            }
            if (a == C6002b.f32029e) {
                g = m3124g((ConflatedChannel<E>) e);
                if (g == null) {
                    return C6002b.f32028d;
                }
            } else if (a instanceof Closed) {
                return a;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + a).toString());
            }
        } while (!(g instanceof Closed));
        return g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e, @NotNull SelectInstance<?> select) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(select, "select");
        do {
            if (m3636d()) {
                obj = super.mo3117a((ConflatedChannel<E>) e, select);
            } else {
                obj = select.mo2077a((AtomicDesc) m3560d(e));
                if (obj == null) {
                    obj = C6002b.f32028d;
                }
            }
            if (obj == Select.m2073b()) {
                return Select.m2073b();
            }
            if (obj == C6002b.f32028d) {
                return C6002b.f32028d;
            }
        } while (obj == C6002b.f32029e);
        if (obj instanceof Closed) {
            return obj;
        }
        throw new IllegalStateException(("Invalid result " + obj).toString());
    }
}
