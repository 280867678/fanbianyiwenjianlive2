package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class SingleError<T> extends Single<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f39452a;

    public SingleError(Callable<? extends Throwable> callable) {
        this.f39452a = callable;
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        Throwable th;
        try {
            Throwable call = this.f39452a.call();
            ObjectHelper.m5573a(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m5628b(th);
        }
        EmptyDisposable.m5605a(th, singleObserver);
    }
}
