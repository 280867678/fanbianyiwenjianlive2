package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSkipLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f36978c;

    /* renamed from: d */
    public final TimeUnit f36979d;

    /* renamed from: e */
    public final Scheduler f36980e;

    /* renamed from: f */
    public final int f36981f;

    /* renamed from: g */
    public final boolean f36982g;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SkipLastTimedSubscriber(subscriber, this.f36978c, this.f36979d, this.f36980e, this.f36981f, this.f36982g));
    }

    /* loaded from: classes2.dex */
    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36983a;

        /* renamed from: b */
        public final long f36984b;

        /* renamed from: c */
        public final TimeUnit f36985c;

        /* renamed from: d */
        public final Scheduler f36986d;

        /* renamed from: e */
        public final SpscLinkedArrayQueue<Object> f36987e;

        /* renamed from: f */
        public final boolean f36988f;

        /* renamed from: g */
        public Subscription f36989g;

        /* renamed from: h */
        public final AtomicLong f36990h = new AtomicLong();

        /* renamed from: i */
        public volatile boolean f36991i;

        /* renamed from: j */
        public volatile boolean f36992j;

        /* renamed from: k */
        public Throwable f36993k;

        public SkipLastTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.f36983a = subscriber;
            this.f36984b = j;
            this.f36985c = timeUnit;
            this.f36986d = scheduler;
            this.f36987e = new SpscLinkedArrayQueue<>(i);
            this.f36988f = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36989g, subscription)) {
                this.f36989g = subscription;
                this.f36983a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5293b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f36983a;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f36987e;
                boolean z = this.f36988f;
                TimeUnit timeUnit = this.f36985c;
                Scheduler scheduler = this.f36986d;
                long j = this.f36984b;
                int i = 1;
                do {
                    long j2 = this.f36990h.get();
                    long j3 = 0;
                    while (j3 != j2) {
                        boolean z2 = this.f36992j;
                        Long l = (Long) spscLinkedArrayQueue.m4787e();
                        boolean z3 = l == null;
                        boolean z4 = (z3 || l.longValue() <= scheduler.mo4527a(timeUnit) - j) ? z3 : true;
                        if (!m5294a(z2, z4, subscriber, z)) {
                            if (z4) {
                                break;
                            }
                            spscLinkedArrayQueue.poll();
                            subscriber.mo291a((Subscriber<? super T>) spscLinkedArrayQueue.poll());
                            j3++;
                        } else {
                            return;
                        }
                    }
                    if (j3 != 0) {
                        BackpressureHelper.m4690c(this.f36990h, j3);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36992j = true;
            m5293b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36991i) {
                this.f36991i = true;
                this.f36989g.cancel();
                if (getAndIncrement() == 0) {
                    this.f36987e.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36990h, j);
                m5293b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36987e.m4801a(Long.valueOf(this.f36986d.mo4527a(this.f36985c)), (Long) t);
            m5293b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36993k = th;
            this.f36992j = true;
            m5293b();
        }

        /* renamed from: a */
        public boolean m5294a(boolean z, boolean z2, Subscriber<? super T> subscriber, boolean z3) {
            if (this.f36991i) {
                this.f36987e.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.f36993k;
                    if (th != null) {
                        this.f36987e.clear();
                        subscriber.mo290a(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        subscriber.mo288c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.f36993k;
                    if (th2 != null) {
                        subscriber.mo290a(th2);
                    } else {
                        subscriber.mo288c();
                    }
                    return true;
                }
            }
        }
    }
}
