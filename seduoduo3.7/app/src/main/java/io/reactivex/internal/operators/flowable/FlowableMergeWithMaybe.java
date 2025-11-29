package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableMergeWithMaybe<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final MaybeSource<? extends T> f36603c;

    /* loaded from: classes2.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36604a;

        /* renamed from: b */
        public final AtomicReference<Subscription> f36605b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver<T> f36606c = new OtherObserver<>(this);

        /* renamed from: d */
        public final AtomicThrowable f36607d = new AtomicThrowable();

        /* renamed from: e */
        public final AtomicLong f36608e = new AtomicLong();

        /* renamed from: f */
        public final int f36609f = Flowable.m5733e();

        /* renamed from: g */
        public final int f36610g;

        /* renamed from: h */
        public volatile SimplePlainQueue<T> f36611h;

        /* renamed from: i */
        public T f36612i;

        /* renamed from: j */
        public volatile boolean f36613j;

        /* renamed from: k */
        public volatile boolean f36614k;

        /* renamed from: l */
        public volatile int f36615l;

        /* renamed from: m */
        public long f36616m;

        /* renamed from: n */
        public int f36617n;

        /* loaded from: classes2.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

            /* renamed from: a */
            public final MergeWithObserver<T> f36618a;

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.f36618a = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(T t) {
                this.f36618a.m5382c((MergeWithObserver<T>) t);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f36618a.m5383b(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f36618a.m5379f();
            }
        }

        public MergeWithObserver(Subscriber<? super T> subscriber) {
            this.f36604a = subscriber;
            int i = this.f36609f;
            this.f36610g = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this.f36605b, subscription, this.f36609f);
        }

        /* renamed from: b */
        public void m5383b(Throwable th) {
            if (this.f36607d.m4696a(th)) {
                SubscriptionHelper.m4709a(this.f36605b);
                m5384b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36614k = true;
            m5384b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36613j = true;
            SubscriptionHelper.m4709a(this.f36605b);
            DisposableHelper.m5617a(this.f36606c);
            if (getAndIncrement() == 0) {
                this.f36611h = null;
                this.f36612i = null;
            }
        }

        /* renamed from: d */
        public void m5381d() {
            int i;
            Subscriber<? super T> subscriber = this.f36604a;
            long j = this.f36616m;
            int i2 = this.f36617n;
            int i3 = this.f36610g;
            int i4 = 1;
            long j2 = j;
            int i5 = 1;
            while (true) {
                long j3 = this.f36608e.get();
                while (true) {
                    i = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (this.f36613j) {
                        this.f36612i = null;
                        this.f36611h = null;
                        return;
                    } else if (this.f36607d.get() != null) {
                        this.f36612i = null;
                        this.f36611h = null;
                        subscriber.mo290a(this.f36607d.m4695b());
                        return;
                    } else {
                        int i6 = this.f36615l;
                        if (i6 == i4) {
                            this.f36612i = null;
                            this.f36615l = 2;
                            subscriber.mo291a((Subscriber<? super T>) ((T) this.f36612i));
                            j2++;
                        } else {
                            boolean z = this.f36614k;
                            SimplePlainQueue<T> simplePlainQueue = this.f36611h;
                            T poll = simplePlainQueue != null ? simplePlainQueue.poll() : (Object) null;
                            boolean z2 = poll == null;
                            if (z && z2 && i6 == 2) {
                                this.f36611h = null;
                                subscriber.mo288c();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) poll);
                                j2++;
                                i2++;
                                if (i2 == i3) {
                                    this.f36605b.get().mo287c(i3);
                                    i2 = 0;
                                }
                                i4 = 1;
                            }
                        }
                    }
                }
                if (i == 0) {
                    if (this.f36613j) {
                        this.f36612i = null;
                        this.f36611h = null;
                        return;
                    } else if (this.f36607d.get() != null) {
                        this.f36612i = null;
                        this.f36611h = null;
                        subscriber.mo290a(this.f36607d.m4695b());
                        return;
                    } else {
                        boolean z3 = this.f36614k;
                        SimplePlainQueue<T> simplePlainQueue2 = this.f36611h;
                        boolean z4 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                        if (z3 && z4 && this.f36615l == 2) {
                            this.f36611h = null;
                            subscriber.mo288c();
                            return;
                        }
                    }
                }
                this.f36616m = j2;
                this.f36617n = i2;
                i5 = addAndGet(-i5);
                if (i5 != 0) {
                    i4 = 1;
                } else {
                    return;
                }
            }
        }

        /* renamed from: e */
        public SimplePlainQueue<T> m5380e() {
            SimplePlainQueue<T> simplePlainQueue = this.f36611h;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(Flowable.m5733e());
            this.f36611h = spscArrayQueue;
            return spscArrayQueue;
        }

        /* renamed from: f */
        public void m5379f() {
            this.f36615l = 2;
            m5384b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.f36616m;
                if (this.f36608e.get() != j) {
                    SimplePlainQueue<T> simplePlainQueue = this.f36611h;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.f36616m = j + 1;
                        this.f36604a.mo291a((Subscriber<? super T>) t);
                        int i = this.f36617n + 1;
                        if (i == this.f36610g) {
                            this.f36617n = 0;
                            this.f36605b.get().mo287c(i);
                        } else {
                            this.f36617n = i;
                        }
                    } else {
                        simplePlainQueue.offer(t);
                    }
                } else {
                    m5380e().offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m5380e().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5381d();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f36608e, j);
            m5384b();
        }

        /* renamed from: b */
        public void m5384b() {
            if (getAndIncrement() == 0) {
                m5381d();
            }
        }

        /* renamed from: c */
        public void m5382c(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.f36616m;
                if (this.f36608e.get() != j) {
                    this.f36616m = j + 1;
                    this.f36604a.mo291a((Subscriber<? super T>) t);
                    this.f36615l = 2;
                } else {
                    this.f36612i = t;
                    this.f36615l = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f36612i = t;
                this.f36615l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5381d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36607d.m4696a(th)) {
                SubscriptionHelper.m4709a(this.f36605b);
                m5384b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.mo289a((Subscription) mergeWithObserver);
        this.f35855b.m5745a((FlowableSubscriber) mergeWithObserver);
        this.f36603c.mo5723a(mergeWithObserver.f36606c);
    }
}
