package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableAll<T> extends AbstractC17985a<T, Boolean> {

    /* renamed from: c */
    final AbstractC17784r<? super T> f56703c;

    public FlowableAll(AbstractC18536j<T> jVar, AbstractC17784r<? super T> rVar) {
        super(jVar);
        this.f56703c = rVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super Boolean> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new AllSubscriber(cVar, this.f56703c));
    }

    /* loaded from: classes.dex */
    static final class AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements AbstractC18541o<T> {
        private static final long serialVersionUID = -3521127104134758517L;
        boolean done;
        final AbstractC17784r<? super T> predicate;

        /* renamed from: s */
        AbstractC20361d f56704s;

        AllSubscriber(AbstractC20360c<? super Boolean> cVar, AbstractC17784r<? super T> rVar) {
            super(cVar);
            this.predicate = rVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56704s, dVar)) {
                this.f56704s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                try {
                    if (!this.predicate.test(t)) {
                        this.done = true;
                        this.f56704s.cancel();
                        complete(false);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56704s.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                complete(true);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f56704s.cancel();
        }
    }
}
