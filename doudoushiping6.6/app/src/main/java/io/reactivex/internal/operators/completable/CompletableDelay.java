package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableDelay extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56586a;

    /* renamed from: b */
    final long f56587b;

    /* renamed from: c */
    final TimeUnit f56588c;

    /* renamed from: d */
    final AbstractC17743ah f56589d;

    /* renamed from: e */
    final boolean f56590e;

    public CompletableDelay(AbstractC17814g gVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        this.f56586a = gVar;
        this.f56587b = j;
        this.f56588c = timeUnit;
        this.f56589d = ahVar;
        this.f56590e = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        this.f56586a.mo16999a(new Delay(dVar, this.f56587b, this.f56588c, this.f56589d, this.f56590e));
    }

    /* loaded from: classes.dex */
    static final class Delay extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 465972761105851022L;
        final long delay;
        final boolean delayError;
        final AbstractC17785d downstream;
        Throwable error;
        final AbstractC17743ah scheduler;
        final TimeUnit unit;

        Delay(AbstractC17785d dVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
            this.downstream = dVar;
            this.delay = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
            this.delayError = z;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.mo16609a(this, this.delay, this.unit));
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.mo16609a(this, this.delayError ? this.delay : 0L, this.unit));
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            this.error = null;
            if (th != null) {
                this.downstream.onError(th);
            } else {
                this.downstream.onComplete();
            }
        }
    }
}
