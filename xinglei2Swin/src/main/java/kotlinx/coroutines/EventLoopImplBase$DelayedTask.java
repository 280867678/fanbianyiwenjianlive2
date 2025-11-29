package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public abstract class EventLoopImplBase$DelayedTask implements Runnable, Comparable<EventLoopImplBase$DelayedTask>, DisposableHandle, ThreadSafeHeapNode {
    private Object _heap;
    private int index = -1;
    @JvmField
    public long nanoTime;

    public EventLoopImplBase$DelayedTask(long j) {
        this.nanoTime = j;
    }

    @Nullable
    public ThreadSafeHeap<?> getHeap() {
        Object obj = this._heap;
        if (!(obj instanceof ThreadSafeHeap)) {
            obj = null;
        }
        return (ThreadSafeHeap) obj;
    }

    public void setHeap(@Nullable ThreadSafeHeap<?> threadSafeHeap) {
        if ((this._heap != EventLoop_commonKt.DISPOSED_TASK ? 1 : null) != null) {
            this._heap = threadSafeHeap;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int i) {
        this.index = i;
    }

    public int compareTo(@NotNull EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask) {
        long j = this.nanoTime - eventLoopImplBase$DelayedTask.nanoTime;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : null;
    }

    public final boolean timeToExecute(long j) {
        return j - this.nanoTime >= 0 ? 1 : 0;
    }

    public final synchronized int scheduleTask(long j, @NotNull EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue, @NotNull EventLoopImplBase eventLoopImplBase) {
        if (this._heap == EventLoop_commonKt.DISPOSED_TASK) {
            return 2;
        }
        synchronized (eventLoopImplBase$DelayedTaskQueue) {
            EventLoopImplBase$DelayedTask eventLoopImplBase$DelayedTask = (EventLoopImplBase$DelayedTask) eventLoopImplBase$DelayedTaskQueue.firstImpl();
            if (EventLoopImplBase.access$isCompleted$p(eventLoopImplBase) != null) {
                return 1;
            }
            if (eventLoopImplBase$DelayedTask == null) {
                eventLoopImplBase$DelayedTaskQueue.timeNow = j;
            } else {
                long j2 = eventLoopImplBase$DelayedTask.nanoTime;
                if (j2 - j < 0) {
                    j = j2;
                }
                if (j - eventLoopImplBase$DelayedTaskQueue.timeNow > 0) {
                    eventLoopImplBase$DelayedTaskQueue.timeNow = j;
                }
            }
            if (this.nanoTime - eventLoopImplBase$DelayedTaskQueue.timeNow < 0) {
                this.nanoTime = eventLoopImplBase$DelayedTaskQueue.timeNow;
            }
            eventLoopImplBase$DelayedTaskQueue.addImpl(this);
            return 0;
        }
    }

    public final synchronized void dispose() {
        Object obj = this._heap;
        if (obj != EventLoop_commonKt.DISPOSED_TASK) {
            if (!(obj instanceof EventLoopImplBase$DelayedTaskQueue)) {
                obj = null;
            }
            EventLoopImplBase$DelayedTaskQueue eventLoopImplBase$DelayedTaskQueue = (EventLoopImplBase$DelayedTaskQueue) obj;
            if (eventLoopImplBase$DelayedTaskQueue != null) {
                eventLoopImplBase$DelayedTaskQueue.remove(this);
            }
            this._heap = EventLoop_commonKt.DISPOSED_TASK;
        }
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Delayed[nanos=");
        stringBuilder.append(this.nanoTime);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}
