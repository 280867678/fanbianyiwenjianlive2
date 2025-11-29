package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Result.Companion;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.internal.SegmentQueue;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00020\u001d2\b\u0012\u0004\u0012\u00020\u000e0\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00018V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001b\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addToQueueAndSuspend", "incPermits", "()I", "", "id", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "prev", "newSegment", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", "release", "()V", "resumeNextFromQueue$kotlinx_coroutines_core", "resumeNextFromQueue", "", "tryAcquire", "()Z", "getAvailablePermits", "availablePermits", "I", "kotlinx-coroutines-core", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlinx/coroutines/internal/SegmentQueue;"}, k = 1, mv = {1, 1, 16})
final class SemaphoreImpl extends SegmentQueue<SemaphoreSegment> implements Semaphore {
    private static final AtomicIntegerFieldUpdater _availablePermits$FU;
    private static final AtomicLongFieldUpdater deqIdx$FU;
    static final AtomicLongFieldUpdater enqIdx$FU;
    private volatile int _availablePermits;
    private volatile long deqIdx;
    volatile long enqIdx;
    private final int permits;

    static {
        Class cls = SemaphoreImpl.class;
        _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_availablePermits");
        enqIdx$FU = AtomicLongFieldUpdater.newUpdater(cls, "enqIdx");
        deqIdx$FU = AtomicLongFieldUpdater.newUpdater(cls, "deqIdx");
    }

    public SemaphoreImpl(int i, int i2) {
        this.permits = i;
        Object obj = 1;
        if ((this.permits > 0 ? 1 : 0) != 0) {
            i = this.permits;
            if (i2 >= 0) {
                if (i >= i2) {
                    if (obj == null) {
                        this._availablePermits = this.permits - i2;
                        this.enqIdx = 0;
                        this.deqIdx = 0;
                        return;
                    }
                    i = new StringBuilder();
                    i.append("The number of acquired permits should be in 0..");
                    i.append(this.permits);
                    throw new IllegalArgumentException(i.toString().toString());
                }
            }
            obj = null;
            if (obj == null) {
                i = new StringBuilder();
                i.append("The number of acquired permits should be in 0..");
                i.append(this.permits);
                throw new IllegalArgumentException(i.toString().toString());
            }
            this._availablePermits = this.permits - i2;
            this.enqIdx = 0;
            this.deqIdx = 0;
            return;
        }
        i = new StringBuilder();
        i.append("Semaphore should have at least 1 permit, but had ");
        i.append(this.permits);
        throw new IllegalArgumentException(i.toString().toString());
    }

    @NotNull
    public SemaphoreSegment newSegment(long j, @Nullable SemaphoreSegment semaphoreSegment) {
        return new SemaphoreSegment(j, semaphoreSegment);
    }

    public int getAvailablePermits() {
        return Math.max(this._availablePermits, 0);
    }

    @Nullable
    public Object acquire(@NotNull Continuation<? super Unit> continuation) {
        if (_availablePermits$FU.getAndDecrement(this) > 0) {
            return Unit.INSTANCE;
        }
        continuation = addToQueueAndSuspend(continuation);
        if (continuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return continuation;
        }
        return Unit.INSTANCE;
    }

    public void release() {
        if (incPermits() < 0) {
            resumeNextFromQueue$kotlinx_coroutines_core();
        }
    }

    public final void resumeNextFromQueue$kotlinx_coroutines_core() {
        while (true) {
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) getHead();
            long andIncrement = deqIdx$FU.getAndIncrement(this);
            semaphoreSegment = (SemaphoreSegment) getSegmentAndMoveHead(semaphoreSegment, andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE));
            if (semaphoreSegment != null) {
                Symbol andSet = semaphoreSegment.acquirers.getAndSet((int) (andIncrement % ((long) SemaphoreKt.SEGMENT_SIZE)), SemaphoreKt.RESUMED);
                if (andSet != null) {
                    if (andSet != SemaphoreKt.CANCELLED) {
                        CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                        Unit unit = Unit.INSTANCE;
                        Companion companion = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(unit));
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public boolean tryAcquire() {
        int i;
        do {
            i = this._availablePermits;
            if (i <= 0) {
                return false;
            }
        } while (!_availablePermits$FU.compareAndSet(this, i, i - 1));
        return true;
    }

    public final int incPermits() {
        int i;
        do {
            i = this._availablePermits;
            if ((i < this.permits ? 1 : null) == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The number of released permits cannot be greater than ");
                stringBuilder.append(this.permits);
                throw new IllegalStateException(stringBuilder.toString().toString());
            }
        } while (!_availablePermits$FU.compareAndSet(this, i, i + 1));
        return i;
    }

    @Nullable
    final /* synthetic */ Object addToQueueAndSuspend(@NotNull Continuation<? super Unit> continuation) {
        Object orCreateCancellableContinuation = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        SemaphoreSegment access$getTail$p = ((SemaphoreSegment) getTail());
        long andIncrement = enqIdx$FU.getAndIncrement(this);
        access$getTail$p = ((SemaphoreSegment) getSegment(access$getTail$p, andIncrement / ((long) SemaphoreKt.SEGMENT_SIZE)));
        int access$getSEGMENT_SIZE$p = (int) (andIncrement % ((long) SemaphoreKt.SEGMENT_SIZE));
        if (!(access$getTail$p == null || access$getTail$p.acquirers.get(access$getSEGMENT_SIZE$p) == SemaphoreKt.RESUMED)) {
            if (access$getTail$p.acquirers.compareAndSet(access$getSEGMENT_SIZE$p, null, orCreateCancellableContinuation)) {
                orCreateCancellableContinuation.invokeOnCancellation(new CancelSemaphoreAcquisitionHandler(this, access$getTail$p, access$getSEGMENT_SIZE$p));
                orCreateCancellableContinuation = orCreateCancellableContinuation.getResult();
                if (orCreateCancellableContinuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(continuation);
                }
                return orCreateCancellableContinuation;
            }
        }
        Unit unit = Unit.INSTANCE;
        Companion companion = Result.Companion;
        orCreateCancellableContinuation.resumeWith(Result.constructor-impl(unit));
        orCreateCancellableContinuation = orCreateCancellableContinuation.getResult();
        if (orCreateCancellableContinuation == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orCreateCancellableContinuation;
    }
}
