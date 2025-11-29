package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.C18501l;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableInterval extends AbstractC18590z<Long> {

    /* renamed from: a */
    final AbstractC17743ah f57852a;

    /* renamed from: b */
    final long f57853b;

    /* renamed from: c */
    final long f57854c;

    /* renamed from: d */
    final TimeUnit f57855d;

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f57853b = j;
        this.f57854c = j2;
        this.f57855d = timeUnit;
        this.f57852a = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super Long> agVar) {
        IntervalObserver intervalObserver = new IntervalObserver(agVar);
        agVar.onSubscribe(intervalObserver);
        AbstractC17743ah ahVar = this.f57852a;
        if (ahVar instanceof C18501l) {
            AbstractC17743ah.AbstractC17746c b = ahVar.mo16608b();
            intervalObserver.setResource(b);
            b.mo16638a(intervalObserver, this.f57853b, this.f57854c, this.f57855d);
            return;
        }
        intervalObserver.setResource(ahVar.mo16614a(intervalObserver, this.f57853b, this.f57854c, this.f57855d));
    }

    /* loaded from: classes.dex */
    static final class IntervalObserver extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        final AbstractC17742ag<? super Long> actual;
        long count;

        IntervalObserver(AbstractC17742ag<? super Long> agVar) {
            this.actual = agVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                AbstractC17742ag<? super Long> agVar = this.actual;
                long j = this.count;
                this.count = 1 + j;
                agVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }
}
