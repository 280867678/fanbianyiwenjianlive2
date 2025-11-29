package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableUnsubscribeOn<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17743ah f57051c;

    public FlowableUnsubscribeOn(AbstractC18536j<T> jVar, AbstractC17743ah ahVar) {
        super(jVar);
        this.f57051c = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new UnsubscribeSubscriber(cVar, this.f57051c));
    }

    /* loaded from: classes.dex */
    static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 1015244841293359600L;
        final AbstractC20360c<? super T> actual;

        /* renamed from: s */
        AbstractC20361d f57052s;
        final AbstractC17743ah scheduler;

        UnsubscribeSubscriber(AbstractC20360c<? super T> cVar, AbstractC17743ah ahVar) {
            this.actual = cVar;
            this.scheduler = ahVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57052s, dVar)) {
                this.f57052s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!get()) {
                this.actual.onNext(t);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (get()) {
                C17793a.m17090a(th);
            } else {
                this.actual.onError(th);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!get()) {
                this.actual.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57052s.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.mo16610a(new RunnableC17980a());
            }
        }

        /* renamed from: io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn$UnsubscribeSubscriber$a */
        /* loaded from: classes.dex */
        final class RunnableC17980a implements Runnable {
            RunnableC17980a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeSubscriber.this.f57052s.cancel();
            }
        }
    }
}
