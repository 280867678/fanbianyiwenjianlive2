package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.C18501l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableInterval extends AbstractC18536j<Long> {

    /* renamed from: b */
    final AbstractC17743ah f56859b;

    /* renamed from: c */
    final long f56860c;

    /* renamed from: d */
    final long f56861d;

    /* renamed from: e */
    final TimeUnit f56862e;

    public FlowableInterval(long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f56860c = j;
        this.f56861d = j2;
        this.f56862e = timeUnit;
        this.f56859b = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Long> cVar) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(cVar);
        cVar.onSubscribe(intervalSubscriber);
        AbstractC17743ah ahVar = this.f56859b;
        if (ahVar instanceof C18501l) {
            AbstractC17743ah.AbstractC17746c b = ahVar.mo16608b();
            intervalSubscriber.setResource(b);
            b.mo16638a(intervalSubscriber, this.f56860c, this.f56861d, this.f56862e);
            return;
        }
        intervalSubscriber.setResource(ahVar.mo16614a(intervalSubscriber, this.f56860c, this.f56861d, this.f56862e));
    }

    /* loaded from: classes.dex */
    static final class IntervalSubscriber extends AtomicLong implements Runnable, AbstractC20361d {
        private static final long serialVersionUID = -2809475196591179431L;
        final AbstractC20360c<? super Long> actual;
        long count;
        final AtomicReference<AbstractC17789b> resource = new AtomicReference<>();

        IntervalSubscriber(AbstractC20360c<? super Long> cVar) {
            this.actual = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            DisposableHelper.dispose(this.resource);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.resource.get() == DisposableHelper.DISPOSED) {
                return;
            }
            if (get() != 0) {
                AbstractC20360c<? super Long> cVar = this.actual;
                long j = this.count;
                this.count = j + 1;
                cVar.onNext(Long.valueOf(j));
                C18521b.m16574c(this, 1L);
                return;
            }
            AbstractC20360c<? super Long> cVar2 = this.actual;
            cVar2.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
            DisposableHelper.dispose(this.resource);
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }
}
