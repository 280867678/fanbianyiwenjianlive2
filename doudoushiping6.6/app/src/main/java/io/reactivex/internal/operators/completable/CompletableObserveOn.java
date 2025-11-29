package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableObserveOn extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56600a;

    /* renamed from: b */
    final AbstractC17743ah f56601b;

    public CompletableObserveOn(AbstractC17814g gVar, AbstractC17743ah ahVar) {
        this.f56600a = gVar;
        this.f56601b = ahVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56600a.mo16999a(new ObserveOnCompletableObserver(dVar, this.f56601b));
    }

    /* loaded from: classes.dex */
    static final class ObserveOnCompletableObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final AbstractC17785d actual;
        Throwable error;
        final AbstractC17743ah scheduler;

        ObserveOnCompletableObserver(AbstractC17785d dVar, AbstractC17743ah ahVar) {
            this.actual = dVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.mo16610a(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.actual.onError(th);
                return;
            }
            this.actual.onComplete();
        }
    }
}
