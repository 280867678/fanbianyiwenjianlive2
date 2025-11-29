package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableThrottleFirstTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57027c;

    /* renamed from: d */
    final TimeUnit f57028d;

    /* renamed from: e */
    final AbstractC17743ah f57029e;

    public FlowableThrottleFirstTimed(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(jVar);
        this.f57027c = j;
        this.f57028d = timeUnit;
        this.f57029e = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new DebounceTimedSubscriber(new C18583e(cVar), this.f57027c, this.f57028d, this.f57029e.mo16608b()));
    }

    /* loaded from: classes.dex */
    static final class DebounceTimedSubscriber<T> extends AtomicLong implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = -9102637559663639004L;
        final AbstractC20360c<? super T> actual;
        boolean done;
        volatile boolean gate;

        /* renamed from: s */
        AbstractC20361d f57030s;
        final long timeout;
        final SequentialDisposable timer = new SequentialDisposable();
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;

        DebounceTimedSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2) {
            this.actual = cVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57030s, dVar)) {
                this.f57030s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done && !this.gate) {
                this.gate = true;
                if (get() != 0) {
                    this.actual.onNext(t);
                    C18521b.m16574c(this, 1L);
                    AbstractC17789b bVar = this.timer.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    this.timer.replace(this.worker.mo16603a(this, this.timeout, this.unit));
                    return;
                }
                this.done = true;
                cancel();
                this.actual.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.gate = false;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
            this.worker.dispose();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57030s.cancel();
            this.worker.dispose();
        }
    }
}
