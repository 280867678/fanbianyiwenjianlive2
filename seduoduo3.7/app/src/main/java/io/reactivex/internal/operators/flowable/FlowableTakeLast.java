package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTakeLast<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final int f37048c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new TakeLastSubscriber(subscriber, this.f37048c));
    }

    /* loaded from: classes2.dex */
    static final class TakeLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37049a;

        /* renamed from: b */
        public final int f37050b;

        /* renamed from: c */
        public Subscription f37051c;

        /* renamed from: d */
        public volatile boolean f37052d;

        /* renamed from: e */
        public volatile boolean f37053e;

        /* renamed from: f */
        public final AtomicLong f37054f = new AtomicLong();

        /* renamed from: g */
        public final AtomicInteger f37055g = new AtomicInteger();

        public TakeLastSubscriber(Subscriber<? super T> subscriber, int i) {
            this.f37049a = subscriber;
            this.f37050b = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37051c, subscription)) {
                this.f37051c = subscription;
                this.f37049a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37052d = true;
            m5288e();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37053e = true;
            this.f37051c.cancel();
        }

        /* renamed from: e */
        public void m5288e() {
            if (this.f37055g.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f37049a;
                long j = this.f37054f.get();
                while (!this.f37053e) {
                    if (this.f37052d) {
                        long j2 = 0;
                        while (j2 != j) {
                            if (!this.f37053e) {
                                Object obj = (T) poll();
                                if (obj == null) {
                                    subscriber.mo288c();
                                    return;
                                } else {
                                    subscriber.mo291a((Subscriber<? super T>) obj);
                                    j2++;
                                }
                            } else {
                                return;
                            }
                        }
                        if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                            j = this.f37054f.addAndGet(-j2);
                        }
                    }
                    if (this.f37055g.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37054f, j);
                m5288e();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f37050b == size()) {
                poll();
            }
            offer(t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37049a.mo290a(th);
        }
    }
}
