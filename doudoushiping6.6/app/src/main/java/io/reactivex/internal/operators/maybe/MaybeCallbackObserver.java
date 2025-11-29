package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.observers.AbstractC18554f;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18554f, AbstractC18584t<T> {
    private static final long serialVersionUID = -6076952298809384986L;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;
    final AbstractC17773g<? super T> onSuccess;

    public MaybeCallbackObserver(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar) {
        this.onSuccess = gVar;
        this.onError = gVar2;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.AbstractC18584t
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // io.reactivex.AbstractC18584t
    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.AbstractC18584t
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
    }

    @Override // io.reactivex.observers.AbstractC18554f
    public boolean hasCustomOnError() {
        return this.onError != Functions.f56469f;
    }
}
