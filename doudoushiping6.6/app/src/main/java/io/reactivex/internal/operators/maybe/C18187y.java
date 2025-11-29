package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.C17790c;
import io.reactivex.internal.p472a.AbstractCallableC17829m;

/* renamed from: io.reactivex.internal.operators.maybe.y */
/* loaded from: classes.dex */
public final class C18187y<T> extends AbstractC18571q<T> implements AbstractCallableC17829m<T> {

    /* renamed from: a */
    final T f57664a;

    public C18187y(T t) {
        this.f57664a = t;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        tVar.onSubscribe(C17790c.m17122b());
        tVar.onSuccess((T) this.f57664a);
    }

    @Override // io.reactivex.internal.p472a.AbstractCallableC17829m, java.util.concurrent.Callable
    public T call() {
        return this.f57664a;
    }
}
