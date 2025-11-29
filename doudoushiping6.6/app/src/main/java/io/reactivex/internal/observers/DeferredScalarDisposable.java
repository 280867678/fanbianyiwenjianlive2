package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.p470e.C17793a;

/* loaded from: classes.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final AbstractC17742ag<? super T> actual;
    protected T value;

    public DeferredScalarDisposable(AbstractC17742ag<? super T> agVar) {
        this.actual = agVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17827k
    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) == 0) {
            AbstractC17742ag<? super T> agVar = this.actual;
            if (i == 8) {
                this.value = t;
                lazySet(16);
                agVar.onNext(null);
            } else {
                lazySet(2);
                agVar.onNext(t);
            }
            if (get() != 4) {
                agVar.onComplete();
            }
        }
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            C17793a.m17090a(th);
            return;
        }
        lazySet(2);
        this.actual.onError(th);
    }

    public final void complete() {
        if ((get() & 54) == 0) {
            lazySet(2);
            this.actual.onComplete();
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return get() == 4;
    }
}
