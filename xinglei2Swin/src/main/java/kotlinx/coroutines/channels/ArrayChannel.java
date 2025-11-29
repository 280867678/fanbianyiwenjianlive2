package kotlinx.coroutines.channels;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u000009B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00028\u00002\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u0004\u0018\u00010\r2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0014¢\u0006\u0004\b\u001f\u0010 R\u001e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0019\u0010\u0003\u001a\u00020\u00028\u0006@\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010(R\u0016\u0010,\u001a\u00020\b8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\b8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\b.\u0010-R\u0016\u0010/\u001a\u00020\b8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\b/\u0010-R\u0016\u00100\u001a\u00020\b8D@\u0004X\u0004¢\u0006\u0006\u001a\u0004\b0\u0010-R\u0016\u00101\u001a\u00020\b8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0016\u00102\u001a\u00020\b8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b2\u0010-R\u0016\u00103\u001a\u00020\b8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b3\u0010-R\u001a\u00106\u001a\u000604j\u0002`58\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lkotlinx/coroutines/channels/ArrayChannel;", "E", "", "capacity", "<init>", "(I)V", "Lkotlinx/coroutines/channels/Receive;", "receive", "", "enqueueReceiveInternal", "(Lkotlinx/coroutines/channels/Receive;)Z", "Lkotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "currentSize", "", "ensureCapacity", "element", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "wasClosed", "onCancelIdempotent", "(Z)V", "pollInternal", "()Ljava/lang/Object;", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "I", "getCapacity", "()I", "head", "isBufferAlwaysEmpty", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "isClosedForReceive", "isEmpty", "isFull", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "kotlinx-coroutines-core", "Lkotlinx/coroutines/channels/AbstractChannel;"}, k = 1, mv = {1, 1, 16})
public class ArrayChannel<E> extends AbstractChannel<E> {
    private Object[] buffer;
    private final int capacity;
    private int head;
    private final ReentrantLock lock;
    private volatile int size;

    protected final boolean isBufferAlwaysEmpty() {
        return false;
    }

    protected final boolean isBufferAlwaysFull() {
        return false;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public ArrayChannel(int i) {
        this.capacity = i;
        Object obj = 1;
        if (this.capacity < 1) {
            obj = null;
        }
        if (obj != null) {
            this.lock = new ReentrantLock();
            this.buffer = new Object[Math.min(this.capacity, 8)];
            this.size = 0;
            return;
        }
        i = new StringBuilder();
        i.append("ArrayChannel capacity must be at least 1, but ");
        i.append(this.capacity);
        i.append(" was specified");
        throw new IllegalArgumentException(i.toString().toString());
    }

    protected final boolean isBufferEmpty() {
        return this.size == 0;
    }

    protected final boolean isBufferFull() {
        return this.size == this.capacity;
    }

    public boolean isFull() {
        Lock lock = this.lock;
        lock.lock();
        try {
            boolean isFullImpl = isFullImpl();
            return isFullImpl;
        } finally {
            lock.unlock();
        }
    }

    public boolean isEmpty() {
        Lock lock = this.lock;
        lock.lock();
        try {
            boolean isEmptyImpl = isEmptyImpl();
            return isEmptyImpl;
        } finally {
            lock.unlock();
        }
    }

    public boolean isClosedForReceive() {
        Lock lock = this.lock;
        lock.lock();
        try {
            boolean isClosedForReceive = super.isClosedForReceive();
            return isClosedForReceive;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    protected java.lang.Object offerInternal(E r6) {
        /*
        r5 = this;
        r0 = r5.lock;
        r0.lock();
        r1 = r5.size;	 Catch:{ all -> 0x0085 }
        r2 = r5.getClosedForSend();	 Catch:{ all -> 0x0085 }
        if (r2 == 0) goto L_0x0011;
    L_0x000d:
        r0.unlock();
        return r2;
    L_0x0011:
        r2 = r5.capacity;	 Catch:{ all -> 0x0085 }
        if (r1 >= r2) goto L_0x007f;
    L_0x0015:
        r2 = r1 + 1;
        r5.size = r2;	 Catch:{ all -> 0x0085 }
        if (r1 != 0) goto L_0x006b;
    L_0x001b:
        r2 = r5.takeFirstReceiveOrPeekClosed();	 Catch:{ all -> 0x0085 }
        if (r2 == 0) goto L_0x006b;
    L_0x0021:
        r3 = r2 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x0085 }
        if (r3 == 0) goto L_0x0030;
    L_0x0025:
        r5.size = r1;	 Catch:{ all -> 0x0085 }
        if (r2 != 0) goto L_0x002c;
    L_0x0029:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0085 }
    L_0x002c:
        r0.unlock();
        return r2;
    L_0x0030:
        if (r2 != 0) goto L_0x0035;
    L_0x0032:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0085 }
    L_0x0035:
        r3 = 0;
        r3 = r2.tryResumeReceive(r6, r3);	 Catch:{ all -> 0x0085 }
        if (r3 == 0) goto L_0x001b;
    L_0x003c:
        r4 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED();	 Catch:{ all -> 0x0085 }
        if (r4 == 0) goto L_0x0052;
    L_0x0042:
        r4 = kotlinx.coroutines.CancellableContinuationImplKt.RESUME_TOKEN;	 Catch:{ all -> 0x0085 }
        if (r3 != r4) goto L_0x0048;
    L_0x0046:
        r3 = 1;
        goto L_0x0049;
    L_0x0048:
        r3 = 0;
    L_0x0049:
        if (r3 == 0) goto L_0x004c;
    L_0x004b:
        goto L_0x0052;
    L_0x004c:
        r6 = new java.lang.AssertionError;	 Catch:{ all -> 0x0085 }
        r6.<init>();	 Catch:{ all -> 0x0085 }
        throw r6;	 Catch:{ all -> 0x0085 }
    L_0x0052:
        r5.size = r1;	 Catch:{ all -> 0x0085 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0085 }
        r0.unlock();
        if (r2 != 0) goto L_0x005e;
    L_0x005b:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x005e:
        r2.completeResumeReceive(r6);
        if (r2 != 0) goto L_0x0066;
    L_0x0063:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0066:
        r6 = r2.getOfferResult();
        return r6;
    L_0x006b:
        r5.ensureCapacity(r1);	 Catch:{ all -> 0x0085 }
        r2 = r5.buffer;	 Catch:{ all -> 0x0085 }
        r3 = r5.head;	 Catch:{ all -> 0x0085 }
        r3 = r3 + r1;
        r1 = r5.buffer;	 Catch:{ all -> 0x0085 }
        r1 = r1.length;	 Catch:{ all -> 0x0085 }
        r3 = r3 % r1;
        r2[r3] = r6;	 Catch:{ all -> 0x0085 }
        r6 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_SUCCESS;	 Catch:{ all -> 0x0085 }
        r0.unlock();
        return r6;
    L_0x007f:
        r6 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_FAILED;	 Catch:{ all -> 0x0085 }
        r0.unlock();
        return r6;
    L_0x0085:
        r6 = move-exception;
        r0.unlock();
        goto L_0x008b;
    L_0x008a:
        throw r6;
    L_0x008b:
        goto L_0x008a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayChannel.offerInternal(java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    protected java.lang.Object offerSelectInternal(E r5, @org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<?> r6) {
        /*
        r4 = this;
        r0 = r4.lock;
        r0.lock();
        r1 = r4.size;	 Catch:{ all -> 0x00a4 }
        r2 = r4.getClosedForSend();	 Catch:{ all -> 0x00a4 }
        if (r2 == 0) goto L_0x0011;
    L_0x000d:
        r0.unlock();
        return r2;
    L_0x0011:
        r2 = r4.capacity;	 Catch:{ all -> 0x00a4 }
        if (r1 >= r2) goto L_0x009e;
    L_0x0015:
        r2 = r1 + 1;
        r4.size = r2;	 Catch:{ all -> 0x00a4 }
        if (r1 != 0) goto L_0x007a;
    L_0x001b:
        r2 = r4.describeTryOffer(r5);	 Catch:{ all -> 0x00a4 }
        r3 = r6.performAtomicTrySelect(r2);	 Catch:{ all -> 0x00a4 }
        if (r3 != 0) goto L_0x0044;
    L_0x0025:
        r4.size = r1;	 Catch:{ all -> 0x00a4 }
        r6 = r2.getResult();	 Catch:{ all -> 0x00a4 }
        r6 = (kotlinx.coroutines.channels.ReceiveOrClosed) r6;	 Catch:{ all -> 0x00a4 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00a4 }
        r0.unlock();
        if (r6 != 0) goto L_0x0037;
    L_0x0034:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0037:
        r6.completeResumeReceive(r5);
        if (r6 != 0) goto L_0x003f;
    L_0x003c:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x003f:
        r5 = r6.getOfferResult();
        return r5;
    L_0x0044:
        r2 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_FAILED;	 Catch:{ all -> 0x00a4 }
        if (r3 != r2) goto L_0x0049;
    L_0x0048:
        goto L_0x007a;
    L_0x0049:
        r2 = kotlinx.coroutines.internal.AtomicKt.RETRY_ATOMIC;	 Catch:{ all -> 0x00a4 }
        if (r3 != r2) goto L_0x004e;
    L_0x004d:
        goto L_0x001b;
    L_0x004e:
        r5 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x00a4 }
        if (r3 == r5) goto L_0x0074;
    L_0x0054:
        r5 = r3 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x00a4 }
        if (r5 == 0) goto L_0x0059;
    L_0x0058:
        goto L_0x0074;
    L_0x0059:
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a4 }
        r5.<init>();	 Catch:{ all -> 0x00a4 }
        r6 = "performAtomicTrySelect(describeTryOffer) returned ";
        r5.append(r6);	 Catch:{ all -> 0x00a4 }
        r5.append(r3);	 Catch:{ all -> 0x00a4 }
        r5 = r5.toString();	 Catch:{ all -> 0x00a4 }
        r6 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x00a4 }
        r5 = r5.toString();	 Catch:{ all -> 0x00a4 }
        r6.<init>(r5);	 Catch:{ all -> 0x00a4 }
        throw r6;	 Catch:{ all -> 0x00a4 }
    L_0x0074:
        r4.size = r1;	 Catch:{ all -> 0x00a4 }
        r0.unlock();
        return r3;
    L_0x007a:
        r6 = r6.trySelect();	 Catch:{ all -> 0x00a4 }
        if (r6 != 0) goto L_0x008a;
    L_0x0080:
        r4.size = r1;	 Catch:{ all -> 0x00a4 }
        r5 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x00a4 }
        r0.unlock();
        return r5;
    L_0x008a:
        r4.ensureCapacity(r1);	 Catch:{ all -> 0x00a4 }
        r6 = r4.buffer;	 Catch:{ all -> 0x00a4 }
        r2 = r4.head;	 Catch:{ all -> 0x00a4 }
        r2 = r2 + r1;
        r1 = r4.buffer;	 Catch:{ all -> 0x00a4 }
        r1 = r1.length;	 Catch:{ all -> 0x00a4 }
        r2 = r2 % r1;
        r6[r2] = r5;	 Catch:{ all -> 0x00a4 }
        r5 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_SUCCESS;	 Catch:{ all -> 0x00a4 }
        r0.unlock();
        return r5;
    L_0x009e:
        r5 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_FAILED;	 Catch:{ all -> 0x00a4 }
        r0.unlock();
        return r5;
    L_0x00a4:
        r5 = move-exception;
        r0.unlock();
        goto L_0x00aa;
    L_0x00a9:
        throw r5;
    L_0x00aa:
        goto L_0x00a9;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayChannel.offerSelectInternal(java.lang.Object, kotlinx.coroutines.selects.SelectInstance):java.lang.Object");
    }

    @Nullable
    protected Object enqueueSend(@NotNull Send send) {
        Lock lock = this.lock;
        lock.lock();
        try {
            send = super.enqueueSend(send);
            return send;
        } finally {
            lock.unlock();
        }
    }

    private final void ensureCapacity(int i) {
        Object[] objArr = this.buffer;
        if (i >= objArr.length) {
            objArr = new Object[Math.min(objArr.length * 2, this.capacity)];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr2 = this.buffer;
                objArr[i2] = objArr2[(this.head + i2) % objArr2.length];
            }
            this.buffer = objArr;
            this.head = 0;
        }
    }

    @Nullable
    protected Object pollInternal() {
        Lock lock = this.lock;
        lock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object closedForSend = getClosedForSend();
                if (closedForSend == null) {
                    closedForSend = AbstractChannelKt.POLL_FAILED;
                }
                lock.unlock();
                return closedForSend;
            }
            Send send;
            Object obj = this.buffer[this.head];
            this.buffer[this.head] = null;
            this.size = i - 1;
            Object obj2 = AbstractChannelKt.POLL_FAILED;
            Object obj3 = null;
            if (i == this.capacity) {
                Send takeFirstSendOrPeekClosed;
                Symbol tryResumeSend;
                send = null;
                while (true) {
                    takeFirstSendOrPeekClosed = takeFirstSendOrPeekClosed();
                    if (takeFirstSendOrPeekClosed == null) {
                        break;
                    }
                    if (takeFirstSendOrPeekClosed == null) {
                        Intrinsics.throwNpe();
                    }
                    tryResumeSend = takeFirstSendOrPeekClosed.tryResumeSend(null);
                    if (tryResumeSend != null) {
                        break;
                    }
                    send = takeFirstSendOrPeekClosed;
                }
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    if (tryResumeSend == CancellableContinuationImplKt.RESUME_TOKEN) {
                        obj3 = 1;
                    }
                    if (obj3 == null) {
                        throw new AssertionError();
                    }
                }
                if (takeFirstSendOrPeekClosed == null) {
                    Intrinsics.throwNpe();
                }
                obj2 = takeFirstSendOrPeekClosed.getPollResult();
                send = takeFirstSendOrPeekClosed;
                obj3 = 1;
            } else {
                send = null;
            }
            if (!(obj2 == AbstractChannelKt.POLL_FAILED || (obj2 instanceof Closed))) {
                this.size = i;
                this.buffer[(this.head + i) % this.buffer.length] = obj2;
            }
            this.head = (this.head + 1) % this.buffer.length;
            Unit unit = Unit.INSTANCE;
            lock.unlock();
            if (obj3 != null) {
                if (send == null) {
                    Intrinsics.throwNpe();
                }
                send.completeResumeSend();
            }
            return obj;
        } catch (Throwable th) {
            lock.unlock();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    protected java.lang.Object pollSelectInternal(@org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<?> r9) {
        /*
        r8 = this;
        r0 = r8.lock;
        r0.lock();
        r1 = r8.size;	 Catch:{ all -> 0x00d0 }
        if (r1 != 0) goto L_0x0016;
    L_0x0009:
        r9 = r8.getClosedForSend();	 Catch:{ all -> 0x00d0 }
        if (r9 == 0) goto L_0x0010;
    L_0x000f:
        goto L_0x0012;
    L_0x0010:
        r9 = kotlinx.coroutines.channels.AbstractChannelKt.POLL_FAILED;	 Catch:{ all -> 0x00d0 }
    L_0x0012:
        r0.unlock();
        return r9;
    L_0x0016:
        r2 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r3 = r8.head;	 Catch:{ all -> 0x00d0 }
        r2 = r2[r3];	 Catch:{ all -> 0x00d0 }
        r3 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r4 = r8.head;	 Catch:{ all -> 0x00d0 }
        r5 = 0;
        r3[r4] = r5;	 Catch:{ all -> 0x00d0 }
        r3 = r1 + -1;
        r8.size = r3;	 Catch:{ all -> 0x00d0 }
        r3 = kotlinx.coroutines.channels.AbstractChannelKt.POLL_FAILED;	 Catch:{ all -> 0x00d0 }
        r4 = r8.capacity;	 Catch:{ all -> 0x00d0 }
        r6 = 1;
        if (r1 != r4) goto L_0x008a;
    L_0x002e:
        r4 = r8.describeTryPoll();	 Catch:{ all -> 0x00d0 }
        r7 = r9.performAtomicTrySelect(r4);	 Catch:{ all -> 0x00d0 }
        if (r7 != 0) goto L_0x004a;
    L_0x0038:
        r3 = r4.getResult();	 Catch:{ all -> 0x00d0 }
        r5 = r3;
        r5 = (kotlinx.coroutines.channels.Send) r5;	 Catch:{ all -> 0x00d0 }
        if (r5 != 0) goto L_0x0044;
    L_0x0041:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x00d0 }
    L_0x0044:
        r3 = r5.getPollResult();	 Catch:{ all -> 0x00d0 }
    L_0x0048:
        r4 = 1;
        goto L_0x008b;
    L_0x004a:
        r4 = kotlinx.coroutines.channels.AbstractChannelKt.POLL_FAILED;	 Catch:{ all -> 0x00d0 }
        if (r7 != r4) goto L_0x004f;
    L_0x004e:
        goto L_0x008a;
    L_0x004f:
        r4 = kotlinx.coroutines.internal.AtomicKt.RETRY_ATOMIC;	 Catch:{ all -> 0x00d0 }
        if (r7 != r4) goto L_0x0054;
    L_0x0053:
        goto L_0x002e;
    L_0x0054:
        r3 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x00d0 }
        if (r7 != r3) goto L_0x0066;
    L_0x005a:
        r8.size = r1;	 Catch:{ all -> 0x00d0 }
        r9 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r1 = r8.head;	 Catch:{ all -> 0x00d0 }
        r9[r1] = r2;	 Catch:{ all -> 0x00d0 }
        r0.unlock();
        return r7;
    L_0x0066:
        r3 = r7 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x00d0 }
        if (r3 == 0) goto L_0x006f;
    L_0x006a:
        r5 = r7;
        r5 = (kotlinx.coroutines.channels.Send) r5;	 Catch:{ all -> 0x00d0 }
        r3 = r7;
        goto L_0x0048;
    L_0x006f:
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00d0 }
        r9.<init>();	 Catch:{ all -> 0x00d0 }
        r1 = "performAtomicTrySelect(describeTryOffer) returned ";
        r9.append(r1);	 Catch:{ all -> 0x00d0 }
        r9.append(r7);	 Catch:{ all -> 0x00d0 }
        r9 = r9.toString();	 Catch:{ all -> 0x00d0 }
        r1 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x00d0 }
        r9 = r9.toString();	 Catch:{ all -> 0x00d0 }
        r1.<init>(r9);	 Catch:{ all -> 0x00d0 }
        throw r1;	 Catch:{ all -> 0x00d0 }
    L_0x008a:
        r4 = 0;
    L_0x008b:
        r7 = kotlinx.coroutines.channels.AbstractChannelKt.POLL_FAILED;	 Catch:{ all -> 0x00d0 }
        if (r3 == r7) goto L_0x00a1;
    L_0x008f:
        r7 = r3 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x00d0 }
        if (r7 != 0) goto L_0x00a1;
    L_0x0093:
        r8.size = r1;	 Catch:{ all -> 0x00d0 }
        r9 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r7 = r8.head;	 Catch:{ all -> 0x00d0 }
        r7 = r7 + r1;
        r1 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r1 = r1.length;	 Catch:{ all -> 0x00d0 }
        r7 = r7 % r1;
        r9[r7] = r3;	 Catch:{ all -> 0x00d0 }
        goto L_0x00b7;
    L_0x00a1:
        r9 = r9.trySelect();	 Catch:{ all -> 0x00d0 }
        if (r9 != 0) goto L_0x00b7;
    L_0x00a7:
        r8.size = r1;	 Catch:{ all -> 0x00d0 }
        r9 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r1 = r8.head;	 Catch:{ all -> 0x00d0 }
        r9[r1] = r2;	 Catch:{ all -> 0x00d0 }
        r9 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x00d0 }
        r0.unlock();
        return r9;
    L_0x00b7:
        r9 = r8.head;	 Catch:{ all -> 0x00d0 }
        r9 = r9 + r6;
        r1 = r8.buffer;	 Catch:{ all -> 0x00d0 }
        r1 = r1.length;	 Catch:{ all -> 0x00d0 }
        r9 = r9 % r1;
        r8.head = r9;	 Catch:{ all -> 0x00d0 }
        r9 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x00d0 }
        r0.unlock();
        if (r4 == 0) goto L_0x00cf;
    L_0x00c7:
        if (r5 != 0) goto L_0x00cc;
    L_0x00c9:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00cc:
        r5.completeResumeSend();
    L_0x00cf:
        return r2;
    L_0x00d0:
        r9 = move-exception;
        r0.unlock();
        goto L_0x00d6;
    L_0x00d5:
        throw r9;
    L_0x00d6:
        goto L_0x00d5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ArrayChannel.pollSelectInternal(kotlinx.coroutines.selects.SelectInstance):java.lang.Object");
    }

    protected boolean enqueueReceiveInternal(@NotNull Receive<? super E> receive) {
        Lock lock = this.lock;
        lock.lock();
        try {
            receive = super.enqueueReceiveInternal(receive);
            return receive;
        } finally {
            lock.unlock();
        }
    }

    protected void onCancelIdempotent(boolean z) {
        if (z) {
            Lock lock = this.lock;
            lock.lock();
            try {
                int i = this.size;
                for (int i2 = 0; i2 < i; i2++) {
                    this.buffer[this.head] = Integer.valueOf(0);
                    this.head = (this.head + 1) % this.buffer.length;
                }
                this.size = 0;
                Unit unit = Unit.INSTANCE;
            } finally {
                lock.unlock();
            }
        }
        super.onCancelIdempotent(z);
    }

    @NotNull
    protected String getBufferDebugString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(buffer:capacity=");
        stringBuilder.append(this.capacity);
        stringBuilder.append(",size=");
        stringBuilder.append(this.size);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
