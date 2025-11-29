package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f39231a;

    /* renamed from: b */
    public final int f39232b;

    /* renamed from: c */
    public final int f39233c;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39232b;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super T>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            this.f39231a.mo292a(new ParallelDispatcher(subscriberArr, this.f39233c));
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final Subscriber<? super T>[] f39234a;

        /* renamed from: b */
        public final AtomicLongArray f39235b;

        /* renamed from: c */
        public final long[] f39236c;

        /* renamed from: d */
        public final int f39237d;

        /* renamed from: e */
        public final int f39238e;

        /* renamed from: f */
        public Subscription f39239f;

        /* renamed from: g */
        public SimpleQueue<T> f39240g;

        /* renamed from: h */
        public Throwable f39241h;

        /* renamed from: i */
        public volatile boolean f39242i;

        /* renamed from: j */
        public int f39243j;

        /* renamed from: k */
        public volatile boolean f39244k;

        /* renamed from: l */
        public final AtomicInteger f39245l = new AtomicInteger();

        /* renamed from: m */
        public int f39246m;

        /* renamed from: n */
        public int f39247n;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class RailSubscription implements Subscription {

            /* renamed from: a */
            public final int f39248a;

            /* renamed from: b */
            public final int f39249b;

            public RailSubscription(int i, int i2) {
                this.f39248a = i;
                this.f39249b = i2;
            }

            @Override // org.reactivestreams.Subscription
            /* renamed from: c */
            public void mo287c(long j) {
                long j2;
                if (SubscriptionHelper.m4703b(j)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.f39235b;
                    do {
                        j2 = atomicLongArray.get(this.f39248a);
                        if (j2 != Long.MAX_VALUE) {
                        } else {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f39248a, j2, BackpressureHelper.m4694a(j2, j)));
                    if (ParallelDispatcher.this.f39245l.get() == this.f39249b) {
                        ParallelDispatcher.this.m4874b();
                    }
                }
            }

            @Override // org.reactivestreams.Subscription
            public void cancel() {
                if (ParallelDispatcher.this.f39235b.compareAndSet(this.f39248a + this.f39249b, 0L, 1L)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i = this.f39249b;
                    parallelDispatcher.m4875a(i + i);
                }
            }
        }

        public ParallelDispatcher(Subscriber<? super T>[] subscriberArr, int i) {
            this.f39234a = subscriberArr;
            this.f39237d = i;
            this.f39238e = i - (i >> 2);
            int length = subscriberArr.length;
            int i2 = length + length;
            this.f39235b = new AtomicLongArray(i2 + 1);
            this.f39235b.lazySet(i2, length);
            this.f39236c = new long[length];
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39239f, subscription)) {
                this.f39239f = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f39247n = a;
                        this.f39240g = queueSubscription;
                        this.f39242i = true;
                        m4871f();
                        m4874b();
                        return;
                    } else if (a == 2) {
                        this.f39247n = a;
                        this.f39240g = queueSubscription;
                        m4871f();
                        subscription.mo287c(this.f39237d);
                        return;
                    }
                }
                this.f39240g = new SpscArrayQueue(this.f39237d);
                m4871f();
                subscription.mo287c(this.f39237d);
            }
        }

        /* renamed from: b */
        public void m4874b() {
            if (getAndIncrement() == 0) {
                if (this.f39247n == 1) {
                    m4872e();
                } else {
                    m4873d();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39242i = true;
            m4874b();
        }

        /* renamed from: d */
        public void m4873d() {
            Throwable th;
            SimpleQueue<T> simpleQueue = this.f39240g;
            Subscriber<? super T>[] subscriberArr = this.f39234a;
            AtomicLongArray atomicLongArray = this.f39235b;
            long[] jArr = this.f39236c;
            int length = jArr.length;
            int i = this.f39243j;
            int i2 = this.f39246m;
            int i3 = 1;
            while (true) {
                int i4 = 0;
                int i5 = i2;
                int i6 = 0;
                while (!this.f39244k) {
                    boolean z = this.f39242i;
                    if (!z || (th = this.f39241h) == null) {
                        boolean isEmpty = simpleQueue.isEmpty();
                        if (!z || !isEmpty) {
                            if (!isEmpty) {
                                long j = atomicLongArray.get(i);
                                long j2 = jArr[i];
                                if (j == j2 || atomicLongArray.get(length + i) != 0) {
                                    i6++;
                                } else {
                                    try {
                                        T poll = simpleQueue.poll();
                                        if (poll != null) {
                                            subscriberArr[i].mo291a((Subscriber<? super T>) poll);
                                            jArr[i] = j2 + 1;
                                            int i7 = i5 + 1;
                                            if (i7 == this.f39238e) {
                                                this.f39239f.mo287c(i7);
                                                i7 = 0;
                                            }
                                            i5 = i7;
                                            i6 = 0;
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m5628b(th2);
                                        this.f39239f.cancel();
                                        int length2 = subscriberArr.length;
                                        while (i4 < length2) {
                                            subscriberArr[i4].mo290a(th2);
                                            i4++;
                                        }
                                        return;
                                    }
                                }
                                i++;
                                if (i == length) {
                                    i = 0;
                                    continue;
                                }
                                if (i6 == length) {
                                }
                            }
                            i2 = i5;
                            int i8 = get();
                            if (i8 == i3) {
                                this.f39243j = i;
                                this.f39246m = i2;
                                i3 = addAndGet(-i3);
                                if (i3 == 0) {
                                    return;
                                }
                            } else {
                                i3 = i8;
                            }
                        } else {
                            int length3 = subscriberArr.length;
                            while (i4 < length3) {
                                subscriberArr[i4].mo288c();
                                i4++;
                            }
                            return;
                        }
                    } else {
                        simpleQueue.clear();
                        int length4 = subscriberArr.length;
                        while (i4 < length4) {
                            subscriberArr[i4].mo290a(th);
                            i4++;
                        }
                        return;
                    }
                }
                simpleQueue.clear();
                return;
            }
        }

        /* renamed from: e */
        public void m4872e() {
            SimpleQueue<T> simpleQueue = this.f39240g;
            Subscriber<? super T>[] subscriberArr = this.f39234a;
            AtomicLongArray atomicLongArray = this.f39235b;
            long[] jArr = this.f39236c;
            int length = jArr.length;
            int i = this.f39243j;
            int i2 = 1;
            while (true) {
                int i3 = 0;
                int i4 = 0;
                while (!this.f39244k) {
                    if (simpleQueue.isEmpty()) {
                        int length2 = subscriberArr.length;
                        while (i3 < length2) {
                            subscriberArr[i3].mo288c();
                            i3++;
                        }
                        return;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j == j2 || atomicLongArray.get(length + i) != 0) {
                        i4++;
                    } else {
                        try {
                            T poll = simpleQueue.poll();
                            if (poll == null) {
                                int length3 = subscriberArr.length;
                                while (i3 < length3) {
                                    subscriberArr[i3].mo288c();
                                    i3++;
                                }
                                return;
                            }
                            subscriberArr[i].mo291a((Subscriber<? super T>) poll);
                            jArr[i] = j2 + 1;
                            i4 = 0;
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f39239f.cancel();
                            int length4 = subscriberArr.length;
                            while (i3 < length4) {
                                subscriberArr[i3].mo290a(th);
                                i3++;
                            }
                            return;
                        }
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                        continue;
                    }
                    if (i4 == length) {
                        int i5 = get();
                        if (i5 == i2) {
                            this.f39243j = i;
                            i2 = addAndGet(-i2);
                            if (i2 == 0) {
                                return;
                            }
                        } else {
                            i2 = i5;
                        }
                    }
                }
                simpleQueue.clear();
                return;
            }
        }

        /* renamed from: f */
        public void m4871f() {
            Subscriber<? super T>[] subscriberArr = this.f39234a;
            int length = subscriberArr.length;
            int i = 0;
            while (i < length && !this.f39244k) {
                int i2 = i + 1;
                this.f39245l.lazySet(i2);
                subscriberArr[i].mo289a((Subscription) new RailSubscription(i, length));
                i = i2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f39247n != 0 || this.f39240g.offer(t)) {
                m4874b();
                return;
            }
            this.f39239f.cancel();
            mo290a((Throwable) new MissingBackpressureException("Queue is full?"));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39241h = th;
            this.f39242i = true;
            m4874b();
        }

        /* renamed from: a */
        public void m4875a(int i) {
            if (this.f39235b.decrementAndGet(i) == 0) {
                this.f39244k = true;
                this.f39239f.cancel();
                if (getAndIncrement() == 0) {
                    this.f39240g.clear();
                }
            }
        }
    }
}
