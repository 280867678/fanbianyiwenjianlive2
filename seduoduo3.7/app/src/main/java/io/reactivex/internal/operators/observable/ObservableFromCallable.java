package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableFromCallable<T> extends Observable<T> implements Callable<T> {

    /* renamed from: a */
    public final Callable<? extends T> f38372a;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.mo119a((Disposable) deferredScalarDisposable);
        if (!deferredScalarDisposable.mo123d()) {
            try {
                T call = this.f38372a.call();
                ObjectHelper.m5573a((Object) call, "Callable returned null");
                deferredScalarDisposable.m5563b((DeferredScalarDisposable) call);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (!deferredScalarDisposable.mo123d()) {
                    observer.mo117a(th);
                } else {
                    RxJavaPlugins.m4582b(th);
                }
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        T call = this.f38372a.call();
        ObjectHelper.m5573a((Object) call, "The callable returned a null value");
        return call;
    }
}
