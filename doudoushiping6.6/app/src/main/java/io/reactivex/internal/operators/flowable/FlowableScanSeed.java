package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableScanSeed<T, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17769c<R, ? super T, R> f56977c;

    /* renamed from: d */
    final Callable<R> f56978d;

    public FlowableScanSeed(AbstractC18536j<T> jVar, Callable<R> callable, AbstractC17769c<R, ? super T, R> cVar) {
        super(jVar);
        this.f56977c = cVar;
        this.f56978d = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        try {
            this.f57088b.m16385a((AbstractC18541o) new ScanSeedSubscriber(cVar, this.f56977c, C17871a.m16931a(this.f56978d.call(), "The seed supplied is null"), m16486a()));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* loaded from: classes.dex */
    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -1776795561228106469L;
        final AbstractC17769c<R, ? super T, R> accumulator;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        int consumed;
        volatile boolean done;
        Throwable error;
        final int limit;
        final int prefetch;
        final AbstractC17830n<R> queue;
        final AtomicLong requested = new AtomicLong();

        /* renamed from: s */
        AbstractC20361d f56979s;
        R value;

        ScanSeedSubscriber(AbstractC20360c<? super R> cVar, AbstractC17769c<R, ? super T, R> cVar2, R r, int i) {
            this.actual = cVar;
            this.accumulator = cVar2;
            this.value = r;
            this.prefetch = i;
            this.limit = i - (i >> 2);
            this.queue = new SpscArrayQueue(i);
            this.queue.offer(r);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56979s, dVar)) {
                this.f56979s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(this.prefetch - 1);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                try {
                    R r = (R) C17871a.m16931a(this.accumulator.apply(this.value, t), "The accumulator returned a null value");
                    this.value = r;
                    this.queue.offer(r);
                    drain();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f56979s.cancel();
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
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            this.f56979s.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        void drain() {
            Throwable th;
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.actual;
                AbstractC17830n<R> nVar = this.queue;
                int i = this.limit;
                int i2 = this.consumed;
                int i3 = 1;
                do {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.cancelled) {
                            nVar.clear();
                            return;
                        }
                        boolean z = this.done;
                        if (!z || (th = this.error) == null) {
                            Object obj = (R) nVar.poll();
                            boolean z2 = obj == null;
                            if (z && z2) {
                                cVar.onComplete();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                cVar.onNext(obj);
                                j2++;
                                i2++;
                                if (i2 == i) {
                                    this.f56979s.request(i);
                                    i2 = 0;
                                }
                            }
                        } else {
                            nVar.clear();
                            cVar.onError(th);
                            return;
                        }
                    }
                    if (j2 == j && this.done) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            nVar.clear();
                            cVar.onError(th2);
                            return;
                        } else if (nVar.isEmpty()) {
                            cVar.onComplete();
                            return;
                        }
                    }
                    if (j2 != 0) {
                        C18521b.m16574c(this.requested, j2);
                    }
                    this.consumed = i2;
                    i3 = addAndGet(-i3);
                } while (i3 != 0);
            }
        }
    }
}
