package io.reactivex.internal.observers;

import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.AbstractC18554f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class EmptyCompletableObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b, AbstractC18554f {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // io.reactivex.observers.AbstractC18554f
    public boolean hasCustomOnError() {
        return false;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.AbstractC17785d
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        C17793a.m17090a(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.AbstractC17785d
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
