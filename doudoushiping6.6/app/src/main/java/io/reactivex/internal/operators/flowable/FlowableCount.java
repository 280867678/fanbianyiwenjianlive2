package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableCount<T> extends AbstractC17985a<T, Long> {
    public FlowableCount(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super Long> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new CountSubscriber(cVar));
    }

    /* loaded from: classes.dex */
    static final class CountSubscriber extends DeferredScalarSubscription<Long> implements AbstractC18541o<Object> {
        private static final long serialVersionUID = 4973004223787171406L;
        long count;

        /* renamed from: s */
        AbstractC20361d f56765s;

        CountSubscriber(AbstractC20360c<? super Long> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56765s, dVar)) {
                this.f56765s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            this.count++;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            complete(Long.valueOf(this.count));
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f56765s.cancel();
        }
    }
}
