package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.ConcurrentKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000K2\b\u0012\u0004\u0012\u00028\u00000L:\u0001IB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\r2\u000e\u0010\u0007\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0016¢\u0006\u0004\b\t\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00028\u00002\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b\"\u0010#J4\u0010'\u001a\u00020\r2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$H\u0010¢\u0006\u0004\b'\u0010(R\u001e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0)8\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020,8T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\u000600j\u0002`18\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106R$\u0010;\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\b8T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\b8T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=R$\u0010A\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u00028B@BX\u000e¢\u0006\f\u001a\u0004\b?\u00106\"\u0004\b@\u0010\u0005R2\u0010D\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$0Bj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000$`C8\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER$\u0010H\u001a\u00020\u00132\u0006\u00107\u001a\u00020\u00138B@BX\u000e¢\u0006\f\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010:¨\u0006J"}, d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "E", "", "capacity", "<init>", "(I)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "(Ljava/util/concurrent/CancellationException;)V", "cancelInternal", "checkSubOffers", "()V", "close", "", "computeMinHead", "()J", "index", "elementAt", "(J)Ljava/lang/Object;", "element", "", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "openSubscription", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "addSub", "removeSub", "updateHead", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;)V", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "bufferLock", "Ljava/util/concurrent/locks/ReentrantLock;", "I", "getCapacity", "()I", "value", "getHead", "setHead", "(J)V", "head", "isBufferAlwaysFull", "()Z", "isBufferFull", "getSize", "setSize", "size", "", "Lkotlinx/coroutines/internal/SubscribersList;", "subscribers", "Ljava/util/List;", "getTail", "setTail", "tail", "Subscriber", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractSendChannel;", "Lkotlinx/coroutines/channels/BroadcastChannel;"}, k = 1, mv = {1, 1, 16})
public final class ArrayBroadcastChannel<E> extends AbstractSendChannel<E> implements BroadcastChannel<E> {
    private volatile long _head;
    private volatile int _size;
    private volatile long _tail;
    private final Object[] buffer;
    private final ReentrantLock bufferLock;
    private final int capacity;
    private final List<ArrayBroadcastChannel$Subscriber<E>> subscribers;

