package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRetryPredicate<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17784r<? super Throwable> f56963c;

    /* renamed from: d */
    final long f56964d;

    public FlowableRetryPredicate(AbstractC18536j<T> jVar, long j, AbstractC17784r<? super Throwable> rVar) {
        super(jVar);
        this.f56963c = rVar;
        this.f56964d = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter();
        cVar.onSubscribe(subscriptionArbiter);
        new RetrySubscriber(cVar, this.f56964d, this.f56963c, subscriptionArbiter, this.f57088b).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RetrySubscriber<T> extends AtomicInteger implements AbstractC18541o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC20360c<? super T> actual;
        final AbstractC17784r<? super Throwable> predicate;
        long produced;
        long remaining;

        /* renamed from: sa */
        final SubscriptionArbiter f56965sa;
        final AbstractC20359b<? extends T> source;

        RetrySubscriber(AbstractC20360c<? super T> cVar, long j, AbstractC17784r<? super Throwable> rVar, SubscriptionArbiter subscriptionArbiter, AbstractC20359b<? extends T> bVar) {
            this.actual = cVar;
            this.f56965sa = subscriptionArbiter;
            this.source = bVar;
            this.predicate = rVar;
            this.remaining = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f56965sa.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j == 0) {
                this.actual.onError(th);
                return;
            }
            try {
                if (!this.predicate.test(th)) {
                    this.actual.onError(th);
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.actual.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f56965sa.isCancelled()) {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        this.f56965sa.produced(j);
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
