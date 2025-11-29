package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableTake<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57014c;

    public FlowableTake(AbstractC18536j<T> jVar, long j) {
        super(jVar);
        this.f57014c = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new TakeSubscriber(cVar, this.f57014c));
    }

    /* loaded from: classes.dex */
    static final class TakeSubscriber<T> extends AtomicBoolean implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -5636543848937116287L;
        final AbstractC20360c<? super T> actual;
        boolean done;
        final long limit;
        long remaining;
        AbstractC20361d subscription;

        /* JADX INFO: Access modifiers changed from: package-private */
        public TakeSubscriber(AbstractC20360c<? super T> cVar, long j) {
            this.actual = cVar;
            this.limit = j;
            this.remaining = j;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.subscription, dVar)) {
                this.subscription = dVar;
                if (this.limit == 0) {
                    dVar.cancel();
                    this.done = true;
                    EmptySubscription.complete(this.actual);
                    return;
                }
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                long j = this.remaining;
                this.remaining = j - 1;
                if (j > 0) {
                    boolean z = this.remaining == 0;
                    this.actual.onNext(t);
                    if (z) {
                        this.subscription.cancel();
                        onComplete();
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.done) {
                this.done = true;
                this.subscription.cancel();
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.actual.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                if (get() || !compareAndSet(false, true) || j < this.limit) {
                    this.subscription.request(j);
                } else {
                    this.subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.subscription.cancel();
        }
    }
}
