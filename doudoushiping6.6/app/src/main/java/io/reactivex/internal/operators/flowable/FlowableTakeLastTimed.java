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

/* loaded from: classes3.dex */
public final class FlowableTakeLastTimed<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57018c;

    /* renamed from: d */
    final long f57019d;

    /* renamed from: e */
    final TimeUnit f57020e;

    /* renamed from: f */
    final AbstractC17743ah f57021f;

    /* renamed from: g */
    final int f57022g;

    /* renamed from: h */
    final boolean f57023h;

    public FlowableTakeLastTimed(AbstractC18536j<T> jVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
        super(jVar);
        this.f57018c = j;
        this.f57019d = j2;
        this.f57020e = timeUnit;
        this.f57021f = ahVar;
        this.f57022g = i;
        this.f57023h = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new TakeLastTimedSubscriber(cVar, this.f57018c, this.f57019d, this.f57020e, this.f57021f, this.f57022g, this.f57023h));
    }

    /* loaded from: classes.dex */
    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -5677354903406201275L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        final long count;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final C18470a<Object> queue;
        final AtomicLong requested = new AtomicLong();

        /* renamed from: s */
        AbstractC20361d f57024s;
        final AbstractC17743ah scheduler;
        final long time;
        final TimeUnit unit;

        TakeLastTimedSubscriber(AbstractC20360c<? super T> cVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, int i, boolean z) {
            this.actual = cVar;
            this.count = j;
            this.time = j2;
            this.unit = timeUnit;
            this.scheduler = ahVar;
            this.queue = new C18470a<>(i);
            this.delayError = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57024s, dVar)) {
                this.f57024s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            C18470a<Object> aVar = this.queue;
            long a = this.scheduler.mo17008a(this.unit);
            aVar.offer(Long.valueOf(a), t);
            trim(a, aVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.delayError) {
                trim(this.scheduler.mo17008a(this.unit), this.queue);
            }
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            trim(this.scheduler.mo17008a(this.unit), this.queue);
            this.done = true;
            drain();
        }

        void trim(long j, C18470a<Object> aVar) {
            long j2 = this.time;
            long j3 = this.count;
            boolean z = j3 == Long.MAX_VALUE;
            while (!aVar.isEmpty()) {
                if (((Long) aVar.m16661a()).longValue() < j - j2 || (!z && (aVar.m16651b() >> 1) > j3)) {
                    aVar.poll();
                    aVar.poll();
                } else {
                    return;
                }
            }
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
                this.f57024s.cancel();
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
                int i = 1;
                do {
                    if (this.done) {
                        if (!checkTerminated(aVar.isEmpty(), cVar, z)) {
                            long j = this.requested.get();
                            long j2 = 0;
                            while (true) {
                                if (!checkTerminated(aVar.m16661a() == null, cVar, z)) {
                                    if (j != j2) {
                                        aVar.poll();
                                        cVar.onNext(aVar.poll());
                                        j2++;
                                    } else if (j2 != 0) {
                                        C18521b.m16574c(this.requested, j2);
                                    }
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        boolean checkTerminated(boolean z, AbstractC20360c<? super T> cVar, boolean z2) {
            if (this.cancelled) {
                this.queue.clear();
                return true;
            } else if (!z2) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    cVar.onError(th);
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    cVar.onComplete();
                    return true;
                }
            } else if (!z) {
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
