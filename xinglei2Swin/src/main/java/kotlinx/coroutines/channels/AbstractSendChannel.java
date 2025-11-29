package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.InlineList;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.LockFreeLinkedListNode.AddLastDesc;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u000005:\u0005bcdefB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u000e\u0012\u0002\b\u00030\rj\u0006\u0012\u0002\b\u0003`\u000e2\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u000e\u0012\u0002\b\u00030\rj\u0006\u0012\u0002\b\u0003`\u000e2\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\u00042\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010$\u001a\u00020\u001c2\u0018\u0010#\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u001c0!j\u0002`\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00172\u0006\u0010\f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J#\u0010.\u001a\u00020\u00172\u0006\u0010\f\u001a\u00028\u00002\n\u0010-\u001a\u0006\u0012\u0002\b\u00030,H\u0014¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u000200H\u0014¢\u0006\u0004\b1\u00102JX\u00108\u001a\u00020\u001c\"\u0004\b\u0001\u001032\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010,2\u0006\u0010\f\u001a\u00028\u00002(\u00107\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000106\u0012\u0006\u0012\u0004\u0018\u00010\u001704H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u001b\u0010\u0016\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010:J\u001d\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010;2\u0006\u0010\f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b<\u0010=J\u001b\u0010?\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b>\u0010:J\u001b\u0010@\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b@\u0010:J\u0017\u0010A\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010;H\u0014¢\u0006\u0004\bA\u0010BJ\u0011\u0010C\u001a\u0004\u0018\u00010\u0015H\u0004¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ#\u0010H\u001a\u00020\u001c*\u0006\u0012\u0002\b\u0003062\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002¢\u0006\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020E8T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010GR\u001c\u0010N\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001c\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\bO\u0010MR\u0016\u0010Q\u001a\u00020\u00068$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00068$@$X¤\u0004¢\u0006\u0006\u001a\u0004\bS\u0010RR\u0013\u0010T\u001a\u00020\u00068F@\u0006¢\u0006\u0006\u001a\u0004\bT\u0010RR\u0016\u0010U\u001a\u00020\u00068V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\bU\u0010RR\u0016\u0010V\u001a\u00020\u00068D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\bV\u0010RR%\u0010Z\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000050W8F@\u0006¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001c\u0010\\\u001a\u00020[8\u0004@\u0004X\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020E8B@\u0002X\u0004¢\u0006\u0006\u001a\u0004\b`\u0010G\u0002\u0004\n\u0002\b\u0019¨\u0006g"}, d2 = {"Lkotlinx/coroutines/channels/AbstractSendChannel;", "E", "<init>", "()V", "", "cause", "", "close", "(Ljava/lang/Throwable;)Z", "", "countQueueSize", "()I", "element", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "Lkotlinx/coroutines/internal/AddLastDesc;", "describeSendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/internal/LockFreeLinkedListNode$AddLastDesc;", "describeSendConflated", "Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "describeTryOffer", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/AbstractSendChannel$TryOfferDesc;", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/Closed;", "closed", "", "helpClose", "(Lkotlinx/coroutines/channels/Closed;)V", "helpCloseAndGetSendException", "(Lkotlinx/coroutines/channels/Closed;)Ljava/lang/Throwable;", "Lkotlin/Function1;", "Lkotlinx/coroutines/channels/Handler;", "handler", "invokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "invokeOnCloseHandler", "(Ljava/lang/Throwable;)V", "offer", "(Ljava/lang/Object;)Z", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "onClosedIdempotent", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V", "R", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectSend", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendBuffered", "(Ljava/lang/Object;)Lkotlinx/coroutines/channels/ReceiveOrClosed;", "sendFair$kotlinx_coroutines_core", "sendFair", "sendSuspend", "takeFirstReceiveOrPeekClosed", "()Lkotlinx/coroutines/channels/ReceiveOrClosed;", "takeFirstSendOrPeekClosed", "()Lkotlinx/coroutines/channels/Send;", "", "toString", "()Ljava/lang/String;", "helpCloseAndResumeWithSendException", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/channels/Closed;)V", "getBufferDebugString", "bufferDebugString", "getClosedForReceive", "()Lkotlinx/coroutines/channels/Closed;", "closedForReceive", "getClosedForSend", "closedForSend", "isBufferAlwaysFull", "()Z", "isBufferFull", "isClosedForSend", "isFull", "isFullImpl", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "onSend", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "queue", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueue", "()Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "getQueueDebugStateString", "queueDebugStateString", "SendBuffered", "SendBufferedDesc", "SendConflatedDesc", "SendSelect", "TryOfferDesc", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public abstract class AbstractSendChannel<E> implements SendChannel<E> {
    private static final AtomicReferenceFieldUpdater onCloseHandler$FU = AtomicReferenceFieldUpdater.newUpdater(AbstractSendChannel.class, Object.class, "onCloseHandler");
    private volatile Object onCloseHandler = null;
    @NotNull
    private final LockFreeLinkedListHead queue = new LockFreeLinkedListHead();

    @NotNull
    protected String getBufferDebugString() {
        return "";
    }

    protected abstract boolean isBufferAlwaysFull();

    protected abstract boolean isBufferFull();

    protected void onClosedIdempotent(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
    }

    @NotNull
    protected final LockFreeLinkedListHead getQueue() {
        return this.queue;
    }

    @NotNull
    protected Object offerInternal(E e) {
        ReceiveOrClosed takeFirstReceiveOrPeekClosed;
        Symbol tryResumeReceive;
        do {
            takeFirstReceiveOrPeekClosed = takeFirstReceiveOrPeekClosed();
            if (takeFirstReceiveOrPeekClosed == null) {
                return AbstractChannelKt.OFFER_FAILED;
            }
            tryResumeReceive = takeFirstReceiveOrPeekClosed.tryResumeReceive(e, null);
        } while (tryResumeReceive == null);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((tryResumeReceive == CancellableContinuationImplKt.RESUME_TOKEN ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        takeFirstReceiveOrPeekClosed.completeResumeReceive(e);
        return takeFirstReceiveOrPeekClosed.getOfferResult();
    }

    @NotNull
    protected Object offerSelectInternal(E e, @NotNull SelectInstance<?> selectInstance) {
        AtomicDesc describeTryOffer = describeTryOffer(e);
        selectInstance = selectInstance.performAtomicTrySelect(describeTryOffer);
        if (selectInstance != null) {
            return selectInstance;
        }
        ReceiveOrClosed receiveOrClosed = (ReceiveOrClosed) describeTryOffer.getResult();
        receiveOrClosed.completeResumeReceive(e);
        return receiveOrClosed.getOfferResult();
    }

    @Nullable
    protected final Closed<?> getClosedForSend() {
        LockFreeLinkedListNode prevNode = this.queue.getPrevNode();
        if (!(prevNode instanceof Closed)) {
            prevNode = null;
        }
        Closed<?> closed = (Closed) prevNode;
        if (closed == null) {
            return null;
        }
        helpClose(closed);
        return closed;
    }

    @Nullable
    protected final Closed<?> getClosedForReceive() {
        LockFreeLinkedListNode nextNode = this.queue.getNextNode();
        if (!(nextNode instanceof Closed)) {
            nextNode = null;
        }
        Closed<?> closed = (Closed) nextNode;
        if (closed == null) {
            return null;
        }
        helpClose(closed);
        return closed;
    }

    @Nullable
    protected final Send takeFirstSendOrPeekClosed() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        LockFreeLinkedListNode lockFreeLinkedListNode3 = this.queue;
        while (true) {
            Object next = lockFreeLinkedListNode3.getNext();
            if (next != null) {
                lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
                lockFreeLinkedListNode2 = null;
                if (lockFreeLinkedListNode != lockFreeLinkedListNode3) {
                    if (lockFreeLinkedListNode instanceof Send) {
                        if ((((Send) lockFreeLinkedListNode) instanceof Closed) && !lockFreeLinkedListNode.isRemoved()) {
                            break;
                        }
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode.removeOrNext();
                        if (lockFreeLinkedListNode2 == null) {
                            break;
                        }
                        lockFreeLinkedListNode2.helpRemovePrev();
                    } else {
                        break;
                    }
                }
                break;
                return (Send) lockFreeLinkedListNode2;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        lockFreeLinkedListNode2 = lockFreeLinkedListNode;
        return (Send) lockFreeLinkedListNode2;
    }

    @Nullable
    protected final ReceiveOrClosed<?> sendBuffered(E e) {
        LockFreeLinkedListNode lockFreeLinkedListNode = this.queue;
        LockFreeLinkedListNode abstractSendChannel$SendBuffered = new AbstractSendChannel$SendBuffered(e);
        do {
            e = lockFreeLinkedListNode.getPrevNode();
            if (e instanceof ReceiveOrClosed) {
                return (ReceiveOrClosed) e;
            }
        } while (e.addNext(abstractSendChannel$SendBuffered, lockFreeLinkedListNode) == null);
        return null;
    }

    @NotNull
    protected final AddLastDesc<?> describeSendBuffered(E e) {
        return new AbstractSendChannel$SendBufferedDesc(this.queue, e);
    }

    @NotNull
    protected final AddLastDesc<?> describeSendConflated(E e) {
        return new AbstractSendChannel$SendConflatedDesc(this.queue, e);
    }

    public final boolean isClosedForSend() {
        return getClosedForSend() != null;
    }

    public boolean isFull() {
        return isFullImpl();
    }

    protected final boolean isFullImpl() {
        return !(this.queue.getNextNode() instanceof ReceiveOrClosed) && isBufferFull();
    }

    @Nullable
    public final Object send(E e, @NotNull Continuation<? super Unit> continuation) {
        if (offerInternal(e) == AbstractChannelKt.OFFER_SUCCESS) {
            return Unit.INSTANCE;
        }
        e = sendSuspend(e, continuation);
        return e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? e : Unit.INSTANCE;
    }

    @Nullable
    public final Object sendFair$kotlinx_coroutines_core(E e, @NotNull Continuation<? super Unit> continuation) {
        if (offerInternal(e) == AbstractChannelKt.OFFER_SUCCESS) {
            e = YieldKt.yield(continuation);
            if (e == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return e;
            }
            return Unit.INSTANCE;
        }
        e = sendSuspend(e, continuation);
        return e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? e : Unit.INSTANCE;
    }

    public final boolean offer(E e) {
        e = offerInternal(e);
        if (e == AbstractChannelKt.OFFER_SUCCESS) {
            return true;
        }
        if (e == AbstractChannelKt.OFFER_FAILED) {
            e = getClosedForSend();
            if (e == null) {
                return null;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(helpCloseAndGetSendException(e));
        } else if (e instanceof Closed) {
            throw StackTraceRecoveryKt.recoverStackTrace(helpCloseAndGetSendException((Closed) e));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("offerInternal returned ");
            stringBuilder.append(e);
            throw new IllegalStateException(stringBuilder.toString().toString());
        }
    }

    private final Throwable helpCloseAndGetSendException(Closed<?> closed) {
        helpClose(closed);
        return closed.getSendException();
    }

    private final void helpCloseAndResumeWithSendException(@NotNull Continuation<?> continuation, Closed<?> closed) {
        helpClose(closed);
        closed = closed.getSendException();
        Companion companion = Result.Companion;
        continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(closed)));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    protected java.lang.Object enqueueSend(@org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.Send r5) {
        /*
        r4 = this;
        r0 = r4.isBufferAlwaysFull();
        if (r0 == 0) goto L_0x0018;
    L_0x0006:
        r0 = r4.queue;
    L_0x0008:
        r1 = r0.getPrevNode();
        r2 = r1 instanceof kotlinx.coroutines.channels.ReceiveOrClosed;
        if (r2 == 0) goto L_0x0011;
    L_0x0010:
        return r1;
    L_0x0011:
        r1 = r1.addNext(r5, r0);
        if (r1 == 0) goto L_0x0008;
    L_0x0017:
        goto L_0x0039;
    L_0x0018:
        r0 = r4.queue;
        r1 = new kotlinx.coroutines.channels.AbstractSendChannel$enqueueSend$$inlined$addLastIfPrevAndIf$1;
        r1.<init>(r5, r5, r4);
    L_0x001f:
        r2 = r0.getPrevNode();
        r3 = r2 instanceof kotlinx.coroutines.channels.ReceiveOrClosed;
        if (r3 == 0) goto L_0x0028;
    L_0x0027:
        return r2;
    L_0x0028:
        r2 = r2.tryCondAddNext(r5, r0, r1);
        r3 = 1;
        if (r2 == r3) goto L_0x0034;
    L_0x002f:
        r3 = 2;
        if (r2 == r3) goto L_0x0033;
    L_0x0032:
        goto L_0x001f;
    L_0x0033:
        r3 = 0;
    L_0x0034:
        if (r3 != 0) goto L_0x0039;
    L_0x0036:
        r5 = kotlinx.coroutines.channels.AbstractChannelKt.ENQUEUE_FAILED;
        return r5;
    L_0x0039:
        r5 = 0;
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.enqueueSend(kotlinx.coroutines.channels.Send):java.lang.Object");
    }

    public boolean close(@Nullable Throwable th) {
        boolean z;
        Closed closed = new Closed(th);
        LockFreeLinkedListNode lockFreeLinkedListNode = this.queue;
        LockFreeLinkedListNode prevNode;
        do {
            prevNode = lockFreeLinkedListNode.getPrevNode();
            z = true;
            if (((prevNode instanceof Closed) ^ 1) == 0) {
                z = false;
                break;
            }
        } while (!prevNode.addNext(closed, lockFreeLinkedListNode));
        if (!z) {
            LockFreeLinkedListNode prevNode2 = this.queue.getPrevNode();
            if (prevNode2 != null) {
                closed = (Closed) prevNode2;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Closed<*>");
            }
        }
        helpClose(closed);
        if (z) {
            invokeOnCloseHandler(th);
        }
        return z;
    }

    private final void invokeOnCloseHandler(Throwable th) {
        Object obj = this.onCloseHandler;
        if (obj != null) {
            Object obj2 = AbstractChannelKt.HANDLER_INVOKED;
            if (obj != obj2 && onCloseHandler$FU.compareAndSet(this, obj, obj2)) {
                ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj, 1)).invoke(th);
            }
        }
    }

    public void invokeOnClose(@NotNull Function1<? super Throwable, Unit> function1) {
        if (onCloseHandler$FU.compareAndSet(this, null, function1)) {
            Closed closedForSend = getClosedForSend();
            if (closedForSend != null && onCloseHandler$FU.compareAndSet(this, function1, AbstractChannelKt.HANDLER_INVOKED)) {
                function1.invoke(closedForSend.closeCause);
                return;
            }
            return;
        }
        function1 = this.onCloseHandler;
        if (function1 == AbstractChannelKt.HANDLER_INVOKED) {
            throw new IllegalStateException("Another handler was already registered and successfully invoked");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Another handler was already registered: ");
        stringBuilder.append(function1);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private final void helpClose(Closed<?> closed) {
        Object constructor-impl$default = InlineList.constructor-impl$default(null, 1, null);
        while (true) {
            LockFreeLinkedListNode prevNode = closed.getPrevNode();
            if (!(prevNode instanceof Receive)) {
                prevNode = null;
            }
            Receive receive = (Receive) prevNode;
            if (receive == null) {
                break;
            } else if (receive.remove()) {
                constructor-impl$default = InlineList.plus-impl(constructor-impl$default, receive);
            } else {
                receive.helpRemove();
            }
        }
        if (constructor-impl$default != null) {
            if (!(constructor-impl$default instanceof ArrayList)) {
                ((Receive) constructor-impl$default).resumeReceiveClosed(closed);
            } else if (constructor-impl$default != null) {
                ArrayList arrayList = (ArrayList) constructor-impl$default;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((Receive) arrayList.get(size)).resumeReceiveClosed(closed);
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<E> /* = java.util.ArrayList<E> */");
            }
        }
        onClosedIdempotent(closed);
    }

    @Nullable
    protected ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        LockFreeLinkedListNode lockFreeLinkedListNode2;
        LockFreeLinkedListNode lockFreeLinkedListNode3 = this.queue;
        while (true) {
            Object next = lockFreeLinkedListNode3.getNext();
            if (next != null) {
                lockFreeLinkedListNode = (LockFreeLinkedListNode) next;
                lockFreeLinkedListNode2 = null;
                if (lockFreeLinkedListNode != lockFreeLinkedListNode3) {
                    if (lockFreeLinkedListNode instanceof ReceiveOrClosed) {
                        if ((((ReceiveOrClosed) lockFreeLinkedListNode) instanceof Closed) && !lockFreeLinkedListNode.isRemoved()) {
                            break;
                        }
                        lockFreeLinkedListNode2 = lockFreeLinkedListNode.removeOrNext();
                        if (lockFreeLinkedListNode2 == null) {
                            break;
                        }
                        lockFreeLinkedListNode2.helpRemovePrev();
                    } else {
                        break;
                    }
                }
                break;
                return (ReceiveOrClosed) lockFreeLinkedListNode2;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        lockFreeLinkedListNode2 = lockFreeLinkedListNode;
        return (ReceiveOrClosed) lockFreeLinkedListNode2;
    }

    @NotNull
    protected final AbstractSendChannel$TryOfferDesc<E> describeTryOffer(E e) {
        return new AbstractSendChannel$TryOfferDesc(e, this.queue);
    }

    @NotNull
    public final SelectClause2<E, SendChannel<E>> getOnSend() {
        return new AbstractSendChannel$onSend$1(this);
    }

    private final <R> void registerSelectSend(SelectInstance<? super R> selectInstance, E e, Function2<? super SendChannel<? super E>, ? super Continuation<? super R>, ? extends Object> function2) {
        while (!selectInstance.isSelected()) {
            if (isFullImpl()) {
                Object abstractSendChannel$SendSelect = new AbstractSendChannel$SendSelect(e, this, selectInstance, function2);
                Object enqueueSend = enqueueSend(abstractSendChannel$SendSelect);
                if (enqueueSend == null) {
                    selectInstance.disposeOnSelect(abstractSendChannel$SendSelect);
                    return;
                } else if (enqueueSend instanceof Closed) {
                    throw StackTraceRecoveryKt.recoverStackTrace(helpCloseAndGetSendException((Closed) enqueueSend));
                } else if (enqueueSend != AbstractChannelKt.ENQUEUE_FAILED) {
                    if (!(enqueueSend instanceof Receive)) {
                        selectInstance = new StringBuilder();
                        selectInstance.append("enqueueSend returned ");
                        selectInstance.append(enqueueSend);
                        selectInstance.append(' ');
                        throw new IllegalStateException(selectInstance.toString().toString());
                    }
                }
            }
            E offerSelectInternal = offerSelectInternal(e, selectInstance);
            if (offerSelectInternal != SelectKt.getALREADY_SELECTED()) {
                if (offerSelectInternal != AbstractChannelKt.OFFER_FAILED) {
                    if (offerSelectInternal != AtomicKt.RETRY_ATOMIC) {
                        if (offerSelectInternal == AbstractChannelKt.OFFER_SUCCESS) {
                            UndispatchedKt.startCoroutineUnintercepted(function2, this, selectInstance.getCompletion());
                            return;
                        } else if ((offerSelectInternal instanceof Closed) != null) {
                            throw StackTraceRecoveryKt.recoverStackTrace(helpCloseAndGetSendException((Closed) offerSelectInternal));
                        } else {
                            selectInstance = new StringBuilder();
                            selectInstance.append("offerSelectInternal returned ");
                            selectInstance.append(offerSelectInternal);
                            throw new IllegalStateException(selectInstance.toString().toString());
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(DebugStringsKt.getClassSimpleName(this));
        stringBuilder.append('@');
        stringBuilder.append(DebugStringsKt.getHexAddress(this));
        stringBuilder.append('{');
        stringBuilder.append(getQueueDebugStateString());
        stringBuilder.append('}');
        stringBuilder.append(getBufferDebugString());
        return stringBuilder.toString();
    }

    private final String getQueueDebugStateString() {
        LockFreeLinkedListNode nextNode = this.queue.getNextNode();
        if (nextNode == this.queue) {
            return "EmptyQueue";
        }
        String lockFreeLinkedListNode;
        if (nextNode instanceof Closed) {
            lockFreeLinkedListNode = nextNode.toString();
        } else if (nextNode instanceof Receive) {
            lockFreeLinkedListNode = "ReceiveQueued";
        } else if (nextNode instanceof Send) {
            lockFreeLinkedListNode = "SendQueued";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("UNEXPECTED:");
            stringBuilder.append(nextNode);
            lockFreeLinkedListNode = stringBuilder.toString();
        }
        LockFreeLinkedListNode prevNode = this.queue.getPrevNode();
        if (prevNode != nextNode) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(lockFreeLinkedListNode);
            stringBuilder2.append(",queueSize=");
            stringBuilder2.append(countQueueSize());
            lockFreeLinkedListNode = stringBuilder2.toString();
            if (prevNode instanceof Closed) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(lockFreeLinkedListNode);
                stringBuilder2.append(",closedForSend=");
                stringBuilder2.append(prevNode);
                lockFreeLinkedListNode = stringBuilder2.toString();
            }
        }
        return lockFreeLinkedListNode;
    }

    private final int countQueueSize() {
        LockFreeLinkedListNode lockFreeLinkedListNode = this.queue;
        Object next = lockFreeLinkedListNode.getNext();
        if (next != null) {
            int i = 0;
            for (LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) next; (Intrinsics.areEqual(lockFreeLinkedListNode2, lockFreeLinkedListNode) ^ 1) != 0; lockFreeLinkedListNode2 = lockFreeLinkedListNode2.getNextNode()) {
                if (lockFreeLinkedListNode2 instanceof LockFreeLinkedListNode) {
                    i++;
                }
            }
            return i;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    final /* synthetic */ java.lang.Object sendSuspend(E r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
        r3 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5);
        r0 = kotlinx.coroutines.CancellableContinuationKt.getOrCreateCancellableContinuation(r0);
    L_0x0008:
        r1 = r3.isFullImpl();
        if (r1 == 0) goto L_0x004c;
    L_0x000e:
        r1 = new kotlinx.coroutines.channels.SendElement;
        r1.<init>(r4, r0);
        r2 = r3.enqueueSend(r1);
        if (r2 != 0) goto L_0x001d;
    L_0x0019:
        kotlinx.coroutines.CancellableContinuationKt.removeOnCancellation(r0, r1);
        goto L_0x006e;
    L_0x001d:
        r1 = r2 instanceof kotlinx.coroutines.channels.Closed;
        if (r1 == 0) goto L_0x0027;
    L_0x0021:
        r2 = (kotlinx.coroutines.channels.Closed) r2;
        r3.helpCloseAndResumeWithSendException(r0, r2);
        goto L_0x006e;
    L_0x0027:
        r1 = kotlinx.coroutines.channels.AbstractChannelKt.ENQUEUE_FAILED;
        if (r2 != r1) goto L_0x002c;
    L_0x002b:
        goto L_0x004c;
    L_0x002c:
        r1 = r2 instanceof kotlinx.coroutines.channels.Receive;
        if (r1 == 0) goto L_0x0031;
    L_0x0030:
        goto L_0x004c;
    L_0x0031:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "enqueueSend returned ";
        r4.append(r5);
        r4.append(r2);
        r4 = r4.toString();
        r5 = new java.lang.IllegalStateException;
        r4 = r4.toString();
        r5.<init>(r4);
        throw r5;
    L_0x004c:
        r1 = r3.offerInternal(r4);
        r2 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_SUCCESS;
        if (r1 != r2) goto L_0x0060;
    L_0x0054:
        r4 = kotlin.Unit.INSTANCE;
        r1 = kotlin.Result.Companion;
        r4 = kotlin.Result.constructor-impl(r4);
        r0.resumeWith(r4);
        goto L_0x006e;
    L_0x0060:
        r2 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_FAILED;
        if (r1 != r2) goto L_0x0065;
    L_0x0064:
        goto L_0x0008;
    L_0x0065:
        r4 = r1 instanceof kotlinx.coroutines.channels.Closed;
        if (r4 == 0) goto L_0x007c;
    L_0x0069:
        r1 = (kotlinx.coroutines.channels.Closed) r1;
        r3.helpCloseAndResumeWithSendException(r0, r1);
    L_0x006e:
        r4 = r0.getResult();
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r4 != r0) goto L_0x007b;
    L_0x0078:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5);
    L_0x007b:
        return r4;
    L_0x007c:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "offerInternal returned ";
        r4.append(r5);
        r4.append(r1);
        r4 = r4.toString();
        r5 = new java.lang.IllegalStateException;
        r4 = r4.toString();
        r5.<init>(r4);
        goto L_0x0098;
    L_0x0097:
        throw r5;
    L_0x0098:
        goto L_0x0097;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.AbstractSendChannel.sendSuspend(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