    protected boolean isBufferAlwaysFull() {
        return false;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public ArrayBroadcastChannel(int i) {
        this.capacity = i;
        Object obj = 1;
        if (this.capacity < 1) {
            obj = null;
        }
        if (obj != null) {
            this.bufferLock = new ReentrantLock();
            this.buffer = new Object[this.capacity];
            this._head = 0;
            this._tail = 0;
            this._size = 0;
            this.subscribers = ConcurrentKt.subscriberList();
            return;
        }
        i = new StringBuilder();
        i.append("ArrayBroadcastChannel capacity must be at least 1, but ");
        i.append(this.capacity);
        i.append(" was specified");
        throw new IllegalArgumentException(i.toString().toString());
    }

    private final long getHead() {
        return this._head;
    }

    private final void setHead(long j) {
        this._head = j;
    }

    private final long getTail() {
        return this._tail;
    }

    private final void setTail(long j) {
        this._tail = j;
    }

    private final int getSize() {
        return this._size;
    }

    private final void setSize(int i) {
        this._size = i;
    }

    protected boolean isBufferFull() {
        return getSize() >= this.capacity;
    }

    @NotNull
    public ReceiveChannel<E> openSubscription() {
        ReceiveChannel arrayBroadcastChannel$Subscriber = new ArrayBroadcastChannel$Subscriber(this);
        updateHead$default(this, arrayBroadcastChannel$Subscriber, null, 2, null);
        return arrayBroadcastChannel$Subscriber;
    }

    public boolean close(@Nullable Throwable th) {
        if (super.close(th) == null) {
            return null;
        }
        checkSubOffers();
        return true;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(@Nullable Throwable th) {
        return cancelInternal(th);
    }

    public void cancel(@Nullable CancellationException cancellationException) {
        cancelInternal(cancellationException);
    }

    private final boolean cancelInternal(Throwable th) {
        boolean close = close(th);
        for (ArrayBroadcastChannel$Subscriber cancelInternal$kotlinx_coroutines_core : this.subscribers) {
            cancelInternal$kotlinx_coroutines_core.cancelInternal$kotlinx_coroutines_core(th);
        }
        return close;
    }

    @NotNull
    protected Object offerInternal(E e) {
        Lock lock = this.bufferLock;
        lock.lock();
        try {
            Object closedForSend = getClosedForSend();
            if (closedForSend != null) {
                return closedForSend;
            }
            closedForSend = getSize();
            if (closedForSend >= this.capacity) {
                e = AbstractChannelKt.OFFER_FAILED;
                lock.unlock();
                return e;
            }
            long tail = getTail();
            this.buffer[(int) (tail % ((long) this.capacity))] = e;
            closedForSend++;
            setSize(closedForSend);
            setTail(tail + 1);
            e = Unit.INSTANCE;
            lock.unlock();
            checkSubOffers();
            return AbstractChannelKt.OFFER_SUCCESS;
        } finally {
            lock.unlock();
        }
    }

    @NotNull
    protected Object offerSelectInternal(E e, @NotNull SelectInstance<?> selectInstance) {
        Lock lock = this.bufferLock;
        lock.lock();
        try {
            Object closedForSend = getClosedForSend();
            if (closedForSend != null) {
                return closedForSend;
            }
            closedForSend = getSize();
            if (closedForSend >= this.capacity) {
                e = AbstractChannelKt.OFFER_FAILED;
                lock.unlock();
                return e;
            } else if (selectInstance.trySelect() == null) {
                e = SelectKt.getALREADY_SELECTED();
                lock.unlock();
                return e;
            } else {
                long tail = getTail();
                this.buffer[(int) (tail % ((long) this.capacity))] = e;
                closedForSend++;
                setSize(closedForSend);
                setTail(tail + 1);
                e = Unit.INSTANCE;
                lock.unlock();
                checkSubOffers();
                return AbstractChannelKt.OFFER_SUCCESS;
            }
        } finally {
            lock.unlock();
        }
    }

    private final void checkSubOffers() {
        Object obj = null;
        Object obj2 = null;
        for (ArrayBroadcastChannel$Subscriber checkOffer : this.subscribers) {
            if (checkOffer.checkOffer()) {
                obj = 1;
            }
            obj2 = 1;
        }
        if (obj != null || r3 == null) {
            updateHead$default(this, null, null, 3, null);
        }
    }

    static /* synthetic */ void updateHead$default(ArrayBroadcastChannel arrayBroadcastChannel, ArrayBroadcastChannel$Subscriber arrayBroadcastChannel$Subscriber, ArrayBroadcastChannel$Subscriber arrayBroadcastChannel$Subscriber2, int i, Object obj) {
        if ((i & 1) != null) {
            arrayBroadcastChannel$Subscriber = null;
        }
        if ((i & 2) != 0) {
            arrayBroadcastChannel$Subscriber2 = null;
        }
        arrayBroadcastChannel.updateHead(arrayBroadcastChannel$Subscriber, arrayBroadcastChannel$Subscriber2);
    }

    private final void updateHead(ArrayBroadcastChannel$Subscriber<E> arrayBroadcastChannel$Subscriber, ArrayBroadcastChannel$Subscriber<E> arrayBroadcastChannel$Subscriber2) {
        while (true) {
            Lock lock = this.bufferLock;
            lock.lock();
            if (arrayBroadcastChannel$Subscriber != null) {
                arrayBroadcastChannel$Subscriber.setSubHead(getTail());
                boolean isEmpty = this.subscribers.isEmpty();
                this.subscribers.add(arrayBroadcastChannel$Subscriber);
                if (!isEmpty) {
                    break;
                }
            }
            if (arrayBroadcastChannel$Subscriber2 != null) {
                this.subscribers.remove(arrayBroadcastChannel$Subscriber2);
                if (getHead() != arrayBroadcastChannel$Subscriber2.getSubHead()) {
                    lock.unlock();
                    return;
                }
            }
            arrayBroadcastChannel$Subscriber = computeMinHead();
            long tail = getTail();
            long head = getHead();
            arrayBroadcastChannel$Subscriber = RangesKt.coerceAtMost(arrayBroadcastChannel$Subscriber, tail);
            if (arrayBroadcastChannel$Subscriber <= head) {
                lock.unlock();
                return;
            }
            try {
                int size = getSize();
                while (head < arrayBroadcastChannel$Subscriber) {
                    this.buffer[(int) (head % ((long) this.capacity))] = null;
                    Object obj = null;
                    Object obj2 = size >= this.capacity ? 1 : null;
                    head++;
                    setHead(head);
                    size--;
                    setSize(size);
                    if (obj2 != null) {
                        Symbol tryResumeSend;
                        Send takeFirstSendOrPeekClosed;
                        do {
                            takeFirstSendOrPeekClosed = takeFirstSendOrPeekClosed();
                            if (takeFirstSendOrPeekClosed == null) {
                                continue;
                            } else if (!(takeFirstSendOrPeekClosed instanceof Closed)) {
                                if (takeFirstSendOrPeekClosed == null) {
                                    Intrinsics.throwNpe();
                                }
                                tryResumeSend = takeFirstSendOrPeekClosed.tryResumeSend(null);
                            }
                        } while (tryResumeSend == null);
                        if (DebugKt.getASSERTIONS_ENABLED() != null) {
                            if (tryResumeSend == CancellableContinuationImplKt.RESUME_TOKEN) {
                                obj = 1;
                            }
                            if (obj == null) {
                                throw new AssertionError();
                            }
                        }
                        arrayBroadcastChannel$Subscriber = this.buffer;
                        arrayBroadcastChannel$Subscriber2 = (int) (tail % ((long) this.capacity));
                        if (takeFirstSendOrPeekClosed != null) {
                            arrayBroadcastChannel$Subscriber[arrayBroadcastChannel$Subscriber2] = takeFirstSendOrPeekClosed.getPollResult();
                            setSize(size + 1);
                            setTail(tail + 1);
                            arrayBroadcastChannel$Subscriber = Unit.INSTANCE;
                            lock.unlock();
                            if (takeFirstSendOrPeekClosed == null) {
                                Intrinsics.throwNpe();
                            }
                            takeFirstSendOrPeekClosed.completeResumeSend();
                            checkSubOffers();
                            arrayBroadcastChannel$Subscriber = null;
                            arrayBroadcastChannel$Subscriber2 = arrayBroadcastChannel$Subscriber;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.channels.Send");
                        }
                    }
                }
                lock.unlock();
                return;
            } finally {
                lock.unlock();
            }
        }
    }

    private final long computeMinHead() {
        long j = Long.MAX_VALUE;
        for (ArrayBroadcastChannel$Subscriber subHead : this.subscribers) {
            j = RangesKt.coerceAtMost(j, subHead.getSubHead());
        }
        return j;
    }

    private final E elementAt(long j) {
        return this.buffer[(int) (j % ((long) this.capacity))];
    }

    @NotNull
    protected String getBufferDebugString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(buffer:capacity=");
        stringBuilder.append(this.buffer.length);
        stringBuilder.append(",size=");
        stringBuilder.append(getSize());
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
