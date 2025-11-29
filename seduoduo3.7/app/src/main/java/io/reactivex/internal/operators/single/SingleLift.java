package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOperator;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes2.dex */
public final class SingleLift<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<T> f39512a;

    /* renamed from: b */
    public final SingleOperator<? extends R, ? super T> f39513b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super R> singleObserver) {
        try {
            SingleObserver<? super Object> a = this.f39513b.m5656a(singleObserver);
            ObjectHelper.m5573a(a, "The onLift returned a null SingleObserver");
            this.f39512a.mo5655a(a);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5605a(th, singleObserver);
        }
    }
}
