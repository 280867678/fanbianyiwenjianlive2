package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.channels.ValueOrClosed.Closed;
import kotlinx.coroutines.channels.ValueOrClosed.Companion;
import kotlinx.coroutines.internal.LockFreeLinkedListNode.PrepareOp;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016J\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00028\u0001¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016J!\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0018R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$ReceiveElement;", "E", "Lkotlinx/coroutines/channels/Receive;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "receiveMode", "", "(Lkotlinx/coroutines/CancellableContinuation;I)V", "completeResumeReceive", "", "value", "(Ljava/lang/Object;)V", "resumeReceiveClosed", "closed", "Lkotlinx/coroutines/channels/Closed;", "resumeValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "toString", "", "tryResumeReceive", "Lkotlinx/coroutines/internal/Symbol;", "otherOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "(Ljava/lang/Object;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;)Lkotlinx/coroutines/internal/Symbol;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
final class AbstractChannel$ReceiveElement<E> extends Receive<E> {
    @NotNull
    @JvmField
    public final CancellableContinuation<Object> cont;
    @JvmField
    public final int receiveMode;

    public AbstractChannel$ReceiveElement(@NotNull CancellableContinuation<Object> cancellableContinuation, int i) {
        this.cont = cancellableContinuation;
        this.receiveMode = i;
    }

    @Nullable
    public final Object resumeValue(E e) {
        if (this.receiveMode != 2) {
            return e;
        }
        Companion companion = ValueOrClosed.Companion;
        return new ValueOrClosed(ValueOrClosed.constructor-impl(e));
    }

    @Nullable
    public Symbol tryResumeReceive(E e, @Nullable PrepareOp prepareOp) {
        e = this.cont.tryResume(resumeValue(e), prepareOp != null ? prepareOp.desc : null);
        if (e == null) {
            return null;
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((e == CancellableContinuationImplKt.RESUME_TOKEN ? true : null) == null) {
                throw new AssertionError();
            }
        }
        if (prepareOp != null) {
            prepareOp.finishPrepare();
        }
        return CancellableContinuationImplKt.RESUME_TOKEN;
    }

    public void completeResumeReceive(E e) {
        this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
    }

    public void resumeReceiveClosed(@NotNull Closed<?> closed) {
        Result.Companion companion;
        if (this.receiveMode == 1 && closed.closeCause == null) {
            closed = this.cont;
            companion = Result.Companion;
            closed.resumeWith(Result.constructor-impl(null));
        } else if (this.receiveMode == 2) {
            r0 = this.cont;
            Companion companion2 = ValueOrClosed.Companion;
            closed = new ValueOrClosed(ValueOrClosed.constructor-impl(new Closed(closed.closeCause)));
            companion = Result.Companion;
            r0.resumeWith(Result.constructor-impl(closed));
        } else {
            r0 = this.cont;
            closed = closed.getReceiveException();
            companion = Result.Companion;
            r0.resumeWith(Result.constructor-impl(ResultKt.createFailure(closed)));
        }
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReceiveElement@");
        stringBuilder.append(DebugStringsKt.getHexAddress(this));
        stringBuilder.append("[receiveMode=");
        stringBuilder.append(this.receiveMode);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}
