package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.selects.Select;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkedListChannel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u00002\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0014¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u0012"}, m3940d2 = {"Lkotlinx/coroutines/channels/LinkedListChannel;", ExifInterface.f6153em, "Lkotlinx/coroutines/channels/AbstractChannel;", "()V", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "offerInternal", "", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.y  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class LinkedListChannel<E> extends AbstractChannel<E> {
    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: a */
    protected final boolean mo3118a() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    /* renamed from: b */
    protected final boolean mo3115b() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: s */
    protected final boolean mo3114s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    /* renamed from: t */
    protected final boolean mo3113t() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3117a(E e) {
        ReceiveOrClosed<?> b;
        do {
            Object a = super.mo3117a((LinkedListChannel<E>) e);
            if (a == C7070b.f35546d) {
                return C7070b.f35546d;
            }
            if (a == C7070b.f35547e) {
                b = m3564b((LinkedListChannel<E>) e);
                if (b == null) {
                    return C7070b.f35546d;
                }
            } else if (a instanceof Closed) {
                return a;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + a).toString());
            }
        } while (!(b instanceof Closed));
        return b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.channels.AbstractSendChannel
    @NotNull
    /* renamed from: a */
    public Object mo3116a(E e, @NotNull SelectInstance<?> select) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(select, "select");
        do {
            if (m3635d()) {
                obj = super.mo3116a((LinkedListChannel<E>) e, select);
            } else {
                obj = select.mo2076a((AtomicDesc) m3561c(e));
                if (obj == null) {
                    obj = C7070b.f35546d;
                }
            }
            if (obj == Select.m2072b()) {
                return Select.m2072b();
            }
            if (obj == C7070b.f35546d) {
                return C7070b.f35546d;
            }
        } while (obj == C7070b.f35547e);
        if (obj instanceof Closed) {
            return obj;
        }
        throw new IllegalStateException(("Invalid result " + obj).toString());
    }
}
