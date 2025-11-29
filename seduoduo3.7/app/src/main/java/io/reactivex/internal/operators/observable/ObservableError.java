package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableError<T> extends Observable<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f38291a;

    public ObservableError(Callable<? extends Throwable> callable) {
        this.f38291a = callable;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        Throwable th;
        try {
            Throwable call = this.f38291a.call();
            ObjectHelper.m5573a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m5628b(th);
        }
        EmptyDisposable.m5606a(th, observer);
    }
}
