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
public final class ObservableIntervalRange extends AbstractC18590z<Long> {

    /* renamed from: a */
    final AbstractC17743ah f57856a;

    /* renamed from: b */
    final long f57857b;

    /* renamed from: c */
    final long f57858c;

    /* renamed from: d */
    final long f57859d;

    /* renamed from: e */
    final long f57860e;

    /* renamed from: f */
    final TimeUnit f57861f;

    public ObservableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f57859d = j3;
        this.f57860e = j4;
        this.f57861f = timeUnit;
        this.f57856a = ahVar;
        this.f57857b = j;
        this.f57858c = j2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super Long> agVar) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(agVar, this.f57857b, this.f57858c);
        agVar.onSubscribe(intervalRangeObserver);
        AbstractC17743ah ahVar = this.f57856a;
        if (ahVar instanceof C18501l) {
            AbstractC17743ah.AbstractC17746c b = ahVar.mo16608b();
            intervalRangeObserver.setResource(b);
            b.mo16638a(intervalRangeObserver, this.f57859d, this.f57860e, this.f57861f);
            return;
        }
        intervalRangeObserver.setResource(ahVar.mo16614a(intervalRangeObserver, this.f57859d, this.f57860e, this.f57861f));
    }

    /* loaded from: classes.dex */
    static final class IntervalRangeObserver extends AtomicReference<AbstractC17789b> implements AbstractC17789b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        final AbstractC17742ag<? super Long> actual;
        long count;
        final long end;

        IntervalRangeObserver(AbstractC17742ag<? super Long> agVar, long j, long j2) {
            this.actual = agVar;
            this.count = j;
            this.end = j2;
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
            if (!isDisposed()) {
                long j = this.count;
                this.actual.onNext(Long.valueOf(j));
                if (j == this.end) {
                    DisposableHelper.dispose(this);
                    this.actual.onComplete();
                    return;
                }
                this.count = j + 1;
            }
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }
}
