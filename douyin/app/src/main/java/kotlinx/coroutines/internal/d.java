package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.Nullable;

/* compiled from: Atomic.kt */
/* loaded from: classes2.dex */
public abstract class d<T> extends s {

    /* renamed from: a  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f10161a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_consensus");
    private volatile Object _consensus;

    public d() {
        Object obj;
        obj = c.f10160a;
        this._consensus = obj;
    }

    private final Object d(Object obj) {
        return c(obj) ? obj : this._consensus;
    }

    public abstract void a(T t, @Nullable Object obj);

    public final boolean a() {
        Object obj;
        Object obj2 = this._consensus;
        obj = c.f10160a;
        return obj2 != obj;
    }

    @Nullable
    public abstract Object b(T t);

    public final boolean c(@Nullable Object obj) {
        Object obj2;
        Object obj3;
        if (s0.a()) {
            obj3 = c.f10160a;
            if (!(obj != obj3)) {
                throw new AssertionError();
            }
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10161a;
        obj2 = c.f10160a;
        return atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.internal.s
    @Nullable
    public final Object a(@Nullable Object obj) {
        Object obj2;
        Object obj3 = this._consensus;
        obj2 = c.f10160a;
        if (obj3 == obj2) {
            obj3 = d(b(obj));
        }
        a(obj, obj3);
        return obj3;
    }
}
