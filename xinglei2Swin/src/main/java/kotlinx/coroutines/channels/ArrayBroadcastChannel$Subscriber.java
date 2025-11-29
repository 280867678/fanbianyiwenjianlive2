package kotlinx.coroutines.channels;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010'2\b\u0012\u0004\u0012\u00028\u00010(B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00028\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00068T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\bR\u0016\u0010\u0018\u001a\u00020\u00068T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0016\u0010\u0019\u001a\u00020\u00068T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\bR\u0016\u0010\u001a\u001a\u00020\u00068T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\bR$\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@FX\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00060\"j\u0002`#8\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lkotlinx/coroutines/channels/ArrayBroadcastChannel$Subscriber;", "E", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "broadcastChannel", "<init>", "(Lkotlinx/coroutines/channels/ArrayBroadcastChannel;)V", "", "checkOffer", "()Z", "needsToCheckOfferWithoutLock", "wasClosed", "", "onCancelIdempotent", "(Z)V", "", "peekUnderLock", "()Ljava/lang/Object;", "pollInternal", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/ArrayBroadcastChannel;", "isBufferAlwaysEmpty", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "", "value", "getSubHead", "()J", "setSubHead", "(J)V", "subHead", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "subLock", "Ljava/util/concurrent/locks/ReentrantLock;", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;"}, k = 1, mv = {1, 1, 16})
final class ArrayBroadcastChannel$Subscriber<E> extends AbstractChannel<E> implements ReceiveChannel<E> {
    private volatile long _subHead = 0;
    private final ArrayBroadcastChannel<E> broadcastChannel;
    private final ReentrantLock subLock = new ReentrantLock();

    protected boolean isBufferAlwaysEmpty() {
        return false;
    }

    public ArrayBroadcastChannel$Subscriber(@NotNull ArrayBroadcastChannel<E> arrayBroadcastChannel) {
        this.broadcastChannel = arrayBroadcastChannel;
    }

    public final long getSubHead() {
        return this._subHead;
    }

    public final void setSubHead(long j) {
        this._subHead = j;
    }

    protected boolean isBufferEmpty() {
        return getSubHead() >= ArrayBroadcastChannel.access$getTail$p(this.broadcastChannel);
    }

    protected boolean isBufferAlwaysFull() {
        throw new IllegalStateException("Should not be used".toString());
    }

    protected boolean isBufferFull() {
        throw new IllegalStateException("Should not be used".toString());
    }

