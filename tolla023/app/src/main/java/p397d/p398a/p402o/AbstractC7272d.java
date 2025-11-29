package p397d.p398a.p402o;

import java.util.concurrent.atomic.AtomicReference;
import p397d.p398a.p405r.p407b.C7310b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.o.d */
/* loaded from: classes2.dex */
public abstract class AbstractC7272d<T> extends AtomicReference<T> implements AbstractC7270b {
    public AbstractC7272d(T t) {
        super(C7310b.m2528d(t, "value is null"));
    }

    /* renamed from: a */
    public final boolean m2553a() {
        return get() == null;
    }

    /* renamed from: b */
    protected abstract void mo2552b(T t);

    @Override // p397d.p398a.p402o.AbstractC7270b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo2552b(andSet);
    }
}
