package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.p468c.AbstractC17770d;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17770d<? super Integer, ? super Throwable> f56961c;

    public FlowableRetryBiPredicate(AbstractC18536j<T> jVar, AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        super(jVar);
        this.f56961c = dVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter();
        cVar.onSubscribe(subscriptionArbiter);
        new RetryBiSubscriber(cVar, this.f56961c, subscriptionArbiter, this.f57088b).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RetryBiSubscriber<T> extends AtomicInteger implements AbstractC18541o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC20360c<? super T> actual;
        final AbstractC17770d<? super Integer, ? super Throwable> predicate;
        long produced;
        int retries;

        /* renamed from: sa */
        final SubscriptionArbiter f56962sa;
        final AbstractC20359b<? extends T> source;

        RetryBiSubscriber(AbstractC20360c<? super T> cVar, AbstractC17770d<? super Integer, ? super Throwable> dVar, SubscriptionArbiter subscriptionArbiter, AbstractC20359b<? extends T> bVar) {
            this.actual = cVar;
            this.f56962sa = subscriptionArbiter;
            this.source = bVar;
            this.predicate = dVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f56962sa.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.produced++;
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            try {
                AbstractC17770d<? super Integer, ? super Throwable> dVar = this.predicate;
                int i = this.retries + 1;
                this.retries = i;
                if (!dVar.mo16929a(Integer.valueOf(i), th)) {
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
                while (!this.f56962sa.isCancelled()) {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        this.f56962sa.produced(j);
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