    protected void onCancelIdempotent(boolean z) {
        if (z) {
            ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, null, this, 1, null);
            z = this.subLock;
            z.lock();
            try {
                setSubHead(ArrayBroadcastChannel.access$getTail$p(this.broadcastChannel));
                Unit unit = Unit.INSTANCE;
            } finally {
                z.unlock();
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean checkOffer() {
        /*
        r10 = this;
        r0 = 1;
        r1 = 0;
        r2 = 0;
    L_0x0003:
        r3 = r10.needsToCheckOfferWithoutLock();
        r4 = 0;
        if (r3 == 0) goto L_0x0075;
    L_0x000a:
        r3 = r10.subLock;
        r3 = r3.tryLock();
        if (r3 != 0) goto L_0x0013;
    L_0x0012:
        goto L_0x0075;
    L_0x0013:
        r3 = r10.peekUnderLock();	 Catch:{ all -> 0x006e }
        r5 = kotlinx.coroutines.channels.AbstractChannelKt.POLL_FAILED;	 Catch:{ all -> 0x006e }
        if (r3 != r5) goto L_0x0021;
    L_0x001b:
        r3 = r10.subLock;
        r3.unlock();
        goto L_0x0003;
    L_0x0021:
        r5 = r3 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x006e }
        if (r5 == 0) goto L_0x002e;
    L_0x0025:
        r4 = r3;
        r4 = (kotlinx.coroutines.channels.Closed) r4;	 Catch:{ all -> 0x006e }
    L_0x0028:
        r0 = r10.subLock;
        r0.unlock();
        goto L_0x0075;
    L_0x002e:
        r5 = r10.takeFirstReceiveOrPeekClosed();	 Catch:{ all -> 0x006e }
        if (r5 == 0) goto L_0x0028;
    L_0x0034:
        r6 = r5 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x006e }
        if (r6 == 0) goto L_0x0039;
    L_0x0038:
        goto L_0x0028;
    L_0x0039:
        r4 = r5.tryResumeReceive(r3, r4);	 Catch:{ all -> 0x006e }
        if (r4 == 0) goto L_0x001b;
    L_0x003f:
        r2 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED();	 Catch:{ all -> 0x006e }
        if (r2 == 0) goto L_0x0055;
    L_0x0045:
        r2 = kotlinx.coroutines.CancellableContinuationImplKt.RESUME_TOKEN;	 Catch:{ all -> 0x006e }
        if (r4 != r2) goto L_0x004b;
    L_0x0049:
        r2 = 1;
        goto L_0x004c;
    L_0x004b:
        r2 = 0;
    L_0x004c:
        if (r2 == 0) goto L_0x004f;
    L_0x004e:
        goto L_0x0055;
    L_0x004f:
        r0 = new java.lang.AssertionError;	 Catch:{ all -> 0x006e }
        r0.<init>();	 Catch:{ all -> 0x006e }
        throw r0;	 Catch:{ all -> 0x006e }
    L_0x0055:
        r6 = r10.getSubHead();	 Catch:{ all -> 0x006e }
        r8 = 1;
        r6 = r6 + r8;
        r10.setSubHead(r6);	 Catch:{ all -> 0x006e }
        r2 = r10.subLock;
        r2.unlock();
        if (r5 != 0) goto L_0x0069;
    L_0x0066:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0069:
        r5.completeResumeReceive(r3);
        r2 = 1;
        goto L_0x0003;
    L_0x006e:
        r0 = move-exception;
        r1 = r10.subLock;
        r1.unlock();
        throw r0;
    L_0x0075:
        if (r4 == 0) goto L_0x007c;
    L_0x0077:
        r0 = r4.closeCause;
        r10.close(r0);
    L_0x007c:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayBroadcastChannel$Subscriber.checkOffer():boolean");
    }

    @Nullable
    protected Object pollInternal() {
        Lock lock = this.subLock;
        lock.lock();
        try {
            Object obj;
            Closed closed;
            ArrayBroadcastChannel$Subscriber peekUnderLock = peekUnderLock();
            if (!(peekUnderLock instanceof Closed)) {
                if (peekUnderLock != AbstractChannelKt.POLL_FAILED) {
                    setSubHead(getSubHead() + 1);
                    obj = 1;
                    lock.unlock();
                    closed = (Closed) (peekUnderLock instanceof Closed ? null : peekUnderLock);
                    if (closed != null) {
                        close(closed.closeCause);
                    }
                    if (checkOffer()) {
                        obj = 1;
                    }
                    if (obj != null) {
                        ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, null, null, 3, null);
                    }
                    return peekUnderLock;
                }
            }
            obj = null;
            lock.unlock();
            if (peekUnderLock instanceof Closed) {
            }
            closed = (Closed) (peekUnderLock instanceof Closed ? null : peekUnderLock);
            if (closed != null) {
                close(closed.closeCause);
            }
            if (checkOffer()) {
                obj = 1;
            }
            if (obj != null) {
                ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, null, null, 3, null);
            }
            return peekUnderLock;
        } catch (Throwable th) {
            lock.unlock();
        }
    }

    @Nullable
    protected Object pollSelectInternal(@NotNull SelectInstance<?> selectInstance) {
        Lock lock = this.subLock;
        lock.lock();
        try {
            SelectInstance<?> peekUnderLock = peekUnderLock();
            Object obj = 1;
            Object obj2 = null;
            if (!(peekUnderLock instanceof Closed)) {
                if (peekUnderLock != AbstractChannelKt.POLL_FAILED) {
                    if (selectInstance.trySelect() == null) {
                        peekUnderLock = SelectKt.getALREADY_SELECTED();
                    } else {
                        setSubHead(getSubHead() + 1);
                        obj2 = 1;
                    }
                }
            }
            lock.unlock();
            Closed closed = (Closed) ((peekUnderLock instanceof Closed) == null ? null : peekUnderLock);
            if (closed != null) {
                close(closed.closeCause);
            }
            if (checkOffer() == null) {
                obj = obj2;
            }
            if (obj != null) {
                ArrayBroadcastChannel.updateHead$default(this.broadcastChannel, null, null, 3, null);
            }
            return peekUnderLock;
        } catch (Throwable th) {
            lock.unlock();
        }
    }

    private final boolean needsToCheckOfferWithoutLock() {
        if (getClosedForReceive() != null) {
            return false;
        }
        if (isBufferEmpty() && this.broadcastChannel.getClosedForReceive() == null) {
            return false;
        }
        return true;
    }

    private final Object peekUnderLock() {
        long subHead = getSubHead();
        Object closedForReceive = this.broadcastChannel.getClosedForReceive();
        if (subHead >= ArrayBroadcastChannel.access$getTail$p(this.broadcastChannel)) {
            if (closedForReceive == null) {
                closedForReceive = getClosedForReceive();
            }
            if (closedForReceive == null) {
                closedForReceive = AbstractChannelKt.POLL_FAILED;
            }
            return closedForReceive;
        }
        Object access$elementAt = ArrayBroadcastChannel.access$elementAt(this.broadcastChannel, subHead);
        Closed closedForReceive2 = getClosedForReceive();
        return closedForReceive2 != null ? closedForReceive2 : access$elementAt;
    }
}
