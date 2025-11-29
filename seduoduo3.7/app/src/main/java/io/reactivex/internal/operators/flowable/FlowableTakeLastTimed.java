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
public final class FlowableTakeLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final long f37057c;

    /* renamed from: d */
    public final long f37058d;

    /* renamed from: e */
    public final TimeUnit f37059e;

    /* renamed from: f */
    public final Scheduler f37060f;

    /* renamed from: g */
    public final int f37061g;

    /* renamed from: h */
    public final boolean f37062h;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new TakeLastTimedSubscriber(subscriber, this.f37057c, this.f37058d, this.f37059e, this.f37060f, this.f37061g, this.f37062h));
    }

    /* loaded from: classes2.dex */
    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37063a;

        /* renamed from: b */
        public final long f37064b;

        /* renamed from: c */
        public final long f37065c;

        /* renamed from: d */
        public final TimeUnit f37066d;

        /* renamed from: e */
        public final Scheduler f37067e;

        /* renamed from: f */
        public final SpscLinkedArrayQueue<Object> f37068f;

        /* renamed from: g */
        public final boolean f37069g;

        /* renamed from: h */
        public Subscription f37070h;

        /* renamed from: i */
        public final AtomicLong f37071i = new AtomicLong();

        /* renamed from: j */
        public volatile boolean f37072j;

        /* renamed from: k */
        public volatile boolean f37073k;

        /* renamed from: l */
        public Throwable f37074l;

        public TakeLastTimedSubscriber(Subscriber<? super T> subscriber, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.f37063a = subscriber;
            this.f37064b = j;
            this.f37065c = j2;
            this.f37066d = timeUnit;
            this.f37067e = scheduler;
            this.f37068f = new SpscLinkedArrayQueue<>(i);
            this.f37069g = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37070h, subscription)) {
                this.f37070h = subscription;
                this.f37063a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5285b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f37063a;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f37068f;
                boolean z = this.f37069g;
                int i = 1;
                do {
                    if (this.f37073k) {
                        if (!m5286a(spscLinkedArrayQueue.isEmpty(), subscriber, z)) {
                            long j = this.f37071i.get();
                            long j2 = 0;
                            while (true) {
                                if (!m5286a(spscLinkedArrayQueue.m4787e() == null, subscriber, z)) {
                                    if (j != j2) {
                                        spscLinkedArrayQueue.poll();
                                        subscriber.mo291a((Subscriber<? super T>) spscLinkedArrayQueue.poll());
                                        j2++;
                                    } else if (j2 != 0) {
                                        BackpressureHelper.m4690c(this.f37071i, j2);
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

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            m5287a(this.f37067e.mo4527a(this.f37066d), this.f37068f);
            this.f37073k = true;
            m5285b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f37072j) {
                this.f37072j = true;
                this.f37070h.cancel();
                if (getAndIncrement() == 0) {
                    this.f37068f.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37071i, j);
                m5285b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f37068f;
            long a = this.f37067e.mo4527a(this.f37066d);
            spscLinkedArrayQueue.m4801a(Long.valueOf(a), (Long) t);
            m5287a(a, spscLinkedArrayQueue);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37069g) {
                m5287a(this.f37067e.mo4527a(this.f37066d), this.f37068f);
            }
            this.f37074l = th;
            this.f37073k = true;
            m5285b();
        }

        /* renamed from: a */
        public void m5287a(long j, SpscLinkedArrayQueue<Object> spscLinkedArrayQueue) {
            long j2 = this.f37065c;
            long j3 = this.f37064b;
            boolean z = j3 == Long.MAX_VALUE;
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.m4787e()).longValue() < j - j2 || (!z && (spscLinkedArrayQueue.m4786f() >> 1) > j3)) {
                    spscLinkedArrayQueue.poll();
                    spscLinkedArrayQueue.poll();
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public boolean m5286a(boolean z, Subscriber<? super T> subscriber, boolean z2) {
            if (this.f37072j) {
                this.f37068f.clear();
                return true;
            } else if (!z2) {
                Throwable th = this.f37074l;
                if (th != null) {
                    this.f37068f.clear();
                    subscriber.mo290a(th);
                    return true;
                } else if (!z) {
                    return false;
                } else {
                    subscriber.mo288c();
                    return true;
                }
            } else if (!z) {
                return false;
            } else {
                Throwable th2 = this.f37074l;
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
