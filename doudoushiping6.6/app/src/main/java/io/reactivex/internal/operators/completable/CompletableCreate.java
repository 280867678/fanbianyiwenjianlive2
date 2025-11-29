package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17766c;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17792e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableCreate extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17792e f56585a;

    public CompletableCreate(AbstractC17792e eVar) {
        this.f56585a = eVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        Emitter emitter = new Emitter(dVar);
        dVar.onSubscribe(emitter);
        try {
            this.f56585a.m17118a(emitter);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            emitter.onError(th);
        }
    }

    /* loaded from: classes.dex */
    static final class Emitter extends AtomicReference<AbstractC17789b> implements AbstractC17766c, AbstractC17789b {
        private static final long serialVersionUID = -2467358622224974244L;
        final AbstractC17785d actual;

        Emitter(AbstractC17785d dVar) {
            this.actual = dVar;
        }

        @Override // io.reactivex.AbstractC17766c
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

        @Override // io.reactivex.AbstractC17766c
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17766c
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

        @Override // io.reactivex.AbstractC17766c
        public void setDisposable(AbstractC17789b bVar) {
            DisposableHelper.set(this, bVar);
        }

        @Override // io.reactivex.AbstractC17766c
        public void setCancellable(AbstractC17772f fVar) {
            setDisposable(new CancellableDisposable(fVar));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.AbstractC17766c, io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }
}
