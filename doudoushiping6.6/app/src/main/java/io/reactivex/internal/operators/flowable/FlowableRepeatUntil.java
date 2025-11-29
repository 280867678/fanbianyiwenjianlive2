package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.p468c.AbstractC17771e;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableRepeatUntil<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17771e f56940c;

    public FlowableRepeatUntil(AbstractC18536j<T> jVar, AbstractC17771e eVar) {
        super(jVar);
        this.f56940c = eVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super T> cVar) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter();
        cVar.onSubscribe(subscriptionArbiter);
        new RepeatSubscriber(cVar, this.f56940c, subscriptionArbiter, this.f57088b).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RepeatSubscriber<T> extends AtomicInteger implements AbstractC18541o<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC20360c<? super T> actual;
        long produced;

        /* renamed from: sa */
        final SubscriptionArbiter f56941sa;
        final AbstractC20359b<? extends T> source;
        final AbstractC17771e stop;

        RepeatSubscriber(AbstractC20360c<? super T> cVar, AbstractC17771e eVar, SubscriptionArbiter subscriptionArbiter, AbstractC20359b<? extends T> bVar) {
            this.actual = cVar;
            this.f56941sa = subscriptionArbiter;
            this.source = bVar;
            this.stop = eVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f56941sa.setSubscription(dVar);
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
            try {
                if (this.stop.getAsBoolean()) {
                    this.actual.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f56941sa.isCancelled()) {
                    long j = this.produced;
                    if (j != 0) {
                        this.produced = 0L;
                        this.f56941sa.produced(j);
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
