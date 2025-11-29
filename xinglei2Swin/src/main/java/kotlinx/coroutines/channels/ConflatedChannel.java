package kotlinx.coroutines.channels;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0010\u0018\u0000 #*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001#B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0014\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0014J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0019J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00028\u00002\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0014¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tH\u0014J\n\u0010!\u001a\u0004\u0018\u00010\u0013H\u0014J\u0016\u0010\"\u001a\u0004\u0018\u00010\u00132\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0014R\u0014\u0010\u0004\u001a\u00020\u00058TX\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8DX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\t8DX\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\t8DX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\t8DX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\t8VX\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0012\u0010\u000f\u001a\u00060\u0010j\u0002`\u0011X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedChannel;", "E", "Lkotlinx/coroutines/channels/AbstractChannel;", "()V", "bufferDebugString", "", "getBufferDebugString", "()Ljava/lang/String;", "isBufferAlwaysEmpty", "", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "isEmpty", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "value", "", "enqueueReceiveInternal", "receive", "Lkotlinx/coroutines/channels/Receive;", "offerInternal", "element", "(Ljava/lang/Object;)Ljava/lang/Object;", "offerSelectInternal", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "onCancelIdempotent", "", "wasClosed", "pollInternal", "pollSelectInternal", "Companion", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public class ConflatedChannel<E> extends AbstractChannel<E> {
    private static final Companion Companion = new Companion();
    private static final Symbol EMPTY = new Symbol("EMPTY");
    private final ReentrantLock lock = new ReentrantLock();
    private Object value = EMPTY;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0002X\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedChannel$Companion;", "", "()V", "EMPTY", "Lkotlinx/coroutines/internal/Symbol;", "EMPTY$annotations", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    private static final class Companion {
        private static /* synthetic */ void EMPTY$annotations() {
        }

        private Companion() {
        }
    }

    protected final boolean isBufferAlwaysEmpty() {
        return false;
    }

    protected final boolean isBufferAlwaysFull() {
        return false;
    }

    protected final boolean isBufferFull() {
        return false;
    }

    protected final boolean isBufferEmpty() {
        return this.value == EMPTY;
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

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    protected java.lang.Object offerInternal(E r5) {
        /*
        r4 = this;
        r0 = r4.lock;
        r0.lock();
        r1 = r4.getClosedForSend();	 Catch:{ all -> 0x0069 }
        if (r1 == 0) goto L_0x000f;
    L_0x000b:
        r0.unlock();
        return r1;
    L_0x000f:
        r1 = r4.value;	 Catch:{ all -> 0x0069 }
        r2 = EMPTY;	 Catch:{ all -> 0x0069 }
        if (r1 != r2) goto L_0x0061;
    L_0x0015:
        r1 = r4.takeFirstReceiveOrPeekClosed();	 Catch:{ all -> 0x0069 }
        if (r1 == 0) goto L_0x0061;
    L_0x001b:
        r2 = r1 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x0069 }
        if (r2 == 0) goto L_0x0028;
    L_0x001f:
        if (r1 != 0) goto L_0x0024;
    L_0x0021:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0069 }
    L_0x0024:
        r0.unlock();
        return r1;
    L_0x0028:
        if (r1 != 0) goto L_0x002d;
    L_0x002a:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ all -> 0x0069 }
    L_0x002d:
        r2 = 0;
        r2 = r1.tryResumeReceive(r5, r2);	 Catch:{ all -> 0x0069 }
        if (r2 == 0) goto L_0x0015;
    L_0x0034:
        r3 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED();	 Catch:{ all -> 0x0069 }
        if (r3 == 0) goto L_0x004a;
    L_0x003a:
        r3 = kotlinx.coroutines.CancellableContinuationImplKt.RESUME_TOKEN;	 Catch:{ all -> 0x0069 }
        if (r2 != r3) goto L_0x0040;
    L_0x003e:
        r2 = 1;
        goto L_0x0041;
    L_0x0040:
        r2 = 0;
    L_0x0041:
        if (r2 == 0) goto L_0x0044;
    L_0x0043:
        goto L_0x004a;
    L_0x0044:
        r5 = new java.lang.AssertionError;	 Catch:{ all -> 0x0069 }
        r5.<init>();	 Catch:{ all -> 0x0069 }
        throw r5;	 Catch:{ all -> 0x0069 }
    L_0x004a:
        r2 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0069 }
        r0.unlock();
        if (r1 != 0) goto L_0x0054;
    L_0x0051:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0054:
        r1.completeResumeReceive(r5);
        if (r1 != 0) goto L_0x005c;
    L_0x0059:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x005c:
        r5 = r1.getOfferResult();
        return r5;
    L_0x0061:
        r4.value = r5;	 Catch:{ all -> 0x0069 }
        r5 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_SUCCESS;	 Catch:{ all -> 0x0069 }
        r0.unlock();
        return r5;
    L_0x0069:
        r5 = move-exception;
        r0.unlock();
        goto L_0x006f;
    L_0x006e:
        throw r5;
    L_0x006f:
        goto L_0x006e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ConflatedChannel.offerInternal(java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    protected java.lang.Object offerSelectInternal(E r4, @org.jetbrains.annotations.NotNull kotlinx.coroutines.selects.SelectInstance<?> r5) {
        /*
        r3 = this;
        r0 = r3.lock;
        r0.lock();
        r1 = r3.getClosedForSend();	 Catch:{ all -> 0x0086 }
        if (r1 == 0) goto L_0x000f;
    L_0x000b:
        r0.unlock();
        return r1;
    L_0x000f:
        r1 = r3.value;	 Catch:{ all -> 0x0086 }
        r2 = EMPTY;	 Catch:{ all -> 0x0086 }
        if (r1 != r2) goto L_0x0070;
    L_0x0015:
        r1 = r3.describeTryOffer(r4);	 Catch:{ all -> 0x0086 }
        r2 = r5.performAtomicTrySelect(r1);	 Catch:{ all -> 0x0086 }
        if (r2 != 0) goto L_0x003c;
    L_0x001f:
        r5 = r1.getResult();	 Catch:{ all -> 0x0086 }
        r5 = (kotlinx.coroutines.channels.ReceiveOrClosed) r5;	 Catch:{ all -> 0x0086 }
        r1 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0086 }
        r0.unlock();
        if (r5 != 0) goto L_0x002f;
    L_0x002c:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x002f:
        r5.completeResumeReceive(r4);
        if (r5 != 0) goto L_0x0037;
    L_0x0034:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0037:
        r4 = r5.getOfferResult();
        return r4;
    L_0x003c:
        r1 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_FAILED;	 Catch:{ all -> 0x0086 }
        if (r2 != r1) goto L_0x0041;
    L_0x0040:
        goto L_0x0070;
    L_0x0041:
        r1 = kotlinx.coroutines.internal.AtomicKt.RETRY_ATOMIC;	 Catch:{ all -> 0x0086 }
        if (r2 != r1) goto L_0x0046;
    L_0x0045:
        goto L_0x0015;
    L_0x0046:
        r4 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x0086 }
        if (r2 == r4) goto L_0x006c;
    L_0x004c:
        r4 = r2 instanceof kotlinx.coroutines.channels.Closed;	 Catch:{ all -> 0x0086 }
        if (r4 == 0) goto L_0x0051;
    L_0x0050:
        goto L_0x006c;
    L_0x0051:
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0086 }
        r4.<init>();	 Catch:{ all -> 0x0086 }
        r5 = "performAtomicTrySelect(describeTryOffer) returned ";
        r4.append(r5);	 Catch:{ all -> 0x0086 }
        r4.append(r2);	 Catch:{ all -> 0x0086 }
        r4 = r4.toString();	 Catch:{ all -> 0x0086 }
        r5 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0086 }
        r4 = r4.toString();	 Catch:{ all -> 0x0086 }
        r5.<init>(r4);	 Catch:{ all -> 0x0086 }
        throw r5;	 Catch:{ all -> 0x0086 }
    L_0x006c:
        r0.unlock();
        return r2;
    L_0x0070:
        r5 = r5.trySelect();	 Catch:{ all -> 0x0086 }
        if (r5 != 0) goto L_0x007e;
    L_0x0076:
        r4 = kotlinx.coroutines.selects.SelectKt.getALREADY_SELECTED();	 Catch:{ all -> 0x0086 }
        r0.unlock();
        return r4;
    L_0x007e:
        r3.value = r4;	 Catch:{ all -> 0x0086 }
        r4 = kotlinx.coroutines.channels.AbstractChannelKt.OFFER_SUCCESS;	 Catch:{ all -> 0x0086 }
        r0.unlock();
        return r4;
    L_0x0086:
        r4 = move-exception;
        r0.unlock();
        goto L_0x008c;
    L_0x008b:
        throw r4;
    L_0x008c:
        goto L_0x008b;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ConflatedChannel.offerSelectInternal(java.lang.Object, kotlinx.coroutines.selects.SelectInstance):java.lang.Object");
    }

    @Nullable
    protected Object pollInternal() {
        Lock lock = this.lock;
        lock.lock();
        try {
            Object closedForSend;
            if (this.value == EMPTY) {
                closedForSend = getClosedForSend();
                if (closedForSend == null) {
                    closedForSend = AbstractChannelKt.POLL_FAILED;
                }
                lock.unlock();
                return closedForSend;
            }
            closedForSend = this.value;
            this.value = EMPTY;
            Unit unit = Unit.INSTANCE;
            lock.unlock();
            return closedForSend;
        } catch (Throwable th) {
            lock.unlock();
        }
    }

    @Nullable
    protected Object pollSelectInternal(@NotNull SelectInstance<?> selectInstance) {
        Lock lock = this.lock;
        lock.lock();
        try {
            if (this.value == EMPTY) {
                selectInstance = getClosedForSend();
                if (selectInstance == null) {
                    selectInstance = AbstractChannelKt.POLL_FAILED;
                }
                lock.unlock();
                return selectInstance;
            } else if (selectInstance.trySelect() == null) {
                selectInstance = SelectKt.getALREADY_SELECTED();
                lock.unlock();
                return selectInstance;
            } else {
                selectInstance = this.value;
                this.value = EMPTY;
                Unit unit = Unit.INSTANCE;
                lock.unlock();
                return selectInstance;
            }
        } catch (Throwable th) {
            lock.unlock();
        }
    }

    protected void onCancelIdempotent(boolean z) {
        if (z) {
            Lock lock = this.lock;
            lock.lock();
            try {
                this.value = EMPTY;
                Unit unit = Unit.INSTANCE;
            } finally {
                lock.unlock();
            }
        }
        super.onCancelIdempotent(z);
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

    @NotNull
    protected String getBufferDebugString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(value=");
        stringBuilder.append(this.value);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}
