package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWindow<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* renamed from: c */
    public final long f37195c;

    /* renamed from: d */
    public final long f37196d;

    /* renamed from: e */
    public final int f37197e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Flowable<T>> subscriber) {
        long j = this.f37196d;
        long j2 = this.f37195c;
        if (j == j2) {
            this.f35855b.m5745a((FlowableSubscriber) new WindowExactSubscriber(subscriber, j2, this.f37197e));
        } else if (j > j2) {
            this.f35855b.m5745a((FlowableSubscriber) new WindowSkipSubscriber(subscriber, j2, j, this.f37197e));
        } else {
            this.f35855b.m5745a((FlowableSubscriber) new WindowOverlapSubscriber(subscriber, j2, j, this.f37197e));
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowExactSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Flowable<T>> f37198a;

        /* renamed from: b */
        public final long f37199b;

        /* renamed from: c */
        public final AtomicBoolean f37200c = new AtomicBoolean();

        /* renamed from: d */
        public final int f37201d;

        /* renamed from: e */
        public long f37202e;

        /* renamed from: f */
        public Subscription f37203f;

        /* renamed from: g */
        public UnicastProcessor<T> f37204g;

        public WindowExactSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, int i) {
            super(1);
            this.f37198a = subscriber;
            this.f37199b = j;
            this.f37201d = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37203f, subscription)) {
                this.f37203f = subscription;
                this.f37198a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            UnicastProcessor<T> unicastProcessor = this.f37204g;
            if (unicastProcessor != null) {
                this.f37204g = null;
                unicastProcessor.mo288c();
            }
            this.f37198a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f37200c.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f37203f.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f37202e;
            UnicastProcessor<T> unicastProcessor = this.f37204g;
            if (j == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.m4539a(this.f37201d, this);
                this.f37204g = unicastProcessor;
                this.f37198a.mo291a(unicastProcessor);
            }
            long j2 = j + 1;
            unicastProcessor.mo291a((UnicastProcessor<T>) t);
            if (j2 == this.f37199b) {
                this.f37202e = 0L;
                this.f37204g = null;
                unicastProcessor.mo288c();
                return;
            }
            this.f37202e = j2;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                this.f37203f.mo287c(BackpressureHelper.m4692b(this.f37199b, j));
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.f37204g;
            if (unicastProcessor != null) {
                this.f37204g = null;
                unicastProcessor.mo290a(th);
            }
            this.f37198a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Flowable<T>> f37205a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<UnicastProcessor<T>> f37206b;

        /* renamed from: c */
        public final long f37207c;

        /* renamed from: d */
        public final long f37208d;

        /* renamed from: e */
        public final ArrayDeque<UnicastProcessor<T>> f37209e = new ArrayDeque<>();

        /* renamed from: f */
        public final AtomicBoolean f37210f = new AtomicBoolean();

        /* renamed from: g */
        public final AtomicBoolean f37211g = new AtomicBoolean();

        /* renamed from: h */
        public final AtomicLong f37212h = new AtomicLong();

        /* renamed from: i */
        public final AtomicInteger f37213i = new AtomicInteger();

        /* renamed from: j */
        public final int f37214j;

        /* renamed from: k */
        public long f37215k;

        /* renamed from: l */
        public long f37216l;

        /* renamed from: m */
        public Subscription f37217m;

        /* renamed from: n */
        public volatile boolean f37218n;

        /* renamed from: o */
        public Throwable f37219o;

        /* renamed from: p */
        public volatile boolean f37220p;

        public WindowOverlapSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, int i) {
            super(1);
            this.f37205a = subscriber;
            this.f37207c = j;
            this.f37208d = j2;
            this.f37206b = new SpscLinkedArrayQueue<>(i);
            this.f37214j = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37217m, subscription)) {
                this.f37217m = subscription;
                this.f37205a.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
            if (r10 != 0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
            if (m5275a(r14.f37218n, r1.isEmpty(), r0, r1) == false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
            if (r8 == 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
            if (r4 == Long.MAX_VALUE) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
            r14.f37212h.addAndGet(-r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
            r3 = r14.f37213i.addAndGet(-r3);
         */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5274b() {
            /*
                r14 = this;
                java.util.concurrent.atomic.AtomicInteger r0 = r14.f37213i
                int r0 = r0.getAndIncrement()
                if (r0 == 0) goto L9
                return
            L9:
                org.reactivestreams.Subscriber<? super io.reactivex.Flowable<T>> r0 = r14.f37205a
                io.reactivex.internal.queue.SpscLinkedArrayQueue<io.reactivex.processors.UnicastProcessor<T>> r1 = r14.f37206b
                r2 = 1
                r3 = 1
            Lf:
                java.util.concurrent.atomic.AtomicLong r4 = r14.f37212h
                long r4 = r4.get()
                r6 = 0
                r8 = r6
            L18:
                int r10 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r10 == 0) goto L3a
                boolean r11 = r14.f37218n
                java.lang.Object r12 = r1.poll()
                io.reactivex.processors.UnicastProcessor r12 = (io.reactivex.processors.UnicastProcessor) r12
                if (r12 != 0) goto L28
                r13 = 1
                goto L29
            L28:
                r13 = 0
            L29:
                boolean r11 = r14.m5275a(r11, r13, r0, r1)
                if (r11 == 0) goto L30
                return
            L30:
                if (r13 == 0) goto L33
                goto L3a
            L33:
                r0.mo291a(r12)
                r10 = 1
                long r8 = r8 + r10
                goto L18
            L3a:
                if (r10 != 0) goto L49
                boolean r10 = r14.f37218n
                boolean r11 = r1.isEmpty()
                boolean r10 = r14.m5275a(r10, r11, r0, r1)
                if (r10 == 0) goto L49
                return
            L49:
                int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r10 == 0) goto L5c
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r10 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r10 == 0) goto L5c
                java.util.concurrent.atomic.AtomicLong r4 = r14.f37212h
                long r5 = -r8
                r4.addAndGet(r5)
            L5c:
                java.util.concurrent.atomic.AtomicInteger r4 = r14.f37213i
                int r3 = -r3
                int r3 = r4.addAndGet(r3)
                if (r3 != 0) goto Lf
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindow.WindowOverlapSubscriber.m5274b():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37218n) {
                Iterator<UnicastProcessor<T>> it = this.f37209e.iterator();
                while (it.hasNext()) {
                    it.next().mo288c();
                }
                this.f37209e.clear();
                this.f37218n = true;
                m5274b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37220p = true;
            if (this.f37210f.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f37217m.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37218n) {
                long j = this.f37215k;
                if (j == 0 && !this.f37220p) {
                    getAndIncrement();
                    UnicastProcessor<T> a = UnicastProcessor.m4539a(this.f37214j, this);
                    this.f37209e.offer(a);
                    this.f37206b.offer(a);
                    m5274b();
                }
                long j2 = j + 1;
                Iterator<UnicastProcessor<T>> it = this.f37209e.iterator();
                while (it.hasNext()) {
                    it.next().mo291a((UnicastProcessor<T>) t);
                }
                long j3 = this.f37216l + 1;
                if (j3 == this.f37207c) {
                    this.f37216l = j3 - this.f37208d;
                    UnicastProcessor<T> poll = this.f37209e.poll();
                    if (poll != null) {
                        poll.mo288c();
                    }
                } else {
                    this.f37216l = j3;
                }
                if (j2 == this.f37208d) {
                    this.f37215k = 0L;
                } else {
                    this.f37215k = j2;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37212h, j);
                if (this.f37211g.get() || !this.f37211g.compareAndSet(false, true)) {
                    this.f37217m.mo287c(BackpressureHelper.m4692b(this.f37208d, j));
                } else {
                    this.f37217m.mo287c(BackpressureHelper.m4694a(this.f37207c, BackpressureHelper.m4692b(this.f37208d, j - 1)));
                }
                m5274b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37218n) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            Iterator<UnicastProcessor<T>> it = this.f37209e.iterator();
            while (it.hasNext()) {
                it.next().mo290a(th);
            }
            this.f37209e.clear();
            this.f37219o = th;
            this.f37218n = true;
            m5274b();
        }

        /* renamed from: a */
        public boolean m5275a(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.f37220p) {
                spscLinkedArrayQueue.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.f37219o;
                if (th != null) {
                    spscLinkedArrayQueue.clear();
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

    /* loaded from: classes2.dex */
    static final class WindowSkipSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final Subscriber<? super Flowable<T>> f37221a;

        /* renamed from: b */
        public final long f37222b;

        /* renamed from: c */
        public final long f37223c;

        /* renamed from: d */
        public final AtomicBoolean f37224d = new AtomicBoolean();

        /* renamed from: e */
        public final AtomicBoolean f37225e = new AtomicBoolean();

        /* renamed from: f */
        public final int f37226f;

        /* renamed from: g */
        public long f37227g;

        /* renamed from: h */
        public Subscription f37228h;

        /* renamed from: i */
        public UnicastProcessor<T> f37229i;

        public WindowSkipSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, int i) {
            super(1);
            this.f37221a = subscriber;
            this.f37222b = j;
            this.f37223c = j2;
            this.f37226f = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37228h, subscription)) {
                this.f37228h = subscription;
                this.f37221a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            UnicastProcessor<T> unicastProcessor = this.f37229i;
            if (unicastProcessor != null) {
                this.f37229i = null;
                unicastProcessor.mo288c();
            }
            this.f37221a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f37224d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f37228h.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            long j = this.f37227g;
            UnicastProcessor<T> unicastProcessor = this.f37229i;
            if (j == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.m4539a(this.f37226f, this);
                this.f37229i = unicastProcessor;
                this.f37221a.mo291a(unicastProcessor);
            }
            long j2 = j + 1;
            if (unicastProcessor != null) {
                unicastProcessor.mo291a((UnicastProcessor<T>) t);
            }
            if (j2 == this.f37222b) {
                this.f37229i = null;
                unicastProcessor.mo288c();
            }
            if (j2 == this.f37223c) {
                this.f37227g = 0L;
            } else {
                this.f37227g = j2;
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (!SubscriptionHelper.m4703b(j)) {
                return;
            }
            if (this.f37225e.get() || !this.f37225e.compareAndSet(false, true)) {
                this.f37228h.mo287c(BackpressureHelper.m4692b(this.f37223c, j));
                return;
            }
            this.f37228h.mo287c(BackpressureHelper.m4694a(BackpressureHelper.m4692b(this.f37222b, j), BackpressureHelper.m4692b(this.f37223c - this.f37222b, j - 1)));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.f37229i;
            if (unicastProcessor != null) {
                this.f37229i = null;
                unicastProcessor.mo290a(th);
            }
            this.f37221a.mo290a(th);
        }
    }
}
