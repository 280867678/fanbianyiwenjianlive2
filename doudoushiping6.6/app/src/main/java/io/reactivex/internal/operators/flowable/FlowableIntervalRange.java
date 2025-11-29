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
public final class FlowableIntervalRange extends AbstractC18536j<Long> {

    /* renamed from: b */
    final AbstractC17743ah f56863b;

    /* renamed from: c */
    final long f56864c;

    /* renamed from: d */
    final long f56865d;

    /* renamed from: e */
    final long f56866e;

    /* renamed from: f */
    final long f56867f;

    /* renamed from: g */
    final TimeUnit f56868g;

    public FlowableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f56866e = j3;
        this.f56867f = j4;
        this.f56868g = timeUnit;
        this.f56863b = ahVar;
        this.f56864c = j;
        this.f56865d = j2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Long> cVar) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(cVar, this.f56864c, this.f56865d);
        cVar.onSubscribe(intervalRangeSubscriber);
        AbstractC17743ah ahVar = this.f56863b;
        if (ahVar instanceof C18501l) {
            AbstractC17743ah.AbstractC17746c b = ahVar.mo16608b();
            intervalRangeSubscriber.setResource(b);
            b.mo16638a(intervalRangeSubscriber, this.f56866e, this.f56867f, this.f56868g);
            return;
        }
        intervalRangeSubscriber.setResource(ahVar.mo16614a(intervalRangeSubscriber, this.f56866e, this.f56867f, this.f56868g));
    }

    /* loaded from: classes.dex */
    static final class IntervalRangeSubscriber extends AtomicLong implements Runnable, AbstractC20361d {
        private static final long serialVersionUID = -2809475196591179431L;
        final AbstractC20360c<? super Long> actual;
        long count;
        final long end;
        final AtomicReference<AbstractC17789b> resource = new AtomicReference<>();

        IntervalRangeSubscriber(AbstractC20360c<? super Long> cVar, long j, long j2) {
            this.actual = cVar;
            this.count = j;
            this.end = j2;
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
            if (this.resource.get() != DisposableHelper.DISPOSED) {
                long j = get();
                if (j != 0) {
                    long j2 = this.count;
                    this.actual.onNext(Long.valueOf(j2));
                    if (j2 == this.end) {
                        if (this.resource.get() != DisposableHelper.DISPOSED) {
                            this.actual.onComplete();
                        }
                        DisposableHelper.dispose(this.resource);
                        return;
                    }
                    this.count = j2 + 1;
                    if (j != Long.MAX_VALUE) {
                        decrementAndGet();
                        return;
                    }
                    return;
                }
                AbstractC20360c<? super Long> cVar = this.actual;
                cVar.onError(new MissingBackpressureException("Can't deliver value " + this.count + " due to lack of requests"));
                DisposableHelper.dispose(this.resource);
            }
        }

        public void setResource(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this.resource, bVar);
        }
    }
}
