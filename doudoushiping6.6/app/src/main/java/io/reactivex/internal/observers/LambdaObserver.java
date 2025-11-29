package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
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

/* loaded from: classes2.dex */
public final class LambdaObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b, AbstractC18554f {
    private static final long serialVersionUID = -7251123623727029452L;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;
    final AbstractC17773g<? super T> onNext;
    final AbstractC17773g<? super AbstractC17789b> onSubscribe;

    public LambdaObserver(AbstractC17773g<? super T> gVar, AbstractC17773g<? super Throwable> gVar2, AbstractC17767a aVar, AbstractC17773g<? super AbstractC17789b> gVar3) {
        this.onNext = gVar;
        this.onError = gVar2;
        this.onComplete = aVar;
        this.onSubscribe = gVar3;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                bVar.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                get().dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                C17793a.m17090a(new CompositeException(th, th2));
            }
        } else {
            C17793a.m17090a(th);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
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
        return this.onError != Functions.f56469f;
    }
}
