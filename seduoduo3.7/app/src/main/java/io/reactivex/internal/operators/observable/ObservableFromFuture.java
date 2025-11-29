package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ObservableFromFuture<T> extends Observable<T> {

    /* renamed from: a */
    public final Future<? extends T> f38373a;

    /* renamed from: b */
    public final long f38374b;

    /* renamed from: c */
    public final TimeUnit f38375c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(observer);
        observer.mo119a((Disposable) deferredScalarDisposable);
        if (!deferredScalarDisposable.mo123d()) {
            try {
                T t = this.f38375c != null ? this.f38373a.get(this.f38374b, this.f38375c) : this.f38373a.get();
                ObjectHelper.m5573a((Object) t, "Future returned null");
                deferredScalarDisposable.m5563b((DeferredScalarDisposable) t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (!deferredScalarDisposable.mo123d()) {
                    observer.mo117a(th);
                }
            }
        }
    }
}
