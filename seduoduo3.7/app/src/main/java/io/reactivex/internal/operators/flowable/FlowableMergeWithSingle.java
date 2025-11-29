package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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
public final class FlowableMergeWithSingle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final SingleSource<? extends T> f36619c;

    /* loaded from: classes2.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36620a;

        /* renamed from: b */
        public final AtomicReference<Subscription> f36621b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver<T> f36622c = new OtherObserver<>(this);

        /* renamed from: d */
        public final AtomicThrowable f36623d = new AtomicThrowable();

        /* renamed from: e */
        public final AtomicLong f36624e = new AtomicLong();

        /* renamed from: f */
        public final int f36625f = Flowable.m5733e();

        /* renamed from: g */
        public final int f36626g;

        /* renamed from: h */
        public volatile SimplePlainQueue<T> f36627h;

        /* renamed from: i */
        public T f36628i;

        /* renamed from: j */
        public volatile boolean f36629j;

        /* renamed from: k */
        public volatile boolean f36630k;

        /* renamed from: l */
        public volatile int f36631l;

        /* renamed from: m */
        public long f36632m;

        /* renamed from: n */
        public int f36633n;

        /* loaded from: classes2.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* renamed from: a */
            public final MergeWithObserver<T> f36634a;

            public OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.f36634a = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(T t) {
                this.f36634a.m5376c((MergeWithObserver<T>) t);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f36634a.m5377b(th);
            }
        }

        public MergeWithObserver(Subscriber<? super T> subscriber) {
            this.f36620a = subscriber;
            int i = this.f36625f;
            this.f36626g = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this.f36621b, subscription, this.f36625f);
        }

        /* renamed from: b */
        public void m5377b(Throwable th) {
            if (this.f36623d.m4696a(th)) {
                SubscriptionHelper.m4709a(this.f36621b);
                m5378b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36630k = true;
            m5378b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36629j = true;
            SubscriptionHelper.m4709a(this.f36621b);
            DisposableHelper.m5617a(this.f36622c);
            if (getAndIncrement() == 0) {
                this.f36627h = null;
                this.f36628i = null;
            }
        }

        /* renamed from: d */
        public void m5375d() {
            int i;
            Subscriber<? super T> subscriber = this.f36620a;
            long j = this.f36632m;
            int i2 = this.f36633n;
            int i3 = this.f36626g;
            int i4 = 1;
            long j2 = j;
            int i5 = 1;
            while (true) {
                long j3 = this.f36624e.get();
                while (true) {
                    i = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (this.f36629j) {
                        this.f36628i = null;
                        this.f36627h = null;
                        return;
                    } else if (this.f36623d.get() != null) {
                        this.f36628i = null;
                        this.f36627h = null;
                        subscriber.mo290a(this.f36623d.m4695b());
                        return;
                    } else {
                        int i6 = this.f36631l;
                        if (i6 == i4) {
                            this.f36628i = null;
                            this.f36631l = 2;
                            subscriber.mo291a((Subscriber<? super T>) ((T) this.f36628i));
                            j2++;
                        } else {
                            boolean z = this.f36630k;
                            SimplePlainQueue<T> simplePlainQueue = this.f36627h;
                            T poll = simplePlainQueue != null ? simplePlainQueue.poll() : (Object) null;
                            boolean z2 = poll == null;
                            if (z && z2 && i6 == 2) {
                                this.f36627h = null;
                                subscriber.mo288c();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                subscriber.mo291a((Subscriber<? super T>) poll);
                                j2++;
                                i2++;
                                if (i2 == i3) {
                                    this.f36621b.get().mo287c(i3);
                                    i2 = 0;
                                }
                                i4 = 1;
                            }
                        }
                    }
                }
                if (i == 0) {
                    if (this.f36629j) {
                        this.f36628i = null;
                        this.f36627h = null;
                        return;
                    } else if (this.f36623d.get() != null) {
                        this.f36628i = null;
                        this.f36627h = null;
                        subscriber.mo290a(this.f36623d.m4695b());
                        return;
                    } else {
                        boolean z3 = this.f36630k;
                        SimplePlainQueue<T> simplePlainQueue2 = this.f36627h;
                        boolean z4 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                        if (z3 && z4 && this.f36631l == 2) {
                            this.f36627h = null;
                            subscriber.mo288c();
                            return;
                        }
                    }
                }
                this.f36632m = j2;
                this.f36633n = i2;
                i5 = addAndGet(-i5);
                if (i5 != 0) {
                    i4 = 1;
                } else {
                    return;
                }
            }
        }

        /* renamed from: e */
        public SimplePlainQueue<T> m5374e() {
            SimplePlainQueue<T> simplePlainQueue = this.f36627h;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(Flowable.m5733e());
            this.f36627h = spscArrayQueue;
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.f36632m;
                if (this.f36624e.get() != j) {
                    SimplePlainQueue<T> simplePlainQueue = this.f36627h;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.f36632m = j + 1;
                        this.f36620a.mo291a((Subscriber<? super T>) t);
                        int i = this.f36633n + 1;
                        if (i == this.f36626g) {
                            this.f36633n = 0;
                            this.f36621b.get().mo287c(i);
                        } else {
                            this.f36633n = i;
                        }
                    } else {
                        simplePlainQueue.offer(t);
                    }
                } else {
                    m5374e().offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m5374e().offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5375d();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f36624e, j);
            m5378b();
        }

        /* renamed from: b */
        public void m5378b() {
            if (getAndIncrement() == 0) {
                m5375d();
            }
        }

        /* renamed from: c */
        public void m5376c(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.f36632m;
                if (this.f36624e.get() != j) {
                    this.f36632m = j + 1;
                    this.f36620a.mo291a((Subscriber<? super T>) t);
                    this.f36631l = 2;
                } else {
                    this.f36628i = t;
                    this.f36631l = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f36628i = t;
                this.f36631l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m5375d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36623d.m4696a(th)) {
                SubscriptionHelper.m4709a(this.f36621b);
                m5378b();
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
        this.f36619c.mo5655a(mergeWithObserver.f36622c);
    }
}
