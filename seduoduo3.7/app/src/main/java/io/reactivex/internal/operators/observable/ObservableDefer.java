package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableDefer<T> extends Observable<T> {

    /* renamed from: a */
    public final Callable<? extends ObservableSource<? extends T>> f38208a;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        try {
            ObservableSource<? extends T> call = this.f38208a.call();
            ObjectHelper.m5573a(call, "null ObservableSource supplied");
            call.mo4970a(observer);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }
}
