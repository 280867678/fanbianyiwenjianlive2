package f.a.b0.e.d;

import f.a.b0.c.i;
import f.a.m;
import f.a.r;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;

/* compiled from: ObservableJust.java */
/* loaded from: classes2.dex */
public final class o<T> extends m<T> implements i<T> {

    /* renamed from: b  reason: collision with root package name */
    public final T f14377b;

    public o(T t) {
        this.f14377b = t;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(rVar, this.f14377b);
        rVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // f.a.b0.c.i, java.util.concurrent.Callable
    public T call() {
        return this.f14377b;
    }
}
