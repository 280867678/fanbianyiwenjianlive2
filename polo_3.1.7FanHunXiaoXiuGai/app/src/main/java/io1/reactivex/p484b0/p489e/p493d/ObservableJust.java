package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p487c.ScalarCallable;

/* renamed from: f.a.b0.e.d.o */
/* loaded from: classes2.dex */
public final class ObservableJust<T> extends Observable<T> implements ScalarCallable<T> {

    /* renamed from: b */
    public final T f20642b;

    public ObservableJust(T t) {
        this.f20642b = t;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(rVar, this.f20642b);
        rVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // p481f.p482a.p484b0.p487c.ScalarCallable, java.util.concurrent.Callable
    public T call() {
        return this.f20642b;
    }
}
