package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18573s;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18585u;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeCreate<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC18585u<T> f57483a;

    public MaybeCreate(AbstractC18585u<T> uVar) {
        this.f57483a = uVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        Emitter emitter = new Emitter(tVar);
        tVar.onSubscribe(emitter);
        try {
            this.f57483a.m15540a(emitter);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            emitter.onError(th);
        }
    }

    /* loaded from: classes.dex */
    static final class Emitter<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18573s<T> {
        private static final long serialVersionUID = -2467358622224974244L;
        final AbstractC18584t<? super T> actual;

        Emitter(AbstractC18584t<? super T> tVar) {
            this.actual = tVar;
        }

        @Override // io.reactivex.AbstractC18573s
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

        @Override // io.reactivex.AbstractC18573s
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC18573s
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

        @Override // io.reactivex.AbstractC18573s
        public void onComplete() {
            AbstractC17789b andSet;
            if (get() != DisposableHelper.DISPOSED && (andSet = getAndSet(DisposableHelper.DISPOSED)) != DisposableHelper.DISPOSED) {
                try {
                    this.actual.onComplete();
                } finally {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            }
        }

        @Override // io.reactivex.AbstractC18573s
        public void setDisposable(AbstractC17789b bVar) {
            DisposableHelper.set(this, bVar);
        }

        @Override // io.reactivex.AbstractC18573s
        public void setCancellable(AbstractC17772f fVar) {
            setDisposable(new CancellableDisposable(fVar));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }
}
