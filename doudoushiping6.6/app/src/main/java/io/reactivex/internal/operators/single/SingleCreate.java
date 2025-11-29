package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17750ak;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17752am;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleCreate<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17752am<T> f58628a;

    public SingleCreate(AbstractC17752am<T> amVar) {
        this.f58628a = amVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        Emitter emitter = new Emitter(alVar);
        alVar.onSubscribe(emitter);
        try {
            this.f58628a.m17167a(emitter);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            emitter.onError(th);
        }
    }

    /* loaded from: classes.dex */
    static final class Emitter<T> extends AtomicReference<AbstractC17789b> implements AbstractC17750ak<T>, AbstractC17789b {
        private static final long serialVersionUID = -2467358622224974244L;
        final AbstractC17751al<? super T> actual;

        Emitter(AbstractC17751al<? super T> alVar) {
            this.actual = alVar;
        }

        @Override // io.reactivex.AbstractC17750ak
        public void onSuccess(T t) {
            AbstractC17789b andSet;
            if (get() != DisposableHelper.DISPOSED && (andSet = getAndSet(DisposableHelper.DISPOSED)) != DisposableHelper.DISPOSED) {
                try {
                    if (t == null) {
                        this.actual.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        this.actual.onSuccess(t);
                    }
                    if (andSet != null) {
                        andSet.dispose();
                    }
                } catch (Throwable th) {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                    throw th;
                }
            }
        }

        @Override // io.reactivex.AbstractC17750ak
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17750ak
        public boolean tryOnError(Throwable th) {
            AbstractC17789b andSet;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (get() == DisposableHelper.DISPOSED || (andSet = getAndSet(DisposableHelper.DISPOSED)) == DisposableHelper.DISPOSED) {
                return false;
            }
            try {
                this.actual.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        @Override // io.reactivex.AbstractC17750ak
        public void setDisposable(AbstractC17789b bVar) {
            DisposableHelper.set(this, bVar);
        }

        @Override // io.reactivex.AbstractC17750ak
        public void setCancellable(AbstractC17772f fVar) {
            setDisposable(new CancellableDisposable(fVar));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.AbstractC17750ak, io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }
}
