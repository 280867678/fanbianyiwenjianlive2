package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.LockFreeLinkedListNode.PrepareOp;
import kotlinx.coroutines.internal.LockFreeLinkedListNode.RemoveFirstDesc;
import kotlinx.coroutines.internal.LockFreeLinkedList_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0016\u0010\f\u001a\u0004\u0018\u00010\t2\n\u0010\r\u001a\u00060\u000ej\u0002`\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/channels/AbstractChannel$TryPollDesc;", "E", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "Lkotlinx/coroutines/channels/Send;", "Lkotlinx/coroutines/internal/RemoveFirstDesc;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "(Lkotlinx/coroutines/internal/LockFreeLinkedListHead;)V", "failure", "", "affected", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onPrepare", "prepareOp", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$PrepareOp;", "Lkotlinx/coroutines/internal/PrepareOp;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
protected final class AbstractChannel$TryPollDesc<E> extends RemoveFirstDesc<Send> {
    public AbstractChannel$TryPollDesc(@NotNull LockFreeLinkedListHead lockFreeLinkedListHead) {
        super(lockFreeLinkedListHead);
    }

    @Nullable
    protected Object failure(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        if (lockFreeLinkedListNode instanceof Closed) {
            return lockFreeLinkedListNode;
        }
        return (lockFreeLinkedListNode instanceof Send) == null ? AbstractChannelKt.POLL_FAILED : null;
    }

    @Nullable
    public Object onPrepare(@NotNull PrepareOp prepareOp) {
        LockFreeLinkedListNode lockFreeLinkedListNode = prepareOp.affected;
        if (lockFreeLinkedListNode != null) {
            prepareOp = ((Send) lockFreeLinkedListNode).tryResumeSend(prepareOp);
            if (prepareOp == null) {
                return LockFreeLinkedList_commonKt.REMOVE_PREPARED;
            }
            PrepareOp prepareOp2 = AtomicKt.RETRY_ATOMIC;
            if (prepareOp == prepareOp2) {
                return prepareOp2;
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                if ((prepareOp == CancellableContinuationImplKt.RESUME_TOKEN ? true : null) == null) {
                    throw new AssertionError();
                }
            }
            return null;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
    }
}
