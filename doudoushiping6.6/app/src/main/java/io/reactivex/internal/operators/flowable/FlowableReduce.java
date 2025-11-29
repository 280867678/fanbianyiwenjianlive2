package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableReduce<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17769c<T, T, T> f56930c;

    public FlowableReduce(AbstractC18536j<T> jVar, AbstractC17769c<T, T, T> cVar) {
        super(jVar);
        this.f56930c = cVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new ReduceSubscriber(cVar, this.f56930c));
    }

    /* loaded from: classes.dex */
    static final class ReduceSubscriber<T> extends DeferredScalarSubscription<T> implements AbstractC18541o<T> {
        private static final long serialVersionUID = -4663883003264602070L;
        final AbstractC17769c<T, T, T> reducer;

        /* renamed from: s */
        AbstractC20361d f56931s;

        ReduceSubscriber(AbstractC20360c<? super T> cVar, AbstractC17769c<T, T, T> cVar2) {
            super(cVar);
            this.reducer = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56931s, dVar)) {
                this.f56931s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.f56931s != SubscriptionHelper.CANCELLED) {
                T t2 = this.value;
                if (t2 == null) {
                    this.value = t;
                    return;
                }
                try {
                    this.value = (T) C17871a.m16931a((Object) this.reducer.apply(t2, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56931s.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f56931s == SubscriptionHelper.CANCELLED) {
                C17793a.m17090a(th);
                return;
            }
            this.f56931s = SubscriptionHelper.CANCELLED;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.f56931s != SubscriptionHelper.CANCELLED) {
                this.f56931s = SubscriptionHelper.CANCELLED;
                T t = this.value;
                if (t != null) {
                    complete(t);
                } else {
                    this.actual.onComplete();
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.f56931s.cancel();
            this.f56931s = SubscriptionHelper.CANCELLED;
        }
    }
}
