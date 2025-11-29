package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWindowTimed<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* renamed from: c */
    public final long f37284c;

    /* renamed from: d */
    public final long f37285d;

    /* renamed from: e */
    public final TimeUnit f37286e;

    /* renamed from: f */
    public final Scheduler f37287f;

    /* renamed from: g */
    public final long f37288g;

    /* renamed from: h */
    public final int f37289h;

    /* renamed from: i */
    public final boolean f37290i;

    /* loaded from: classes2.dex */
    static final class WindowExactBoundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {

        /* renamed from: h */
        public final long f37291h;

        /* renamed from: i */
        public final TimeUnit f37292i;

        /* renamed from: j */
        public final Scheduler f37293j;

        /* renamed from: k */
        public final int f37294k;

        /* renamed from: l */
        public final boolean f37295l;

        /* renamed from: m */
        public final long f37296m;

        /* renamed from: n */
        public final Scheduler.Worker f37297n;

        /* renamed from: o */
        public long f37298o;

        /* renamed from: p */
        public long f37299p;

        /* renamed from: q */
        public Subscription f37300q;

        /* renamed from: r */
        public UnicastProcessor<T> f37301r;

        /* renamed from: s */
        public volatile boolean f37302s;

        /* renamed from: t */
        public final SequentialDisposable f37303t = new SequentialDisposable();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConsumerIndexHolder implements Runnable {

            /* renamed from: a */
            public final long f37304a;

            /* renamed from: b */
            public final WindowExactBoundedSubscriber<?> f37305b;

            public ConsumerIndexHolder(long j, WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber) {
                this.f37304a = j;
                this.f37305b = windowExactBoundedSubscriber;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber = this.f37305b;
                if (!windowExactBoundedSubscriber.f39769e) {
                    windowExactBoundedSubscriber.f39768d.offer(this);
                } else {
                    windowExactBoundedSubscriber.f37302s = true;
                    windowExactBoundedSubscriber.m5259a();
                }
                if (windowExactBoundedSubscriber.m4726f()) {
                    windowExactBoundedSubscriber.m5256h();
                }
            }
        }

        public WindowExactBoundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(subscriber, new MpscLinkedQueue());
            this.f37291h = j;
            this.f37292i = timeUnit;
            this.f37293j = scheduler;
            this.f37294k = i;
            this.f37296m = j2;
            this.f37295l = z;
            if (z) {
                this.f37297n = scheduler.mo4526b();
            } else {
                this.f37297n = null;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39770f = true;
            if (m4726f()) {
                m5256h();
            }
            this.f39767c.mo288c();
            m5259a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39769e = true;
        }

        /* renamed from: h */
        public void m5256h() {
            SimpleQueue simpleQueue = this.f39768d;
            Subscriber<? super V> subscriber = this.f39767c;
            UnicastProcessor<T> unicastProcessor = this.f37301r;
            int i = 1;
            while (!this.f37302s) {
                boolean z = this.f39770f;
                Object poll = simpleQueue.poll();
                boolean z2 = poll == null;
                boolean z3 = poll instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.f37301r = null;
                    simpleQueue.clear();
                    Throwable th = this.f39771g;
                    if (th != null) {
                        unicastProcessor.mo290a(th);
                    } else {
                        unicastProcessor.mo288c();
                    }
                    m5259a();
                    return;
                } else if (z2) {
                    i = mo4639a(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    i = i;
                    if (z3) {
                        ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) poll;
                        if (this.f37295l || this.f37299p == consumerIndexHolder.f37304a) {
                            unicastProcessor.mo288c();
                            this.f37298o = 0L;
                            unicastProcessor = UnicastProcessor.m4537b(this.f37294k);
                            this.f37301r = unicastProcessor;
                            long e = mo4635e();
                            if (e != 0) {
                                subscriber.mo291a(unicastProcessor);
                                if (e != Long.MAX_VALUE) {
                                    mo4638a(1L);
                                }
                            } else {
                                this.f37301r = null;
                                this.f39768d.clear();
                                this.f37300q.cancel();
                                subscriber.mo290a((Throwable) new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                m5259a();
                                return;
                            }
                        }
                    } else {
                        NotificationLite.m4657b(poll);
                        unicastProcessor.mo291a((UnicastProcessor<T>) poll);
                        long j = this.f37298o + 1;
                        if (j >= this.f37296m) {
                            this.f37299p++;
                            this.f37298o = 0L;
                            unicastProcessor.mo288c();
                            long e2 = mo4635e();
                            if (e2 != 0) {
                                UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37294k);
                                this.f37301r = b;
                                this.f39767c.mo291a(b);
                                if (e2 != Long.MAX_VALUE) {
                                    mo4638a(1L);
                                }
                                if (this.f37295l) {
                                    this.f37303t.get().mo124a();
                                    Scheduler.Worker worker = this.f37297n;
                                    ConsumerIndexHolder consumerIndexHolder2 = new ConsumerIndexHolder(this.f37299p, this);
                                    long j2 = this.f37291h;
                                    this.f37303t.m5600a(worker.mo4779a(consumerIndexHolder2, j2, j2, this.f37292i));
                                }
                                unicastProcessor = b;
                            } else {
                                this.f37301r = null;
                                this.f37300q.cancel();
                                this.f39767c.mo290a((Throwable) new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                m5259a();
                                return;
                            }
                        } else {
                            this.f37298o = j;
                        }
                    }
                }
            }
            this.f37300q.cancel();
            simpleQueue.clear();
            m5259a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            Disposable disposable;
            if (SubscriptionHelper.m4704a(this.f37300q, subscription)) {
                this.f37300q = subscription;
                Subscriber<? super V> subscriber = this.f39767c;
                subscriber.mo289a((Subscription) this);
                if (!this.f39769e) {
                    UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37294k);
                    this.f37301r = b;
                    long e = mo4635e();
                    if (e != 0) {
                        subscriber.mo291a(b);
                        if (e != Long.MAX_VALUE) {
                            mo4638a(1L);
                        }
                        ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f37299p, this);
                        if (this.f37295l) {
                            Scheduler.Worker worker = this.f37297n;
                            long j = this.f37291h;
                            disposable = worker.mo4779a(consumerIndexHolder, j, j, this.f37292i);
                        } else {
                            Scheduler scheduler = this.f37293j;
                            long j2 = this.f37291h;
                            disposable = scheduler.mo4753a(consumerIndexHolder, j2, j2, this.f37292i);
                        }
                        if (this.f37303t.m5600a(disposable)) {
                            subscription.mo287c(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    this.f39769e = true;
                    subscription.cancel();
                    subscriber.mo290a((Throwable) new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37302s) {
                if (m4725g()) {
                    UnicastProcessor<T> unicastProcessor = this.f37301r;
                    unicastProcessor.mo291a((UnicastProcessor<T>) t);
                    long j = this.f37298o + 1;
                    if (j >= this.f37296m) {
                        this.f37299p++;
                        this.f37298o = 0L;
                        unicastProcessor.mo288c();
                        long e = mo4635e();
                        if (e != 0) {
                            UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37294k);
                            this.f37301r = b;
                            this.f39767c.mo291a(b);
                            if (e != Long.MAX_VALUE) {
                                mo4638a(1L);
                            }
                            if (this.f37295l) {
                                this.f37303t.get().mo124a();
                                Scheduler.Worker worker = this.f37297n;
                                ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f37299p, this);
                                long j2 = this.f37291h;
                                this.f37303t.m5600a(worker.mo4779a(consumerIndexHolder, j2, j2, this.f37292i));
                            }
                        } else {
                            this.f37301r = null;
                            this.f37300q.cancel();
                            this.f39767c.mo290a((Throwable) new MissingBackpressureException("Could not deliver window due to lack of requests"));
                            m5259a();
                            return;
                        }
                    } else {
                        this.f37298o = j;
                    }
                    if (mo4639a(-1) == 0) {
                        return;
                    }
                } else {
                    SimpleQueue simpleQueue = this.f39768d;
                    NotificationLite.m4651e(t);
                    simpleQueue.offer(t);
                    if (!m4726f()) {
                        return;
                    }
                }
                m5256h();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39771g = th;
            this.f39770f = true;
            if (m4726f()) {
                m5256h();
            }
            this.f39767c.mo290a(th);
            m5259a();
        }

        /* renamed from: a */
        public void m5259a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this.f37303t);
            Scheduler.Worker worker = this.f37297n;
            if (worker != null) {
                worker.mo124a();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Flowable<T>> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        long j = this.f37284c;
        long j2 = this.f37285d;
        if (j == j2) {
            long j3 = this.f37288g;
            if (j3 == Long.MAX_VALUE) {
                this.f35855b.m5745a((FlowableSubscriber) new WindowExactUnboundedSubscriber(serializedSubscriber, j, this.f37286e, this.f37287f, this.f37289h));
            } else {
                this.f35855b.m5745a((FlowableSubscriber) new WindowExactBoundedSubscriber(serializedSubscriber, j, this.f37286e, this.f37287f, this.f37289h, j3, this.f37290i));
            }
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new WindowSkipSubscriber(serializedSubscriber, j, j2, this.f37286e, this.f37287f.mo4526b(), this.f37289h));
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowExactUnboundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: h */
        public static final Object f37306h = new Object();

        /* renamed from: i */
        public final long f37307i;

        /* renamed from: j */
        public final TimeUnit f37308j;

        /* renamed from: k */
        public final Scheduler f37309k;

        /* renamed from: l */
        public final int f37310l;

        /* renamed from: m */
        public Subscription f37311m;

        /* renamed from: n */
        public UnicastProcessor<T> f37312n;

        /* renamed from: o */
        public final SequentialDisposable f37313o = new SequentialDisposable();

        /* renamed from: p */
        public volatile boolean f37314p;

        public WindowExactUnboundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.f37307i = j;
            this.f37308j = timeUnit;
            this.f37309k = scheduler;
            this.f37310l = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37311m, subscription)) {
                this.f37311m = subscription;
                this.f37312n = UnicastProcessor.m4537b(this.f37310l);
                Subscriber<? super V> subscriber = this.f39767c;
                subscriber.mo289a((Subscription) this);
                long e = mo4635e();
                if (e != 0) {
                    subscriber.mo291a(this.f37312n);
                    if (e != Long.MAX_VALUE) {
                        mo4638a(1L);
                    }
                    if (!this.f39769e) {
                        SequentialDisposable sequentialDisposable = this.f37313o;
                        Scheduler scheduler = this.f37309k;
                        long j = this.f37307i;
                        if (sequentialDisposable.m5600a(scheduler.mo4753a(this, j, j, this.f37308j))) {
                            subscription.mo287c(Long.MAX_VALUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.f39769e = true;
                subscription.cancel();
                subscriber.mo290a((Throwable) new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39770f = true;
            if (m4726f()) {
                m5254h();
            }
            this.f39767c.mo288c();
            m5255a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39769e = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
            r2.mo290a(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
            r2.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
            r10.f37312n = null;
            r0.clear();
            m5255a();
            r0 = r10.f39771g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5254h() {
            /*
                r10 = this;
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r10.f39768d
                org.reactivestreams.Subscriber<? super V> r1 = r10.f39767c
                io.reactivex.processors.UnicastProcessor<T> r2 = r10.f37312n
                r3 = 1
            L7:
                boolean r4 = r10.f37314p
                boolean r5 = r10.f39770f
                java.lang.Object r6 = r0.poll()
                r7 = 0
                if (r5 == 0) goto L2c
                if (r6 == 0) goto L18
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.f37306h
                if (r6 != r5) goto L2c
            L18:
                r10.f37312n = r7
                r0.clear()
                r10.m5255a()
                java.lang.Throwable r0 = r10.f39771g
                if (r0 == 0) goto L28
                r2.mo290a(r0)
                goto L2b
            L28:
                r2.mo288c()
            L2b:
                return
            L2c:
                if (r6 != 0) goto L36
                int r3 = -r3
                int r3 = r10.mo4639a(r3)
                if (r3 != 0) goto L7
                return
            L36:
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.f37306h
                if (r6 != r5) goto L83
                r2.mo288c()
                if (r4 != 0) goto L7d
                int r2 = r10.f37310l
                io.reactivex.processors.UnicastProcessor r2 = io.reactivex.processors.UnicastProcessor.m4537b(r2)
                r10.f37312n = r2
                long r4 = r10.mo4635e()
                r8 = 0
                int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r6 == 0) goto L63
                r1.mo291a(r2)
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r8 == 0) goto L7
                r4 = 1
                r10.mo4638a(r4)
                goto L7
            L63:
                r10.f37312n = r7
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r10.f39768d
                r0.clear()
                org.reactivestreams.Subscription r0 = r10.f37311m
                r0.cancel()
                r10.m5255a()
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r2 = "Could not deliver first window due to lack of requests."
                r0.<init>(r2)
                r1.mo290a(r0)
                return
            L7d:
                org.reactivestreams.Subscription r4 = r10.f37311m
                r4.cancel()
                goto L7
            L83:
                io.reactivex.internal.util.NotificationLite.m4657b(r6)
                r2.mo291a(r6)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.m5254h():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39769e) {
                this.f37314p = true;
                m5255a();
            }
            this.f39768d.offer(f37306h);
            if (m4726f()) {
                m5254h();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37314p) {
                if (m4725g()) {
                    this.f37312n.mo291a((UnicastProcessor<T>) t);
                    if (mo4639a(-1) == 0) {
                        return;
                    }
                } else {
                    SimpleQueue simpleQueue = this.f39768d;
                    NotificationLite.m4651e(t);
                    simpleQueue.offer(t);
                    if (!m4726f()) {
                        return;
                    }
                }
                m5254h();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39771g = th;
            this.f39770f = true;
            if (m4726f()) {
                m5254h();
            }
            this.f39767c.mo290a(th);
            m5255a();
        }

        /* renamed from: a */
        public void m5255a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this.f37313o);
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowSkipSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription, Runnable {

        /* renamed from: h */
        public final long f37315h;

        /* renamed from: i */
        public final long f37316i;

        /* renamed from: j */
        public final TimeUnit f37317j;

        /* renamed from: k */
        public final Scheduler.Worker f37318k;

        /* renamed from: l */
        public final int f37319l;

        /* renamed from: m */
        public final List<UnicastProcessor<T>> f37320m = new LinkedList();

        /* renamed from: n */
        public Subscription f37321n;

        /* renamed from: o */
        public volatile boolean f37322o;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public final class Completion implements Runnable {

            /* renamed from: a */
            public final UnicastProcessor<T> f37323a;

            public Completion(UnicastProcessor<T> unicastProcessor) {
                this.f37323a = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipSubscriber.this.m5252a((UnicastProcessor) this.f37323a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SubjectWork<T> {

            /* renamed from: a */
            public final UnicastProcessor<T> f37324a;

            /* renamed from: b */
            public final boolean f37325b;

            public SubjectWork(UnicastProcessor<T> unicastProcessor, boolean z) {
                this.f37324a = unicastProcessor;
                this.f37325b = z;
            }
        }

        public WindowSkipSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.f37315h = j;
            this.f37316i = j2;
            this.f37317j = timeUnit;
            this.f37318k = worker;
            this.f37319l = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37321n, subscription)) {
                this.f37321n = subscription;
                this.f39767c.mo289a((Subscription) this);
                if (!this.f39769e) {
                    long e = mo4635e();
                    if (e != 0) {
                        UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37319l);
                        this.f37320m.add(b);
                        this.f39767c.mo291a(b);
                        if (e != Long.MAX_VALUE) {
                            mo4638a(1L);
                        }
                        this.f37318k.mo4524a(new Completion(b), this.f37315h, this.f37317j);
                        Scheduler.Worker worker = this.f37318k;
                        long j = this.f37316i;
                        worker.mo4779a(this, j, j, this.f37317j);
                        subscription.mo287c(Long.MAX_VALUE);
                        return;
                    }
                    subscription.cancel();
                    this.f39767c.mo290a((Throwable) new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39770f = true;
            if (m4726f()) {
                m5251h();
            }
            this.f39767c.mo288c();
            m5253a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39769e = true;
        }

        /* renamed from: h */
        public void m5251h() {
            SimpleQueue simpleQueue = this.f39768d;
            Subscriber<? super V> subscriber = this.f39767c;
            List<UnicastProcessor<T>> list = this.f37320m;
            int i = 1;
            while (!this.f37322o) {
                boolean z = this.f39770f;
                T t = (T) simpleQueue.poll();
                boolean z2 = t == null;
                boolean z3 = t instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    simpleQueue.clear();
                    Throwable th = this.f39771g;
                    if (th != null) {
                        for (UnicastProcessor<T> unicastProcessor : list) {
                            unicastProcessor.mo290a(th);
                        }
                    } else {
                        for (UnicastProcessor<T> unicastProcessor2 : list) {
                            unicastProcessor2.mo288c();
                        }
                    }
                    list.clear();
                    m5253a();
                    return;
                } else if (z2) {
                    i = mo4639a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (z3) {
                    SubjectWork subjectWork = (SubjectWork) t;
                    if (!subjectWork.f37325b) {
                        list.remove(subjectWork.f37324a);
                        subjectWork.f37324a.mo288c();
                        if (list.isEmpty() && this.f39769e) {
                            this.f37322o = true;
                        }
                    } else if (!this.f39769e) {
                        long e = mo4635e();
                        if (e != 0) {
                            UnicastProcessor<T> b = UnicastProcessor.m4537b(this.f37319l);
                            list.add(b);
                            subscriber.mo291a(b);
                            if (e != Long.MAX_VALUE) {
                                mo4638a(1L);
                            }
                            this.f37318k.mo4524a(new Completion(b), this.f37315h, this.f37317j);
                        } else {
                            subscriber.mo290a((Throwable) new MissingBackpressureException("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    for (UnicastProcessor<T> unicastProcessor3 : list) {
                        unicastProcessor3.mo291a((UnicastProcessor<T>) t);
                    }
                }
            }
            this.f37321n.cancel();
            m5253a();
            simpleQueue.clear();
            list.clear();
        }

        @Override // java.lang.Runnable
        public void run() {
            SubjectWork subjectWork = new SubjectWork(UnicastProcessor.m4537b(this.f37319l), true);
            if (!this.f39769e) {
                this.f39768d.offer(subjectWork);
            }
            if (m4726f()) {
                m5251h();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (m4725g()) {
                for (UnicastProcessor<T> unicastProcessor : this.f37320m) {
                    unicastProcessor.mo291a((UnicastProcessor<T>) t);
                }
                if (mo4639a(-1) == 0) {
                    return;
                }
            } else {
                this.f39768d.offer(t);
                if (!m4726f()) {
                    return;
                }
            }
            m5251h();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39771g = th;
            this.f39770f = true;
            if (m4726f()) {
                m5251h();
            }
            this.f39767c.mo290a(th);
            m5253a();
        }

        /* renamed from: a */
        public void m5253a() {
            this.f37318k.mo124a();
        }

        /* renamed from: a */
        public void m5252a(UnicastProcessor<T> unicastProcessor) {
            this.f39768d.offer(new SubjectWork(unicastProcessor, false));
            if (m4726f()) {
                m5251h();
            }
        }
    }
}
