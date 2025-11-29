package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.ak */
/* loaded from: classes3.dex */
public final class CallableC18256ak<T> extends AbstractC18590z<T> implements Callable<T> {

    /* renamed from: a */
    final Callable<? extends T> f58103a;

    public CallableC18256ak(Callable<? extends T> callable) {
        this.f58103a = callable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(agVar);
        agVar.onSubscribe(deferredScalarDisposable);
        if (!deferredScalarDisposable.isDisposed()) {
            try {
                deferredScalarDisposable.complete(C17871a.m16931a((Object) this.f58103a.call(), "Callable returned null"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (!deferredScalarDisposable.isDisposed()) {
                    agVar.onError(th);
                } else {
                    C17793a.m17090a(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) C17871a.m16931a((Object) this.f58103a.call(), "The callable returned a null value");
    }
}
