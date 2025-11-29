package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableTimer extends AbstractC17725a {

    /* renamed from: a */
    final long f56606a;

    /* renamed from: b */
    final TimeUnit f56607b;

    /* renamed from: c */
    final AbstractC17743ah f56608c;

    public CompletableTimer(long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f56606a = j;
        this.f56607b = timeUnit;
        this.f56608c = ahVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        TimerDisposable timerDisposable = new TimerDisposable(dVar);
        dVar.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.f56608c.mo16609a(timerDisposable, this.f56606a, this.f56607b));
    }

    /* loaded from: classes.dex */
    static final class TimerDisposable extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 3167244060586201109L;
        final AbstractC17785d actual;

        TimerDisposable(AbstractC17785d dVar) {
            this.actual = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        void setFuture(AbstractC17789b bVar) {
            DisposableHelper.replace(this, bVar);
        }
    }
}
