package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes2.dex */
public final class FlowableSkipLastTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f56997c;

    /* renamed from: d */
    final TimeUnit f56998d;

    /* renamed from: e */
    final AbstractC17743ah f56999e;

    /* renamed from: f */
    final int f57000f;

    /* renamed from: g */
    final boolean f57001g;

    public FlowableSkipLastTimed(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
        super(jVar);
        this.f56997c = j;
        this.f56998d = timeUnit;
        this.f56999e = ahVar;
        this.f57000f = i;
        this.f57001g = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new SkipLastTimedSubscriber(cVar, this.f56997c, this.f56998d, this.f56999e, this.f57000f, this.f57001g));
    }

    /* loaded from: classes.dex */
    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -5677354903406201275L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final C18470a<Object> queue;
        final AtomicLong requested = new AtomicLong();

        /* renamed from: s */
        AbstractC20361d f57002s;
        final AbstractC17743ah scheduler;
        final long time;
        final TimeUnit unit;

        SkipLastTimedSubscriber(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
            this.actual = cVar;
            this.time = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
            this.queue = new C18470a<>(i);
            this.delayError = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57002s, dVar)) {
                this.f57002s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.queue.offer(Long.valueOf(this.scheduler.mo17008a(this.unit)), t);
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f57002s.cancel();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = this.actual;
                C18470a<Object> aVar = this.queue;
                boolean z = this.delayError;
                TimeUnit timeUnit = this.unit;
                AbstractC17743ah ahVar = this.scheduler;
                long j = this.time;
                int i = 1;
                do {
                    long j2 = this.requested.get();
                    long j3 = 0;
                    while (j3 != j2) {
                        boolean z2 = this.done;
                        Long l = (Long) aVar.m16661a();
                        boolean z3 = l == null;
                        boolean z4 = (z3 || l.longValue() <= ahVar.mo17008a(timeUnit) - j) ? z3 : true;
                        if (!checkTerminated(z2, z4, cVar, z)) {
                            if (z4) {
                                break;
                            }
                            aVar.poll();
                            cVar.onNext(aVar.poll());
                            j3++;
                        } else {
                            return;
                        }
                    }
                    if (j3 != 0) {
                        C18521b.m16574c(this.requested, j3);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<? super T> cVar, boolean z3) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        cVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        cVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        cVar.onError(th2);
                    } else {
                        cVar.onComplete();
                    }
                    return true;
                }
            }
        }
    }
}
