package p392d.p393a.p397o;

import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.p400r.p402b.C6968b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.o.d */
/* loaded from: classes2.dex */
public abstract class AbstractC6930d<T> extends AtomicReference<T> implements AbstractC6928b {
    public AbstractC6930d(T t) {
        super(C6968b.m2399d(t, "value is null"));
    }

    /* renamed from: a */
    public final boolean m2424a() {
        return get() == null;
    }

    /* renamed from: b */
    protected abstract void mo2423b(T t);

    @Override // p392d.p393a.p397o.AbstractC6928b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo2423b(andSet);
    }
}
