package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Delay.DefaultImpls;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b \u0018\u00002\u0002092\u00020::\u00044567B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0002J\u0017\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00032\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0002J\u000f\u0010\u0018\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0018\u0010\u0002J\u001d\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00142\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0003H\u0014¢\u0006\u0004\b+\u0010\u0002R$\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00118B@BX\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00118T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0016\u00103\u001a\u00020\u00148T@\u0014X\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u00068"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "value", "isCompleted", "()Z", "setCompleted", "(Z)V", "isEmpty", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;"}, k = 1, mv = {1, 1, 16})
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {
    private static final AtomicReferenceFieldUpdater _delayed$FU;
    private static final AtomicReferenceFieldUpdater _queue$FU;
    private volatile Object _delayed = null;
    private volatile int _isCompleted = 0;
    private volatile Object _queue = null;

    static {
        Class cls = Object.class;
        Class cls2 = EventLoopImplBase.class;
        _queue$FU = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_queue");
        _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "_delayed");
    }

    @Nullable
    public Object delay(long j, @NotNull Continuation<? super Unit> continuation) {
        return DefaultImpls.delay(this, j, continuation);
    }

    @NotNull
    public DisposableHandle invokeOnTimeout(long j, @NotNull Runnable runnable) {
        return DefaultImpls.invokeOnTimeout(this, j, runnable);
    }

    private final boolean isCompleted() {
        return this._isCompleted;
    }

    private final void setCompleted(boolean z) {
        this._isCompleted = z;
    }

    protected boolean isEmpty() {
        boolean z = false;
        if (!isUnconfinedQueueEmpty()) {
            return false;
        }
        EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
        if (eventLoopImplBase$DelayedTaskQueue != null && !eventLoopImplBase$DelayedTaskQueue.isEmpty()) {
            return false;
        }
        Symbol symbol = this._queue;
        if (symbol != null) {
            if (symbol instanceof LockFreeTaskQueueCore) {
                z = ((LockFreeTaskQueueCore) symbol).isEmpty();
            } else if (symbol == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
            }
            return z;
        }
        z = true;
        return z;
    }

    protected long getNextTime() {
        if (super.getNextTime() == 0) {
            return 0;
        }
        Symbol symbol = this._queue;
        if (symbol != null) {
            if (symbol instanceof LockFreeTaskQueueCore) {
                if (!((LockFreeTaskQueueCore) symbol).isEmpty()) {
                    return 0;
                }
            } else if (symbol == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                return Long.MAX_VALUE;
            } else {
                return 0;
            }
        }
        EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
        if (eventLoopImplBase$DelayedTaskQueue != null) {
            EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) eventLoopImplBase$DelayedTaskQueue.peek();
            if (eventLoopImplBase$DelayedTask != null) {
                long j = eventLoopImplBase$DelayedTask.nanoTime;
                TimeSource timeSource = TimeSourceKt.getTimeSource();
                return RangesKt.coerceAtLeast(j - (timeSource != null ? timeSource.nanoTime() : System.nanoTime()), 0);
            }
        }
        return Long.MAX_VALUE;
    }

    protected void shutdown() {
        ThreadLocalEventLoop.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
        setCompleted(true);
        closeQueue();
        while (processNextEvent() <= 0) {
        }
        rescheduleAllDelayed();
    }

    public void scheduleResumeAfterDelay(long j, @NotNull CancellableContinuation<? super Unit> cancellableContinuation) {
        j = EventLoop_commonKt.delayToNanos(j);
        if (j < 4611686018427387903L) {
            TimeSource timeSource = TimeSourceKt.getTimeSource();
            long nanoTime = timeSource != null ? timeSource.nanoTime() : System.nanoTime();
            Object eventLoopImplBase$DelayedResumeTask = new EventLoopImplBase$DelayedResumeTask(this, j + nanoTime, cancellableContinuation);
            CancellableContinuationKt.disposeOnCancellation(cancellableContinuation, eventLoopImplBase$DelayedResumeTask);
            schedule(nanoTime, eventLoopImplBase$DelayedResumeTask);
        }
    }

    @NotNull
    protected final DisposableHandle scheduleInvokeOnTimeout(long j, @NotNull Runnable runnable) {
        j = EventLoop_commonKt.delayToNanos(j);
        if (j >= 4611686018427387903L) {
            return NonDisposableHandle.INSTANCE;
        }
        TimeSource timeSource = TimeSourceKt.getTimeSource();
        long nanoTime = timeSource != null ? timeSource.nanoTime() : System.nanoTime();
        DisposableHandle eventLoopImplBase$DelayedRunnableTask = new EventLoopImplBase$DelayedRunnableTask(j + nanoTime, runnable);
        schedule(nanoTime, eventLoopImplBase$DelayedRunnableTask);
        return eventLoopImplBase$DelayedRunnableTask;
    }

    public long processNextEvent() {
        if (processUnconfinedEvent()) {
            return getNextTime();
        }
        EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
        if (eventLoopImplBase$DelayedTaskQueue != null && !eventLoopImplBase$DelayedTaskQueue.isEmpty()) {
            TimeSource timeSource = TimeSourceKt.getTimeSource();
            long nanoTime = timeSource != null ? timeSource.nanoTime() : System.nanoTime();
            while (true) {
                ThreadSafeHeapNode threadSafeHeapNode;
                synchronized (eventLoopImplBase$DelayedTaskQueue) {
                    ThreadSafeHeapNode firstImpl = eventLoopImplBase$DelayedTaskQueue.firstImpl();
                    threadSafeHeapNode = null;
                    if (firstImpl != null) {
                        boolean enqueueImpl;
                        EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) firstImpl;
                        if (eventLoopImplBase$DelayedTask.timeToExecute(nanoTime)) {
                            enqueueImpl = enqueueImpl(eventLoopImplBase$DelayedTask);
                        } else {
                            enqueueImpl = false;
                        }
                        if (enqueueImpl) {
                            threadSafeHeapNode = eventLoopImplBase$DelayedTaskQueue.removeAtImpl(0);
                        }
                    }
                }
                if (((EventLoopImplBase$DelayedTask) threadSafeHeapNode) == null) {
                    break;
                }
            }
        }
        Runnable dequeue = dequeue();
        if (dequeue != null) {
            dequeue.run();
        }
        return getNextTime();
    }

    public final void dispatch(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        enqueue(runnable);
    }

    public final void enqueue(@NotNull Runnable runnable) {
        if (enqueueImpl(runnable)) {
            unpark();
        } else {
            DefaultExecutor.INSTANCE.enqueue(runnable);
        }
    }

    private final void closeQueue() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (!isCompleted()) {
                throw new AssertionError();
            }
        }
        while (true) {
            Symbol symbol = this._queue;
            if (symbol == null) {
                if (_queue$FU.compareAndSet(this, null, EventLoop_commonKt.access$getCLOSED_EMPTY$p())) {
                    return;
                }
            } else if (symbol instanceof LockFreeTaskQueueCore) {
                ((LockFreeTaskQueueCore) symbol).close();
                return;
            } else if (symbol != EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                if (symbol != null) {
                    lockFreeTaskQueueCore.addLast((Runnable) symbol);
                    if (_queue$FU.compareAndSet(this, symbol, lockFreeTaskQueueCore)) {
                        return;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else {
                return;
            }
        }
    }

    public final void schedule(long j, @NotNull EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        int scheduleImpl = scheduleImpl(j, eventLoopImplBase$DelayedTask);
        if (scheduleImpl != 0) {
            if (scheduleImpl == 1) {
                reschedule(j, eventLoopImplBase$DelayedTask);
            } else if (scheduleImpl != 2) {
                throw new IllegalStateException("unexpected result".toString());
            }
        } else if (shouldUnpark(eventLoopImplBase$DelayedTask) != null) {
            unpark();
        }
    }

    private final boolean shouldUnpark(EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
        return (eventLoopImplBase$DelayedTaskQueue != null ? (EventLoopImplBase$DelayedTask) eventLoopImplBase$DelayedTaskQueue.peek() : null) == eventLoopImplBase$DelayedTask ? true : null;
    }

    private final int scheduleImpl(long j, EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        if (isCompleted()) {
            return 1;
        }
        EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
        if (eventLoopImplBase$DelayedTaskQueue == null) {
            _delayed$FU.compareAndSet(this, null, new EventLoopImplBase$DelayedTaskQueue(j));
            Object obj = this._delayed;
            if (obj == null) {
                Intrinsics.throwNpe();
            }
            eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) obj;
        }
        return eventLoopImplBase$DelayedTask.scheduleTask(j, eventLoopImplBase$DelayedTaskQueue, this);
    }

    protected final void resetAll() {
        this._queue = null;
        this._delayed = null;
    }

    private final void rescheduleAllDelayed() {
        TimeSource timeSource = TimeSourceKt.getTimeSource();
        long nanoTime = timeSource != null ? timeSource.nanoTime() : System.nanoTime();
        while (true) {
            EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) this._delayed;
            if (eventLoopImplBase$DelayedTaskQueue != null) {
                EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) eventLoopImplBase$DelayedTaskQueue.removeFirstOrNull();
                if (eventLoopImplBase$DelayedTask != null) {
                    reschedule(nanoTime, eventLoopImplBase$DelayedTask);
                } else {
                    return;
                }
            }
            return;
        }
    }

    private final boolean enqueueImpl(Runnable runnable) {
        while (true) {
            Symbol symbol = this._queue;
            if (isCompleted()) {
                return false;
            }
            if (symbol == null) {
                if (_queue$FU.compareAndSet(this, null, runnable)) {
                    return true;
                }
            } else if (symbol instanceof LockFreeTaskQueueCore) {
                if (symbol != null) {
                    LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) symbol;
                    int addLast = lockFreeTaskQueueCore.addLast(runnable);
                    if (addLast == 0) {
                        return true;
                    }
                    if (addLast == 1) {
                        _queue$FU.compareAndSet(this, symbol, lockFreeTaskQueueCore.next());
                    } else if (addLast == 2) {
                        return false;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
            } else if (symbol == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                return false;
            } else {
                LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(8, true);
                if (symbol != null) {
                    lockFreeTaskQueueCore2.addLast((Runnable) symbol);
                    lockFreeTaskQueueCore2.addLast(runnable);
                    if (_queue$FU.compareAndSet(this, symbol, lockFreeTaskQueueCore2)) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            }
        }
    }

    private final Runnable dequeue() {
        while (true) {
            Symbol symbol = this._queue;
            if (symbol == null) {
                return null;
            }
            if (symbol instanceof LockFreeTaskQueueCore) {
                if (symbol != null) {
                    LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) symbol;
                    Symbol removeFirstOrNull = lockFreeTaskQueueCore.removeFirstOrNull();
                    if (removeFirstOrNull != LockFreeTaskQueueCore.REMOVE_FROZEN) {
                        return (Runnable) removeFirstOrNull;
                    }
                    _queue$FU.compareAndSet(this, symbol, lockFreeTaskQueueCore.next());
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
            } else if (symbol == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                return null;
            } else {
                if (_queue$FU.compareAndSet(this, symbol, null)) {
                    break;
                }
            }
        }
        if (symbol != null) {
            return (Runnable) symbol;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
    }
}
