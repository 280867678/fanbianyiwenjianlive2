package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableScanSeed<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final BiFunction<R, ? super T, R> f36909c;

    /* renamed from: d */
    public final Callable<R> f36910d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        try {
            R call = this.f36910d.call();
            ObjectHelper.m5573a(call, "The seed supplied is null");
            this.f35855b.m5745a((FlowableSubscriber) new ScanSeedSubscriber(subscriber, this.f36909c, call, Flowable.m5733e()));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f36911a;

        /* renamed from: b */
        public final BiFunction<R, ? super T, R> f36912b;

        /* renamed from: c */
        public final SimplePlainQueue<R> f36913c;

        /* renamed from: d */
        public final AtomicLong f36914d = new AtomicLong();

        /* renamed from: e */
        public final int f36915e;

        /* renamed from: f */
        public final int f36916f;

        /* renamed from: g */
        public volatile boolean f36917g;

        /* renamed from: h */
        public volatile boolean f36918h;

        /* renamed from: i */
        public Throwable f36919i;

        /* renamed from: j */
        public Subscription f36920j;

        /* renamed from: k */
        public R f36921k;

        /* renamed from: l */
        public int f36922l;

        public ScanSeedSubscriber(Subscriber<? super R> subscriber, BiFunction<R, ? super T, R> biFunction, R r, int i) {
            this.f36911a = subscriber;
            this.f36912b = biFunction;
            this.f36921k = r;
            this.f36915e = i;
            this.f36916f = i - (i >> 2);
            this.f36913c = new SpscArrayQueue(i);
            this.f36913c.offer(r);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36920j, subscription)) {
                this.f36920j = subscription;
                this.f36911a.mo289a((Subscription) this);
                subscription.mo287c(this.f36915e - 1);
            }
        }

        /* renamed from: b */
        public void m5304b() {
            int i;
            Throwable th;
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f36911a;
                SimplePlainQueue<R> simplePlainQueue = this.f36913c;
                int i2 = this.f36916f;
                int i3 = this.f36922l;
                int i4 = 1;
                do {
                    long j = this.f36914d.get();
                    long j2 = 0;
                    while (true) {
                        i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                        if (i == 0) {
                            break;
                        } else if (this.f36917g) {
                            simplePlainQueue.clear();
                            return;
                        } else {
                            boolean z = this.f36918h;
                            if (!z || (th = this.f36919i) == null) {
                                Object obj = (R) simplePlainQueue.poll();
                                boolean z2 = obj == null;
                                if (z && z2) {
                                    subscriber.mo288c();
                                    return;
                                } else if (z2) {
                                    break;
                                } else {
                                    subscriber.mo291a((Subscriber<? super R>) obj);
                                    j2++;
                                    i3++;
                                    if (i3 == i2) {
                                        this.f36920j.mo287c(i2);
                                        i3 = 0;
                                    }
                                }
                            } else {
                                simplePlainQueue.clear();
                                subscriber.mo290a(th);
                                return;
                            }
                        }
                    }
                    if (i == 0 && this.f36918h) {
                        Throwable th2 = this.f36919i;
                        if (th2 != null) {
                            simplePlainQueue.clear();
                            subscriber.mo290a(th2);
                            return;
                        } else if (simplePlainQueue.isEmpty()) {
                            subscriber.mo288c();
                            return;
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.m4690c(this.f36914d, j2);
                    }
                    this.f36922l = i3;
                    i4 = addAndGet(-i4);
                } while (i4 != 0);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36918h) {
                this.f36918h = true;
                m5304b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36917g = true;
            this.f36920j.cancel();
            if (getAndIncrement() == 0) {
                this.f36913c.clear();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36914d, j);
                m5304b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36918h) {
                try {
                    R apply = this.f36912b.apply(this.f36921k, t);
                    ObjectHelper.m5573a(apply, "The accumulator returned a null value");
                    this.f36921k = apply;
                    this.f36913c.offer(apply);
                    m5304b();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36920j.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36918h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36919i = th;
            this.f36918h = true;
            m5304b();
        }
    }
}
