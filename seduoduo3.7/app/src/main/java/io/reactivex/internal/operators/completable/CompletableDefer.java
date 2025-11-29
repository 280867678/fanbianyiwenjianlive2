package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class CompletableDefer extends Completable {

    /* renamed from: a */
    public final Callable<? extends CompletableSource> f35718a;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        try {
            CompletableSource call = this.f35718a.call();
            ObjectHelper.m5573a(call, "The completableSupplier returned a null CompletableSource");
            call.mo5750a(completableObserver);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5608a(th, completableObserver);
        }
    }
}
