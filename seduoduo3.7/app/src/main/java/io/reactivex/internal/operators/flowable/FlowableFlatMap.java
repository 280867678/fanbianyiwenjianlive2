package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableFlatMap<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends U>> f36298c;

    /* renamed from: d */
    public final boolean f36299d;

    /* renamed from: e */
    public final int f36300e;

    /* renamed from: f */
    public final int f36301f;

    /* renamed from: a */
    public static <T, U> FlowableSubscriber<T> m5466a(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        return new MergeSubscriber(subscriber, function, z, i, i2);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        if (!FlowableScalarXMap.m5305a(this.f35855b, subscriber, this.f36298c)) {
            this.f35855b.m5745a((FlowableSubscriber) m5466a(subscriber, this.f36298c, this.f36299d, this.f36300e, this.f36301f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MergeSubscriber<T, U> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public static final InnerSubscriber<?, ?>[] f36310a = new InnerSubscriber[0];

        /* renamed from: b */
        public static final InnerSubscriber<?, ?>[] f36311b = new InnerSubscriber[0];

        /* renamed from: c */
        public final Subscriber<? super U> f36312c;

        /* renamed from: d */
        public final Function<? super T, ? extends Publisher<? extends U>> f36313d;

        /* renamed from: e */
        public final boolean f36314e;

        /* renamed from: f */
        public final int f36315f;

        /* renamed from: g */
        public final int f36316g;

        /* renamed from: h */
        public volatile SimplePlainQueue<U> f36317h;

        /* renamed from: i */
        public volatile boolean f36318i;

        /* renamed from: k */
        public volatile boolean f36320k;

        /* renamed from: n */
        public Subscription f36323n;

        /* renamed from: o */
        public long f36324o;

        /* renamed from: p */
        public long f36325p;

        /* renamed from: q */
        public int f36326q;

        /* renamed from: r */
        public int f36327r;

        /* renamed from: s */
        public final int f36328s;

        /* renamed from: j */
        public final AtomicThrowable f36319j = new AtomicThrowable();

        /* renamed from: l */
        public final AtomicReference<InnerSubscriber<?, ?>[]> f36321l = new AtomicReference<>();

        /* renamed from: m */
        public final AtomicLong f36322m = new AtomicLong();

        public MergeSubscriber(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
            this.f36312c = subscriber;
            this.f36313d = function;
            this.f36314e = z;
            this.f36315f = i;
            this.f36316g = i2;
            this.f36328s = Math.max(1, i >> 1);
            this.f36321l.lazySet(f36310a);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36323n, subscription)) {
                this.f36323n = subscription;
                this.f36312c.mo289a((Subscription) this);
                if (!this.f36320k) {
                    int i = this.f36315f;
                    if (i == Integer.MAX_VALUE) {
                        subscription.mo287c(Long.MAX_VALUE);
                    } else {
                        subscription.mo287c(i);
                    }
                }
            }
        }

        /* renamed from: b */
        public SimpleQueue<U> m5460b(InnerSubscriber<T, U> innerSubscriber) {
            SimpleQueue<U> simpleQueue = innerSubscriber.f36307f;
            if (simpleQueue != null) {
                return simpleQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f36316g);
            innerSubscriber.f36307f = spscArrayQueue;
            return spscArrayQueue;
        }

        /* renamed from: c */
        public void m5459c(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.f36321l.get();
                int length = innerSubscriberArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (innerSubscriberArr[i2] == innerSubscriber) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            innerSubscriberArr2 = f36310a;
                        } else {
                            InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                            System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i);
                            System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr3, i, (length - i) - 1);
                            innerSubscriberArr2 = innerSubscriberArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f36321l.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SimplePlainQueue<U> simplePlainQueue;
            if (!this.f36320k) {
                this.f36320k = true;
                this.f36323n.cancel();
                m5456e();
                if (getAndIncrement() == 0 && (simplePlainQueue = this.f36317h) != null) {
                    simplePlainQueue.clear();
                }
            }
        }

        /* renamed from: d */
        public void m5457d() {
            SimplePlainQueue<U> simplePlainQueue = this.f36317h;
            if (simplePlainQueue != null) {
                simplePlainQueue.clear();
            }
        }

        /* renamed from: e */
        public void m5456e() {
            InnerSubscriber<?, ?>[] andSet;
            InnerSubscriber<?, ?>[] innerSubscriberArr = this.f36321l.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = f36311b;
            if (!(innerSubscriberArr == innerSubscriberArr2 || (andSet = this.f36321l.getAndSet(innerSubscriberArr2)) == f36311b)) {
                for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                    innerSubscriber.mo124a();
                }
                Throwable b = this.f36319j.m4695b();
                if (!(b == null || b == ExceptionHelper.f39818a)) {
                    RxJavaPlugins.m4582b(b);
                }
            }
        }

        /* renamed from: f */
        public void m5455f() {
            if (getAndIncrement() == 0) {
                m5454g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:119:0x0198, code lost:
            r24.f36326q = r4;
            r24.f36325p = r11[r4].f36302a;
            r3 = r16;
            r5 = 0;
         */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5454g() {
            /*
                Method dump skipped, instructions count: 458
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMap.MergeSubscriber.m5454g():void");
        }

        /* renamed from: h */
        public SimpleQueue<U> m5453h() {
            SimplePlainQueue<U> simplePlainQueue = this.f36317h;
            if (simplePlainQueue == null) {
                int i = this.f36315f;
                if (i == Integer.MAX_VALUE) {
                    simplePlainQueue = new SpscLinkedArrayQueue<>(this.f36316g);
                } else {
                    simplePlainQueue = new SpscArrayQueue(i);
                }
                this.f36317h = simplePlainQueue;
            }
            return simplePlainQueue;
        }

        /* renamed from: b */
        public boolean m5461b() {
            if (this.f36320k) {
                m5457d();
                return true;
            } else if (this.f36314e || this.f36319j.get() == null) {
                return false;
            } else {
                m5457d();
                Throwable b = this.f36319j.m4695b();
                if (b != ExceptionHelper.f39818a) {
                    this.f36312c.mo290a(b);
                }
                return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36318i) {
                try {
                    Publisher<? extends U> apply = this.f36313d.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                    Publisher<? extends U> publisher = apply;
                    if (publisher instanceof Callable) {
                        try {
                            Object call = ((Callable) publisher).call();
                            if (call != null) {
                                m5458c((MergeSubscriber<T, U>) call);
                            } else if (this.f36315f != Integer.MAX_VALUE && !this.f36320k) {
                                int i = this.f36327r + 1;
                                this.f36327r = i;
                                int i2 = this.f36328s;
                                if (i == i2) {
                                    this.f36327r = 0;
                                    this.f36323n.mo287c(i2);
                                }
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f36319j.m4696a(th);
                            m5455f();
                        }
                    } else {
                        long j = this.f36324o;
                        this.f36324o = 1 + j;
                        InnerSubscriber innerSubscriber = new InnerSubscriber(this, j);
                        if (m5464a(innerSubscriber)) {
                            publisher.mo292a(innerSubscriber);
                        }
                    }
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    this.f36323n.cancel();
                    mo290a(th2);
                }
            }
        }

        /* renamed from: c */
        public void m5458c(U u) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j = this.f36322m.get();
                SimpleQueue<U> simpleQueue = this.f36317h;
                if (j == 0 || (simpleQueue != null && !simpleQueue.isEmpty())) {
                    if (simpleQueue == null) {
                        simpleQueue = m5453h();
                    }
                    if (!simpleQueue.offer(u)) {
                        mo290a((Throwable) new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.f36312c.mo291a((Subscriber<? super U>) u);
                    if (j != Long.MAX_VALUE) {
                        this.f36322m.decrementAndGet();
                    }
                    if (this.f36315f != Integer.MAX_VALUE && !this.f36320k) {
                        int i = this.f36327r + 1;
                        this.f36327r = i;
                        int i2 = this.f36328s;
                        if (i == i2) {
                            this.f36327r = 0;
                            this.f36323n.mo287c(i2);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!m5453h().offer(u)) {
                mo290a((Throwable) new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            m5454g();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public boolean m5464a(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.f36321l.get();
                if (innerSubscriberArr == f36311b) {
                    innerSubscriber.mo124a();
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!this.f36321l.compareAndSet(innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36318i) {
                this.f36318i = true;
                m5455f();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36322m, j);
                m5455f();
            }
        }

        /* renamed from: a */
        public void m5462a(U u, InnerSubscriber<T, U> innerSubscriber) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                SimpleQueue simpleQueue = innerSubscriber.f36307f;
                if (simpleQueue == null) {
                    simpleQueue = new SpscArrayQueue(this.f36316g);
                    innerSubscriber.f36307f = simpleQueue;
                }
                if (!simpleQueue.offer(u)) {
                    mo290a((Throwable) new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                long j = this.f36322m.get();
                SimpleQueue<U> simpleQueue2 = innerSubscriber.f36307f;
                if (j == 0 || (simpleQueue2 != null && !simpleQueue2.isEmpty())) {
                    if (simpleQueue2 == null) {
                        simpleQueue2 = m5460b(innerSubscriber);
                    }
                    if (!simpleQueue2.offer(u)) {
                        mo290a((Throwable) new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.f36312c.mo291a((Subscriber<? super U>) u);
                    if (j != Long.MAX_VALUE) {
                        this.f36322m.decrementAndGet();
                    }
                    innerSubscriber.m5465a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            m5454g();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36318i) {
                RxJavaPlugins.m4582b(th);
            } else if (this.f36319j.m4696a(th)) {
                this.f36318i = true;
                m5455f();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: a */
        public void m5463a(InnerSubscriber<T, U> innerSubscriber, Throwable th) {
            if (this.f36319j.m4696a(th)) {
                innerSubscriber.f36306e = true;
                if (!this.f36314e) {
                    this.f36323n.cancel();
                    for (InnerSubscriber<?, ?> innerSubscriber2 : this.f36321l.getAndSet(f36311b)) {
                        innerSubscriber2.mo124a();
                    }
                }
                m5455f();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>, Disposable {

        /* renamed from: a */
        public final long f36302a;

        /* renamed from: b */
        public final MergeSubscriber<T, U> f36303b;

        /* renamed from: c */
        public final int f36304c;

        /* renamed from: d */
        public final int f36305d;

        /* renamed from: e */
        public volatile boolean f36306e;

        /* renamed from: f */
        public volatile SimpleQueue<U> f36307f;

        /* renamed from: g */
        public long f36308g;

        /* renamed from: h */
        public int f36309h;

        public InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j) {
            this.f36302a = j;
            this.f36303b = mergeSubscriber;
            this.f36305d = mergeSubscriber.f36316g;
            this.f36304c = this.f36305d >> 2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f36309h = a;
                        this.f36307f = queueSubscription;
                        this.f36306e = true;
                        this.f36303b.m5455f();
                        return;
                    } else if (a == 2) {
                        this.f36309h = a;
                        this.f36307f = queueSubscription;
                    }
                }
                subscription.mo287c(this.f36305d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36306e = true;
            this.f36303b.m5455f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(U u) {
            if (this.f36309h != 2) {
                this.f36303b.m5462a((MergeSubscriber<T, U>) u, (InnerSubscriber<T, MergeSubscriber<T, U>>) this);
            } else {
                this.f36303b.m5455f();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.f36303b.m5463a(this, th);
        }

        /* renamed from: a */
        public void m5465a(long j) {
            if (this.f36309h != 1) {
                long j2 = this.f36308g + j;
                if (j2 >= this.f36304c) {
                    this.f36308g = 0L;
                    get().mo287c(j2);
                    return;
                }
                this.f36308g = j2;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }
    }
}
