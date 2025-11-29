package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableTimeoutTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57038c;

    /* renamed from: d */
    final TimeUnit f57039d;

    /* renamed from: e */
    final AbstractC17743ah f57040e;

    /* renamed from: f */
    final AbstractC20359b<? extends T> f57041f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$b */
    /* loaded from: classes.dex */
    public interface AbstractC17978b {
        void onTimeout(long j);
    }

    public FlowableTimeoutTimed(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC20359b<? extends T> bVar) {
        super(jVar);
        this.f57038c = j;
        this.f57039d = timeUnit;
        this.f57040e = ahVar;
        this.f57041f = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (this.f57041f == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(cVar, this.f57038c, this.f57039d, this.f57040e.mo16608b());
            cVar.onSubscribe(timeoutSubscriber);
            timeoutSubscriber.startTimeout(0L);
            this.f57088b.m16385a((AbstractC18541o) timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(cVar, this.f57038c, this.f57039d, this.f57040e.mo16608b(), this.f57041f);
        cVar.onSubscribe(timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.startTimeout(0L);
        this.f57088b.m16385a((AbstractC18541o) timeoutFallbackSubscriber);
    }

    /* loaded from: classes.dex */
    static final class TimeoutSubscriber<T> extends AtomicLong implements AbstractC17978b, AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 3764492702657003550L;
        final AbstractC20360c<? super T> actual;
        final long timeout;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<AbstractC20361d> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        TimeoutSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2) {
            this.actual = cVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.task.get().dispose();
                    this.actual.onNext(t);
                    startTimeout(j2);
                }
            }
        }

        void startTimeout(long j) {
            this.task.replace(this.worker.mo16603a(new RunnableC17979c(j, this), this.timeout, this.unit));
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                this.worker.dispose();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.AbstractC17978b
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                this.actual.onError(new TimeoutException());
                this.worker.dispose();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$c */
    /* loaded from: classes.dex */
    public static final class RunnableC17979c implements Runnable {

        /* renamed from: a */
        final AbstractC17978b f57044a;

        /* renamed from: b */
        final long f57045b;

        RunnableC17979c(long j, AbstractC17978b bVar) {
            this.f57045b = j;
            this.f57044a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f57044a.onTimeout(this.f57045b);
        }
    }

    /* loaded from: classes.dex */
    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements AbstractC17978b, AbstractC18541o<T> {
        private static final long serialVersionUID = 3764492702657003550L;
        final AbstractC20360c<? super T> actual;
        long consumed;
        AbstractC20359b<? extends T> fallback;
        final long timeout;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;
        final SequentialDisposable task = new SequentialDisposable();
        final AtomicReference<AbstractC20361d> upstream = new AtomicReference<>();
        final AtomicLong index = new AtomicLong();

        TimeoutFallbackSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2, AbstractC20359b<? extends T> bVar) {
            this.actual = cVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar2;
            this.fallback = bVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this.upstream, dVar)) {
                setSubscription(dVar);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = this.index.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.index.compareAndSet(j, j2)) {
                    this.task.get().dispose();
                    this.consumed++;
                    this.actual.onNext(t);
                    startTimeout(j2);
                }
            }
        }

        void startTimeout(long j) {
            this.task.replace(this.worker.mo16603a(new RunnableC17979c(j, this), this.timeout, this.unit));
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onError(th);
                this.worker.dispose();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.task.dispose();
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.AbstractC17978b
        public void onTimeout(long j) {
            if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.cancel(this.upstream);
                long j2 = this.consumed;
                if (j2 != 0) {
                    produced(j2);
                }
                AbstractC20359b<? extends T> bVar = this.fallback;
                this.fallback = null;
                bVar.subscribe(new C17977a(this.actual, this));
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.worker.dispose();
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableTimeoutTimed$a */
    /* loaded from: classes.dex */
    static final class C17977a<T> implements AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57042a;

        /* renamed from: b */
        final SubscriptionArbiter f57043b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C17977a(AbstractC20360c<? super T> cVar, SubscriptionArbiter subscriptionArbiter) {
            this.f57042a = cVar;
            this.f57043b = subscriptionArbiter;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            this.f57043b.setSubscription(dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57042a.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57042a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57042a.onComplete();
        }
    }
}
