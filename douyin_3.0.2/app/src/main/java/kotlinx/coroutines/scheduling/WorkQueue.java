package kotlinx.coroutines.scheduling;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WorkQueue.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0015H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00198@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001b¨\u0006+"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/Task;", "task", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "", "add", "(Lkotlinx/coroutines/scheduling/Task;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "addLast", "", "addToGlobalQueue", "(Lkotlinx/coroutines/scheduling/GlobalQueue;Lkotlinx/coroutines/scheduling/Task;)V", "offloadAllWork$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "offloadAllWork", "offloadWork", "poll", "()Lkotlinx/coroutines/scheduling/Task;", "Lkotlin/Function1;", "predicate", "pollExternal", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/scheduling/Task;", "", "size$kotlinx_coroutines_core", "()I", "size", "tryAddLast", "(Lkotlinx/coroutines/scheduling/Task;)Z", "victim", "trySteal", "(Lkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "", "time", "tryStealLastScheduled", "(JLkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "getBufferSize$kotlinx_coroutines_core", "bufferSize", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.scheduling.m  reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class WorkQueue {

    /* renamed from: d */
    private static final AtomicReferenceFieldUpdater f32695d = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");

    /* renamed from: a */
    static final AtomicIntegerFieldUpdater f32693a = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");

    /* renamed from: b */
    static final AtomicIntegerFieldUpdater f32694b = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");

    /* renamed from: c */
    private final AtomicReferenceArray<Task> f32696c = new AtomicReferenceArray<>(128);
    private volatile Object lastScheduledTask = null;
    volatile int producerIndex = 0;
    volatile int consumerIndex = 0;

    /* renamed from: a */
    public final int m2107a() {
        return this.producerIndex - this.consumerIndex;
    }

    @Nullable
    /* renamed from: b */
    public final Task m2097b() {
        Task hVar = (Task) f32695d.getAndSet(this, null);
        if (hVar != null) {
            return hVar;
        }
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & C6359n.f32699c;
            if (((Task) this.f32696c.get(i2)) != null && f32694b.compareAndSet(this, i, i + 1)) {
                return (Task) this.f32696c.getAndSet(i2, null);
            }
        }
    }

    /* renamed from: a */
    public final boolean m2101a(@NotNull Task task, @NotNull GlobalQueue globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        Task hVar = (Task) f32695d.getAndSet(this, task);
        if (hVar != null) {
            return m2095b(hVar, globalQueue);
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m2095b(@NotNull Task task, @NotNull GlobalQueue globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        boolean z = true;
        while (!m2102a(task)) {
            m2096b(globalQueue);
            z = false;
        }
        return z;
    }

    /* renamed from: a */
    public final boolean m2098a(@NotNull WorkQueue victim, @NotNull GlobalQueue globalQueue) {
        Task hVar;
        Intrinsics.checkParameterIsNotNull(victim, "victim");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        long a = C6358k.f32692h.mo2108a();
        int a2 = victim.m2107a();
        if (a2 == 0) {
            return m2106a(a, victim, globalQueue);
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(a2 / 2, 1);
        int i = 0;
        boolean z = false;
        while (i < coerceAtLeast) {
            while (true) {
                int i2 = victim.consumerIndex;
                hVar = null;
                if (i2 - victim.producerIndex != 0) {
                    int i3 = i2 & C6359n.f32699c;
                    Task hVar2 = (Task) victim.f32696c.get(i3);
                    if (hVar2 != null) {
                        if (!(a - hVar2.f32682f >= C6358k.f32686b || victim.m2107a() > C6358k.f32687c)) {
                            break;
                        } else if (f32694b.compareAndSet(victim, i2, i2 + 1)) {
                            hVar = (Task) victim.f32696c.getAndSet(i3, null);
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
            if (hVar == null) {
                return z;
            }
            m2101a(hVar, globalQueue);
            i++;
            z = true;
        }
        return z;
    }

    /* renamed from: a */
    private final boolean m2106a(long j, WorkQueue mVar, GlobalQueue dVar) {
        Task hVar = (Task) mVar.lastScheduledTask;
        if (hVar == null || j - hVar.f32682f < C6358k.f32686b || !f32695d.compareAndSet(mVar, hVar, null)) {
            return false;
        }
        m2101a(hVar, dVar);
        return true;
    }

    /* renamed from: c */
    public final int m2094c() {
        return this.lastScheduledTask != null ? m2107a() + 1 : m2107a();
    }

    /* renamed from: b */
    private final void m2096b(GlobalQueue dVar) {
        Task hVar;
        int coerceAtLeast = RangesKt.coerceAtLeast(m2107a() / 2, 1);
        for (int i = 0; i < coerceAtLeast; i++) {
            while (true) {
                int i2 = this.consumerIndex;
                hVar = null;
                if (i2 - this.producerIndex == 0) {
                    break;
                }
                int i3 = i2 & C6359n.f32699c;
                if (((Task) this.f32696c.get(i3)) != null && f32694b.compareAndSet(this, i2, i2 + 1)) {
                    hVar = (Task) this.f32696c.getAndSet(i3, null);
                    break;
                }
            }
            if (hVar != null) {
                m2103a(dVar, hVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private final void m2103a(GlobalQueue dVar, Task hVar) {
        if (!dVar.m2300a((GlobalQueue) hVar)) {
            throw new IllegalStateException("GlobalQueue could not be closed yet".toString());
        }
    }

    /* renamed from: a */
    public final void m2104a(@NotNull GlobalQueue globalQueue) {
        Task hVar;
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        Task hVar2 = (Task) f32695d.getAndSet(this, null);
        if (hVar2 != null) {
            m2103a(globalQueue, hVar2);
        }
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                hVar = null;
            } else {
                int i2 = i & C6359n.f32699c;
                if (((Task) this.f32696c.get(i2)) != null && f32694b.compareAndSet(this, i, i + 1)) {
                    hVar = (Task) this.f32696c.getAndSet(i2, null);
                }
            }
            if (hVar != null) {
                m2103a(globalQueue, hVar);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ Task m2099a(WorkQueue mVar, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = kotlinx.coroutines.scheduling.WorkQueue.INSTANCE;
        }
        while (true) {
            int i2 = mVar.consumerIndex;
            if (i2 - mVar.producerIndex == 0) {
                return null;
            }
            int i3 = i2 & C6359n.f32699c;
            Task hVar = (Task) mVar.f32696c.get(i3);
            if (hVar != null) {
                if (!((Boolean) function1.invoke(hVar)).booleanValue()) {
                    return null;
                }
                if (f32694b.compareAndSet(mVar, i2, i2 + 1)) {
                    return (Task) mVar.f32696c.getAndSet(i3, null);
                }
            }
        }
    }

    /* renamed from: a */
    private final Task m2105a(Function1<? super Task, Boolean> function1) {
        while (true) {
            int i = this.consumerIndex;
            if (i - this.producerIndex == 0) {
                return null;
            }
            int i2 = i & C6359n.f32699c;
            Task hVar = (Task) this.f32696c.get(i2);
            if (hVar != null) {
                if (!function1.invoke(hVar).booleanValue()) {
                    return null;
                }
                if (f32694b.compareAndSet(this, i, i + 1)) {
                    return (Task) this.f32696c.getAndSet(i2, null);
                }
            }
        }
    }

    /* renamed from: a */
    private final boolean m2102a(Task hVar) {
        if (m2107a() == 127) {
            return false;
        }
        int i = this.producerIndex & C6359n.f32699c;
        if (this.f32696c.get(i) != null) {
            return false;
        }
        this.f32696c.lazySet(i, hVar);
        f32693a.incrementAndGet(this);
        return true;
    }
}
