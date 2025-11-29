package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRepeat<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f56938c;

    public FlowableRepeat(AbstractC18536j<T> jVar, long j) {
        super(jVar);
        this.f56938c = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter();
        cVar.onSubscribe(subscriptionArbiter);
        long j = this.f56938c;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j - 1;
        }
        new RepeatSubscriber(cVar, j2, subscriptionArbiter, this.f57088b).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements AbstractC18541o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC20360c<? super T> actual;
        long produced;
        long remaining;

        /* renamed from: sa */
        final SubscriptionArbiter f56939sa;
        final AbstractC20359b<? extends T> source;

        RepeatSubscriber(AbstractC20360c<? super T> cVar, long j, SubscriptionArbiter subscriptionArbiter, AbstractC20359b<? extends T> bVar) {
            this.actual = cVar;
            this.f56939sa = subscriptionArbiter;
            this.source = bVar;
            this.remaining = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f56939sa.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j != 0) {
                subscribeNext();
            } else {
                this.actual.onComplete();
            }
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f56939sa.isCancelled()) {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        this.f56939sa.produced(j);
                    }
                    this.source.subscribe(this);
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }
}
