package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class CompletableErrorSupplier extends Completable {

    /* renamed from: a */
    public final Callable<? extends Throwable> f35749a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        Throwable th;
        try {
            Throwable call = this.f35749a.call();
            ObjectHelper.m5573a(call, "The error returned is null");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            Exceptions.m5628b(th);
        }
        EmptyDisposable.m5608a(th, completableObserver);
    }
}
