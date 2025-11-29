package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final AbstractC17767a onComplete;
    final AbstractC17773g<? super Throwable> onError;
    final AbstractC17784r<? super T> onNext;

    public ForEachWhileObserver(AbstractC17784r<? super T> rVar, AbstractC17773g<? super Throwable> gVar, AbstractC17767a aVar) {
        this.onNext = rVar;
        this.onError = gVar;
        this.onComplete = aVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (!this.done) {
            try {
                if (!this.onNext.test(t)) {
                    dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (this.done) {
            C17793a.m17090a(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.done) {
            this.done = true;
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
        return DisposableHelper.isDisposed(get());
    }
}
