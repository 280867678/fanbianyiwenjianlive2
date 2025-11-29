package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WorkQueue.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0015H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00198@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001b¨\u0006+"}, d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/Task;", "task", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "", "add", "(Lkotlinx/coroutines/scheduling/Task;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "addLast", "", "addToGlobalQueue", "(Lkotlinx/coroutines/scheduling/GlobalQueue;Lkotlinx/coroutines/scheduling/Task;)V", "offloadAllWork$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "offloadAllWork", "offloadWork", "poll", "()Lkotlinx/coroutines/scheduling/Task;", "Lkotlin/Function1;", "predicate", "pollExternal", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/scheduling/Task;", "", "size$kotlinx_coroutines_core", "()I", "size", "tryAddLast", "(Lkotlinx/coroutines/scheduling/Task;)Z", "victim", "trySteal", "(Lkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "", "time", "tryStealLastScheduled", "(JLkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "getBufferSize$kotlinx_coroutines_core", "bufferSize", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class WorkQueue {

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10239b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");

    /* renamed from: c  reason: collision with root package name */
    static final AtomicIntegerFieldUpdater f10240c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");

    /* renamed from: d  reason: collision with root package name */
    static final AtomicIntegerFieldUpdater f10241d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReferenceArray<h> f10242a = new AtomicReferenceArray<>(128);
    private volatile Object lastScheduledTask = null;
    volatile int producerIndex = 0;
    volatile int consumerIndex = 0;

    @Nullable
    public final h b() {
        h hVar = (h) f10239b.getAndSet(this, null);
        if (hVar != null) {
            return hVar;
        }
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & m.f10251c;
            if (((h) this.f10242a.get(i2)) != null && f10241d.compareAndSet(this, i, i + 1)) {
                return (h) this.f10242a.getAndSet(i2, null);
            }
        }
    }

    public final int c() {
        return this.lastScheduledTask != null ? a() + 1 : a();
    }

    public final int a() {
        return this.producerIndex - this.consumerIndex;
    }

    public final boolean a(@NotNull h task, @NotNull d globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        h hVar = (h) f10239b.getAndSet(this, task);
        if (hVar != null) {
            return b(hVar, globalQueue);
        }
        return true;
    }

    public final boolean a(@NotNull WorkQueue victim, @NotNull d globalQueue) {
        int coerceAtLeast;
        h hVar;
        Intrinsics.checkParameterIsNotNull(victim, "victim");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        long a2 = k.h.a();
        int a3 = victim.a();
        if (a3 == 0) {
            return a(a2, victim, globalQueue);
        }
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(a3 / 2, 1);
        int i = 0;
        boolean z = false;
        while (i < coerceAtLeast) {
            while (true) {
                int i2 = victim.consumerIndex;
                hVar = null;
                if (i2 - victim.producerIndex != 0) {
                    int i3 = i2 & m.f10251c;
                    h hVar2 = (h) victim.f10242a.get(i3);
                    if (hVar2 != null) {
                        if (!(a2 - hVar2.o0 >= k.f10246b || victim.a() > k.f10247c)) {
                            break;
                        } else if (f10241d.compareAndSet(victim, i2, i2 + 1)) {
                            hVar = (h) victim.f10242a.getAndSet(i3, null);
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
            if (hVar == null) {
                break;
            }
            a(hVar, globalQueue);
            i++;
            z = true;
        }
        return z;
    }

    public final boolean b(@NotNull h task, @NotNull d globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        boolean z = true;
        while (!a(task)) {
            b(globalQueue);
            z = false;
        }
        return z;
    }

    private final void b(d dVar) {
        int coerceAtLeast;
        h hVar;
        coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(a() / 2, 1);
        for (int i = 0; i < coerceAtLeast; i++) {
            while (true) {
                int i2 = this.consumerIndex;
                hVar = null;
                if (i2 - this.producerIndex == 0) {
                    break;
                }
                int i3 = i2 & m.f10251c;
                if (((h) this.f10242a.get(i3)) != null && f10241d.compareAndSet(this, i2, i2 + 1)) {
                    hVar = (h) this.f10242a.getAndSet(i3, null);
                    break;
                }
            }
            if (hVar != null) {
                a(dVar, hVar);
            } else {
                return;
            }
        }
    }

    private final boolean a(long j, WorkQueue workQueue, d dVar) {
        h hVar = (h) workQueue.lastScheduledTask;
        if (hVar == null || j - hVar.o0 < k.f10246b || !f10239b.compareAndSet(workQueue, hVar, null)) {
            return false;
        }
        a(hVar, dVar);
        return true;
    }

    private final void a(d dVar, h hVar) {
        if (!dVar.a((d) hVar)) {
            throw new IllegalStateException("GlobalQueue could not be closed yet".toString());
        }
    }

    public final void a(@NotNull d globalQueue) {
        h hVar;
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        h hVar2 = (h) f10239b.getAndSet(this, null);
        if (hVar2 != null) {
            a(globalQueue, hVar2);
        }
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                hVar = null;
            } else {
                int i2 = i & m.f10251c;
                if (((h) this.f10242a.get(i2)) != null && f10241d.compareAndSet(this, i, i + 1)) {
                    hVar = (h) this.f10242a.getAndSet(i2, null);
                }
            }
            if (hVar != null) {
                a(globalQueue, hVar);
            } else {
                return;
            }
        }
    }

    static /* synthetic */ h a(WorkQueue workQueue, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = WorkQueue$pollExternal$1.INSTANCE;
        }
        while (true) {
            int i2 = workQueue.consumerIndex;
            if (i2 - workQueue.producerIndex == 0) {
                return null;
            }
            int i3 = i2 & m.f10251c;
            h hVar = (h) workQueue.f10242a.get(i3);
            if (hVar != null) {
                if (!((Boolean) function1.invoke(hVar)).booleanValue()) {
                    return null;
                }
                if (f10241d.compareAndSet(workQueue, i2, i2 + 1)) {
                    return (h) workQueue.f10242a.getAndSet(i3, null);
                }
            }
        }
    }

    private final h a(Function1<? super h, Boolean> function1) {
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & m.f10251c;
            h hVar = (h) this.f10242a.get(i2);
            if (hVar != null) {
                if (!function1.invoke(hVar).booleanValue()) {
                    return null;
                }
                if (f10241d.compareAndSet(this, i, i + 1)) {
                    return (h) this.f10242a.getAndSet(i2, null);
                }
            }
        }
    }

    private final boolean a(h hVar) {
        if (a() == 127) {
            return false;
        }
        int i = this.producerIndex & m.f10251c;
        if (this.f10242a.get(i) != null) {
            return false;
        }
        this.f10242a.lazySet(i, hVar);
        f10240c.incrementAndGet(this);
        return true;
    }
}
