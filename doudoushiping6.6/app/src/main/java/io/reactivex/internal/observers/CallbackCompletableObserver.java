package io.reactivex.internal.observers;

import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.AbstractC18554f;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CallbackCompletableObserver extends AtomicReference<AbstractC17789b> implements AbstractC17773g<Throwable>, AbstractC17785d, AbstractC17789b, AbstractC18554f {
    private static final long serialVersionUID = -4361286194466301354L;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;

    public CallbackCompletableObserver(AbstractC17767a aVar) {
        this.onError = this;
        this.onComplete = aVar;
    }

    public CallbackCompletableObserver(AbstractC17773g<? super Throwable> gVar, AbstractC17767a aVar) {
        this.onError = gVar;
        this.onComplete = aVar;
    }

    public void accept(Throwable th) {
        C17793a.m17090a(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.AbstractC17785d
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.AbstractC17785d
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.observers.AbstractC18554f
    public boolean hasCustomOnError() {
        return this.onError != this;
    }
}
