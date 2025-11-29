package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableReduceSeedSingle;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableReduceWithSingle<T, R> extends Single<R> {

    /* renamed from: a */
    public final ObservableSource<T> f38640a;

    /* renamed from: b */
    public final Callable<R> f38641b;

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f38642c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        try {
            R call = this.f38641b.call();
            ObjectHelper.m5573a(call, "The seedSupplier returned a null value");
            this.f38640a.mo4970a(new ObservableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.f38642c, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }
}
