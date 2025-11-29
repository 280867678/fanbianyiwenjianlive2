package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public final class g extends x<g> {
    private static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(g.class, "cancelledSlots");
    private volatile int cancelledSlots = 0;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    AtomicReferenceArray f10274d;

    public g(long j, @Nullable g gVar) {
        super(j, gVar);
        int i;
        i = SemaphoreKt.f10263c;
        this.f10274d = new AtomicReferenceArray(i);
    }

    public final boolean a(int i, @Nullable Object obj, @Nullable Object obj2) {
        return this.f10274d.compareAndSet(i, obj, obj2);
    }

    @Nullable
    public final Object b(int i) {
        return this.f10274d.get(i);
    }

    @Override // kotlinx.coroutines.internal.x
    public boolean c() {
        int i;
        int i2 = this.cancelledSlots;
        i = SemaphoreKt.f10263c;
        return i2 == i;
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + a() + ", hashCode=" + hashCode() + ']';
    }

    @Nullable
    public final Object a(int i, @Nullable Object obj) {
        return this.f10274d.getAndSet(i, obj);
    }

    public final boolean a(int i) {
        a0 a0Var;
        a0 a0Var2;
        int i2;
        a0Var = SemaphoreKt.f10262b;
        Object andSet = this.f10274d.getAndSet(i, a0Var);
        a0Var2 = SemaphoreKt.f10261a;
        boolean z = andSet != a0Var2;
        int incrementAndGet = e.incrementAndGet(this);
        i2 = SemaphoreKt.f10263c;
        if (incrementAndGet == i2) {
            d();
        }
        return z;
    }
}
