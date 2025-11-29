package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableTakeLastOne<T> extends AbstractC17985a<T, T> {
    public FlowableTakeLastOne(AbstractC18536j<T> jVar) {
        super(jVar);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new TakeLastOneSubscriber(cVar));
    }

    /* loaded from: classes.dex */
    static final class TakeLastOneSubscriber<T> extends DeferredScalarSubscription<T> implements AbstractC18541o<T> {
        private static final long serialVersionUID = -5467847744262967226L;

        /* renamed from: s */
        AbstractC20361d f57017s;

        TakeLastOneSubscriber(AbstractC20360c<? super T> cVar) {
            super(cVar);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57017s, dVar)) {
                this.f57017s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.value = t;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.value = null;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            T t = this.value;
            if (t != null) {
                complete(t);
            } else {
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f57017s.cancel();
        }
    }
}
