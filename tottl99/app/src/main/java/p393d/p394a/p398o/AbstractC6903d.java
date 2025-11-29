package p393d.p394a.p398o;

import java.util.concurrent.atomic.AtomicReference;
import p393d.p394a.p401r.p403b.C6941b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.a.o.d */
/* loaded from: classes2.dex */
public abstract class AbstractC6903d<T> extends AtomicReference<T> implements AbstractC6901b {
    public AbstractC6903d(T t) {
        super(C6941b.m29982d(t, "value is null"));
    }

    /* renamed from: a */
    public final boolean mo24632a() {
        return get() == null;
    }

    /* renamed from: b */
    protected abstract void mo24633b(T t);

    @Override // p393d.p394a.p398o.AbstractC6901b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        mo24633b(andSet);
    }
}
