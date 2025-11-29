package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class SingleDefer<T> extends Single<T> {

    /* renamed from: a */
    public final Callable<? extends SingleSource<? extends T>> f39372a;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        try {
            SingleSource<? extends T> call = this.f39372a.call();
            ObjectHelper.m5573a(call, "The singleSupplier returned a null SingleSource");
            call.mo5655a(singleObserver);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }
}
