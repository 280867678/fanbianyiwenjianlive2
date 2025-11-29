package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.TypeCastException;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SegmentQueue.kt */
/* loaded from: classes2.dex */
public abstract class x<S extends x<S>> {

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10203b = AtomicReferenceFieldUpdater.newUpdater(x.class, Object.class, "_next");

    /* renamed from: c  reason: collision with root package name */
    static final AtomicReferenceFieldUpdater f10204c = AtomicReferenceFieldUpdater.newUpdater(x.class, Object.class, "prev");
    private volatile Object _next = null;

    /* renamed from: a  reason: collision with root package name */
    private final long f10205a;
    @NotNull
    volatile Object prev;

    public x(long j, @Nullable S s) {
        this.f10205a = j;
        this.prev = null;
        this.prev = s;
    }

    public final long a() {
        return this.f10205a;
    }

    @Nullable
    public final S b() {
        return (S) ((x) this._next);
    }

    public abstract boolean c();

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        x xVar;
        x b2;
        x xVar2;
        if (!s0.a() || c()) {
            x xVar3 = (x) this._next;
            if (xVar3 != null && (xVar = (x) this.prev) != 0) {
                xVar.a(xVar3);
                S s = xVar;
                while (s.c() && (xVar2 = (x) s.prev) != 0) {
                    xVar2.a(xVar3);
                    s = xVar2;
                }
                xVar3.b(s);
                x xVar4 = xVar3;
                while (xVar4.c() && (b2 = xVar4.b()) != null) {
                    b2.b(s);
                    xVar4 = b2;
                }
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    private final void b(S s) {
        x xVar;
        do {
            xVar = (x) this.prev;
            if (xVar == null || xVar.f10205a <= s.f10205a) {
                return;
            }
        } while (!f10204c.compareAndSet(this, xVar, s));
    }

    public final boolean a(@Nullable S s, @Nullable S s2) {
        return f10203b.compareAndSet(this, s, s2);
    }

    private final void a(S s) {
        x xVar;
        do {
            Object obj = this._next;
            if (obj != null) {
                xVar = (x) obj;
                if (s.f10205a <= xVar.f10205a) {
                    return;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type S");
            }
        } while (!f10203b.compareAndSet(this, xVar, s));
    }
}
