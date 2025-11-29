package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.util.C18533n;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final AbstractC17882j<T> parent;
    final int prefetch;
    AbstractC17831o<T> queue;

    public InnerQueuedObserver(AbstractC17882j<T> jVar, int i) {
        this.parent = jVar;
        this.prefetch = i;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            if (bVar instanceof AbstractC17826j) {
                AbstractC17826j jVar = (AbstractC17826j) bVar;
                int requestFusion = jVar.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = jVar;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = jVar;
                    return;
                }
            }
            this.queue = C18533n.m16529a(-this.prefetch);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    public void setDone() {
        this.done = true;
    }

    public AbstractC17831o<T> queue() {
        return this.queue;
    }

    public int fusionMode() {
        return this.fusionMode;
    }
}
