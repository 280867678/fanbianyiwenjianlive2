package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements AbstractC17742ag<T> {
    private static final long serialVersionUID = -266195175408988651L;

    /* renamed from: s */
    protected AbstractC17789b f56508s;

    public DeferredScalarObserver(AbstractC17742ag<? super R> agVar) {
        super(agVar);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (DisposableHelper.validate(this.f56508s, bVar)) {
            this.f56508s = bVar;
            this.actual.onSubscribe(this);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        this.value = null;
        error(th);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        T t = this.value;
        if (t != null) {
            this.value = null;
            complete(t);
            return;
        }
        complete();
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        super.dispose();
        this.f56508s.dispose();
    }
}
