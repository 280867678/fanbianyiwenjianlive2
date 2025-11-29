package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class FlowableLimit<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f56873c;

    public FlowableLimit(AbstractC18536j<T> jVar, long j) {
        super(jVar);
        this.f56873c = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new LimitSubscriber(cVar, this.f56873c));
    }

    /* loaded from: classes.dex */
    static final class LimitSubscriber<T> extends AtomicLong implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 2288246011222124525L;
        final AbstractC20360c<? super T> actual;
        long remaining;
        AbstractC20361d upstream;

        LimitSubscriber(AbstractC20360c<? super T> cVar, long j) {
            this.actual = cVar;
            this.remaining = j;
            lazySet(j);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (!SubscriptionHelper.validate(this.upstream, dVar)) {
                return;
            }
            if (this.remaining == 0) {
                dVar.cancel();
                EmptySubscription.complete(this.actual);
                return;
            }
            this.upstream = dVar;
            this.actual.onSubscribe(this);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = this.remaining;
            if (j > 0) {
                long j2 = j - 1;
                this.remaining = j2;
                this.actual.onNext(t);
                if (j2 == 0) {
                    this.upstream.cancel();
                    this.actual.onComplete();
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.remaining > 0) {
                this.remaining = 0L;
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.remaining > 0) {
                this.remaining = 0L;
                this.actual.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.validate(j)) {
                do {
                    j2 = get();
                    if (j2 != 0) {
                        j3 = j2 <= j ? j2 : j;
                    } else {
                        return;
                    }
                } while (!compareAndSet(j2, j2 - j3));
                this.upstream.request(j3);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.upstream.cancel();
        }
    }
}
