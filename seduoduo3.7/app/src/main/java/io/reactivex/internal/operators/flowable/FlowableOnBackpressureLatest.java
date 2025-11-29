package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T> {
    public FlowableOnBackpressureLatest(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new BackpressureLatestSubscriber(subscriber));
    }

    /* loaded from: classes2.dex */
    static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36691a;

        /* renamed from: b */
        public Subscription f36692b;

        /* renamed from: c */
        public volatile boolean f36693c;

        /* renamed from: d */
        public Throwable f36694d;

        /* renamed from: e */
        public volatile boolean f36695e;

        /* renamed from: f */
        public final AtomicLong f36696f = new AtomicLong();

        /* renamed from: g */
        public final AtomicReference<T> f36697g = new AtomicReference<>();

        public BackpressureLatestSubscriber(Subscriber<? super T> subscriber) {
            this.f36691a = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36692b, subscription)) {
                this.f36692b = subscription;
                this.f36691a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5363b() {
            boolean z;
            if (getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.f36691a;
                AtomicLong atomicLong = this.f36696f;
                AtomicReference<T> atomicReference = this.f36697g;
                int i = 1;
                do {
                    long j = 0;
                    while (true) {
                        z = false;
                        if (j == atomicLong.get()) {
                            break;
                        }
                        boolean z2 = this.f36693c;
                        Object obj = (T) atomicReference.getAndSet(null);
                        boolean z3 = obj == null;
                        if (!m5364a(z2, z3, subscriber, atomicReference)) {
                            if (z3) {
                                break;
                            }
                            subscriber.mo291a((Subscriber<? super T>) obj);
                            j++;
                        } else {
                            return;
                        }
                    }
                    if (j == atomicLong.get()) {
                        boolean z4 = this.f36693c;
                        if (atomicReference.get() == null) {
                            z = true;
                        }
                        if (m5364a(z4, z, subscriber, atomicReference)) {
                            return;
                        }
                    }
                    if (j != 0) {
                        BackpressureHelper.m4690c(atomicLong, j);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36693c = true;
            m5363b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36695e) {
                this.f36695e = true;
                this.f36692b.cancel();
                if (getAndIncrement() == 0) {
                    this.f36697g.lazySet(null);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36696f, j);
                m5363b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36697g.lazySet(t);
            m5363b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36694d = th;
            this.f36693c = true;
            m5363b();
        }

        /* renamed from: a */
        public boolean m5364a(boolean z, boolean z2, Subscriber<?> subscriber, AtomicReference<T> atomicReference) {
            if (this.f36695e) {
                atomicReference.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f36694d;
                if (th != null) {
                    atomicReference.lazySet(null);
                    subscriber.mo290a(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    subscriber.mo288c();
                    return true;
                }
            }
        }
    }
}
