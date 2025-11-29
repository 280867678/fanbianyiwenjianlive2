package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlinx.coroutines.C7025as;
import kotlinx.coroutines.internal.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SegmentQueue.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00018\u00002\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u00020\u00038\u0006@\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\r\u001a\u0004\u0018\u00018\u00008F@\u0006¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\n8&@&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m3940d2 = {"Lkotlinx/coroutines/internal/Segment;", ExifInterface.f6152el, "", "", "id", "prev", "<init>", "(JLkotlinx/coroutines/internal/Segment;)V", "expected", "value", "", "casNext", "(Lkotlinx/coroutines/internal/Segment;Lkotlinx/coroutines/internal/Segment;)Z", "next", "", "moveNextToRight", "(Lkotlinx/coroutines/internal/Segment;)V", "movePrevToLeft", "remove", "()V", "J", "getId", "()J", "getNext", "()Lkotlinx/coroutines/internal/Segment;", "getRemoved", "()Z", "removed", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.internal.y  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class Segment<S extends Segment<S>> {
    private volatile Object _next = null;

    /* renamed from: c */
    private final long f36129c;
    @NotNull
    volatile Object prev;

    /* renamed from: b */
    private static final AtomicReferenceFieldUpdater f36128b = AtomicReferenceFieldUpdater.newUpdater(Segment.class, Object.class, "_next");

    /* renamed from: a */
    static final AtomicReferenceFieldUpdater f36127a = AtomicReferenceFieldUpdater.newUpdater(Segment.class, Object.class, "prev");

    /* renamed from: b */
    public abstract boolean mo1984b();

    public Segment(long j, @Nullable S s) {
        this.f36129c = j;
        this.prev = null;
        this.prev = s;
    }

    /* renamed from: d */
    public final long m2248d() {
        return this.f36129c;
    }

    @Nullable
    /* renamed from: a */
    public final S m2253a() {
        return (S) ((Segment) this._next);
    }

    /* renamed from: a */
    public final boolean m2251a(@Nullable S s, @Nullable S s2) {
        return f36128b.compareAndSet(this, s, s2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m2249c() {
        Segment yVar;
        Segment a;
        Segment yVar2;
        if (!C7025as.m3837a() || mo1984b()) {
            Segment yVar3 = (Segment) this._next;
            if (yVar3 != null && (yVar = (Segment) this.prev) != 0) {
                yVar.m2252a(yVar3);
                S s = yVar;
                while (s.mo1984b() && (yVar2 = (Segment) s.prev) != 0) {
                    yVar2.m2252a(yVar3);
                    s = yVar2;
                }
                yVar3.m2250b(s);
                Segment yVar4 = yVar3;
                while (yVar4.mo1984b() && (a = yVar4.m2253a()) != null) {
                    a.m2250b(s);
                    yVar4 = a;
                }
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    private final void m2252a(S s) {
        Segment yVar;
        do {
            Object obj = this._next;
            if (obj != null) {
                yVar = (Segment) obj;
                if (s.f36129c <= yVar.f36129c) {
                    return;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type S");
            }
        } while (!f36128b.compareAndSet(this, yVar, s));
    }

    /* renamed from: b */
    private final void m2250b(S s) {
        Segment yVar;
        do {
            yVar = (Segment) this.prev;
            if (yVar == null || yVar.f36129c <= s.f36129c) {
                return;
            }
        } while (!f36127a.compareAndSet(this, yVar, s));
    }
}
