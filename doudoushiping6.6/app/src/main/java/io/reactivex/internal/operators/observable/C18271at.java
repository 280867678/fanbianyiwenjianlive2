package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.p472a.AbstractCallableC17829m;

/* renamed from: io.reactivex.internal.operators.observable.at */
/* loaded from: classes3.dex */
public final class C18271at<T> extends AbstractC18590z<T> implements AbstractCallableC17829m<T> {

    /* renamed from: a */
    private final T f58135a;

    public C18271at(T t) {
        this.f58135a = t;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(agVar, this.f58135a);
        agVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // io.reactivex.internal.p472a.AbstractCallableC17829m, java.util.concurrent.Callable
    public T call() {
        return this.f58135a;
    }
}
