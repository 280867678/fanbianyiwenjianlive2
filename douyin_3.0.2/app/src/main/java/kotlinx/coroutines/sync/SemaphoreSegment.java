package kotlinx.coroutines.sync;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Semaphore.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0007H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\t8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m3936d2 = {"Lkotlinx/coroutines/sync/SemaphoreSegment;", "Lkotlinx/coroutines/internal/Segment;", "", "id", "prev", "<init>", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)V", "", FirebaseAnalytics.C4012b.f22911Y, "", "cancel", "(I)Z", "", "expected", "value", "cas", "(ILjava/lang/Object;Ljava/lang/Object;)Z", "get", "(I)Ljava/lang/Object;", "getAndSet", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "getRemoved", "()Z", "removed", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.sync.i  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SemaphoreSegment extends Segment<SemaphoreSegment> {

    /* renamed from: c */
    private static final AtomicIntegerFieldUpdater f32754c = AtomicIntegerFieldUpdater.newUpdater(SemaphoreSegment.class, "cancelledSlots");
    @NotNull

    /* renamed from: b */
    AtomicReferenceArray f32755b;
    private volatile int cancelledSlots = 0;

    public SemaphoreSegment(long j, @Nullable SemaphoreSegment iVar) {
        super(j, iVar);
        int i;
        i = C6381h.f32753c;
        this.f32755b = new AtomicReferenceArray(i);
    }

    @Override // kotlinx.coroutines.internal.Segment
    /* renamed from: b */
    public boolean mo1985b() {
        int i;
        int i2 = this.cancelledSlots;
        i = C6381h.f32753c;
        return i2 == i;
    }

    @Nullable
    /* renamed from: a */
    public final Object m1988a(int i) {
        return this.f32755b.get(i);
    }

    /* renamed from: a */
    public final boolean m1986a(int i, @Nullable Object obj, @Nullable Object obj2) {
        return this.f32755b.compareAndSet(i, obj, obj2);
    }

    @Nullable
    /* renamed from: a */
    public final Object m1987a(int i, @Nullable Object obj) {
        return this.f32755b.getAndSet(i, obj);
    }

    /* renamed from: b */
    public final boolean m1984b(int i) {
        Symbol abVar;
        Symbol abVar2;
        int i2;
        abVar = C6381h.f32752b;
        Object andSet = this.f32755b.getAndSet(i, abVar);
        abVar2 = C6381h.f32751a;
        boolean z = andSet != abVar2;
        int incrementAndGet = f32754c.incrementAndGet(this);
        i2 = C6381h.f32753c;
        if (incrementAndGet == i2) {
            m2250c();
        }
        return z;
    }

    @NotNull
    public String toString() {
        return "SemaphoreSegment[id=" + m2249d() + ", hashCode=" + hashCode() + ']';
    }
}
