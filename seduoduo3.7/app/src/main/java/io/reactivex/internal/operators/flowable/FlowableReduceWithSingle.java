package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableReduceSeedSingle;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public final class FlowableReduceWithSingle<T, R> extends Single<R> {

    /* renamed from: a */
    public final Publisher<T> f36780a;

    /* renamed from: b */
    public final Callable<R> f36781b;

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f36782c;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        try {
            R call = this.f36781b.call();
            ObjectHelper.m5573a(call, "The seedSupplier returned a null value");
            this.f36780a.mo292a(new FlowableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.f36782c, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }
}
