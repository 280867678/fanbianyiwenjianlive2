package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelRunOn<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final ParallelFlowable<? extends T> f39321a;

    /* renamed from: b */
    public final Scheduler f39322b;

    /* renamed from: c */
    public final int f39323c;

    /* loaded from: classes2.dex */
    final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback {

        /* renamed from: a */
        public final Subscriber<? super T>[] f39334a;

        /* renamed from: b */
        public final Subscriber<T>[] f39335b;

        public MultiWorkerCallback(Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2) {
            this.f39334a = subscriberArr;
            this.f39335b = subscriberArr2;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport.WorkerCallback
        /* renamed from: a */
        public void mo4762a(int i, Scheduler.Worker worker) {
            ParallelRunOn.this.m4850a(i, this.f39334a, this.f39335b, worker);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {

        /* renamed from: k */
        public final ConditionalSubscriber<? super T> f39336k;

        public RunOnConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            super(i, spscArrayQueue, worker);
            this.f39336k = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39328e, subscription)) {
                this.f39328e = subscription;
                this.f39336k.mo289a((Subscription) this);
                subscription.mo287c(this.f39324a);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
            if (r13 != 0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
            if (r18.f39332i == false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
            r2.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
            if (r18.f39329f == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0075, code lost:
            r13 = r18.f39330g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0077, code lost:
            if (r13 == null) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
            r2.clear();
            r3.mo290a(r13);
            r18.f39327d.mo124a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
            if (r2.isEmpty() == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
            r3.mo288c();
            r18.f39327d.mo124a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0093, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0096, code lost:
            if (r11 == 0) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
            if (r7 == Long.MAX_VALUE) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a1, code lost:
            r18.f39331h.addAndGet(-r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
            r7 = get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
            if (r7 != r6) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ad, code lost:
            r18.f39333j = r1;
            r6 = addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00b4, code lost:
            if (r6 != 0) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00b6, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00b7, code lost:
            r6 = r7;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r18 = this;
                r0 = r18
                int r1 = r0.f39333j
                io.reactivex.internal.queue.SpscArrayQueue<T> r2 = r0.f39326c
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super T> r3 = r0.f39336k
                int r4 = r0.f39325b
                r5 = 1
                r6 = 1
            Lc:
                java.util.concurrent.atomic.AtomicLong r7 = r0.f39331h
                long r7 = r7.get()
                r9 = 0
                r11 = r9
            L15:
                int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r13 == 0) goto L67
                boolean r14 = r0.f39332i
                if (r14 == 0) goto L21
                r2.clear()
                return
            L21:
                boolean r14 = r0.f39329f
                if (r14 == 0) goto L35
                java.lang.Throwable r15 = r0.f39330g
                if (r15 == 0) goto L35
                r2.clear()
                r3.mo290a(r15)
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L35:
                java.lang.Object r15 = r2.poll()
                r16 = 0
                if (r15 != 0) goto L40
                r17 = 1
                goto L42
            L40:
                r17 = 0
            L42:
                if (r14 == 0) goto L4f
                if (r17 == 0) goto L4f
                r3.mo288c()
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L4f:
                if (r17 == 0) goto L52
                goto L67
            L52:
                boolean r13 = r3.mo4858b(r15)
                if (r13 == 0) goto L5b
                r13 = 1
                long r11 = r11 + r13
            L5b:
                int r1 = r1 + 1
                if (r1 != r4) goto L15
                org.reactivestreams.Subscription r13 = r0.f39328e
                long r14 = (long) r1
                r13.mo287c(r14)
                r1 = 0
                goto L15
            L67:
                if (r13 != 0) goto L94
                boolean r13 = r0.f39332i
                if (r13 == 0) goto L71
                r2.clear()
                return
            L71:
                boolean r13 = r0.f39329f
                if (r13 == 0) goto L94
                java.lang.Throwable r13 = r0.f39330g
                if (r13 == 0) goto L85
                r2.clear()
                r3.mo290a(r13)
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L85:
                boolean r13 = r2.isEmpty()
                if (r13 == 0) goto L94
                r3.mo288c()
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L94:
                int r13 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r13 == 0) goto La7
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r13 == 0) goto La7
                java.util.concurrent.atomic.AtomicLong r7 = r0.f39331h
                long r8 = -r11
                r7.addAndGet(r8)
            La7:
                int r7 = r18.get()
                if (r7 != r6) goto Lb7
                r0.f39333j = r1
                int r6 = -r6
                int r6 = r0.addAndGet(r6)
                if (r6 != 0) goto Lc
                return
            Lb7:
                r6 = r7
                goto Lc
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelRunOn.RunOnConditionalSubscriber.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {

        /* renamed from: k */
        public final Subscriber<? super T> f39337k;

        public RunOnSubscriber(Subscriber<? super T> subscriber, int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            super(i, spscArrayQueue, worker);
            this.f39337k = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39328e, subscription)) {
                this.f39328e = subscription;
                this.f39337k.mo289a((Subscription) this);
                subscription.mo287c(this.f39324a);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
            if (r13 != 0) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
            if (r18.f39332i == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
            r2.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
            if (r18.f39329f == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
            r13 = r18.f39330g;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0074, code lost:
            if (r13 == null) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
            r2.clear();
            r3.mo290a(r13);
            r18.f39327d.mo124a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
            if (r2.isEmpty() == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
            r3.mo288c();
            r18.f39327d.mo124a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0093, code lost:
            if (r11 == 0) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
            if (r7 == Long.MAX_VALUE) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x009e, code lost:
            r18.f39331h.addAndGet(-r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00a4, code lost:
            r7 = get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00a8, code lost:
            if (r7 != r6) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
            r18.f39333j = r1;
            r6 = addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
            if (r6 != 0) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00b3, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
            r6 = r7;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r18 = this;
                r0 = r18
                int r1 = r0.f39333j
                io.reactivex.internal.queue.SpscArrayQueue<T> r2 = r0.f39326c
                org.reactivestreams.Subscriber<? super T> r3 = r0.f39337k
                int r4 = r0.f39325b
                r5 = 1
                r6 = 1
            Lc:
                java.util.concurrent.atomic.AtomicLong r7 = r0.f39331h
                long r7 = r7.get()
                r9 = 0
                r11 = r9
            L15:
                int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
                if (r13 == 0) goto L64
                boolean r14 = r0.f39332i
                if (r14 == 0) goto L21
                r2.clear()
                return
            L21:
                boolean r14 = r0.f39329f
                if (r14 == 0) goto L35
                java.lang.Throwable r15 = r0.f39330g
                if (r15 == 0) goto L35
                r2.clear()
                r3.mo290a(r15)
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L35:
                java.lang.Object r15 = r2.poll()
                r16 = 0
                if (r15 != 0) goto L40
                r17 = 1
                goto L42
            L40:
                r17 = 0
            L42:
                if (r14 == 0) goto L4f
                if (r17 == 0) goto L4f
                r3.mo288c()
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L4f:
                if (r17 == 0) goto L52
                goto L64
            L52:
                r3.mo291a(r15)
                r13 = 1
                long r11 = r11 + r13
                int r1 = r1 + 1
                if (r1 != r4) goto L15
                org.reactivestreams.Subscription r13 = r0.f39328e
                long r14 = (long) r1
                r13.mo287c(r14)
                r1 = 0
                goto L15
            L64:
                if (r13 != 0) goto L91
                boolean r13 = r0.f39332i
                if (r13 == 0) goto L6e
                r2.clear()
                return
            L6e:
                boolean r13 = r0.f39329f
                if (r13 == 0) goto L91
                java.lang.Throwable r13 = r0.f39330g
                if (r13 == 0) goto L82
                r2.clear()
                r3.mo290a(r13)
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L82:
                boolean r13 = r2.isEmpty()
                if (r13 == 0) goto L91
                r3.mo288c()
                io.reactivex.Scheduler$Worker r1 = r0.f39327d
                r1.mo124a()
                return
            L91:
                int r13 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r13 == 0) goto La4
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r13 == 0) goto La4
                java.util.concurrent.atomic.AtomicLong r7 = r0.f39331h
                long r8 = -r11
                r7.addAndGet(r8)
            La4:
                int r7 = r18.get()
                if (r7 != r6) goto Lb4
                r0.f39333j = r1
                int r6 = -r6
                int r6 = r0.addAndGet(r6)
                if (r6 != 0) goto Lc
                return
            Lb4:
                r6 = r7
                goto Lc
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelRunOn.RunOnSubscriber.run():void");
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super T>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<T>[] subscriberArr2 = new Subscriber[length];
            Scheduler scheduler = this.f39322b;
            if (scheduler instanceof SchedulerMultiWorkerSupport) {
                ((SchedulerMultiWorkerSupport) scheduler).mo4763a(length, new MultiWorkerCallback(subscriberArr, subscriberArr2));
            } else {
                for (int i = 0; i < length; i++) {
                    m4850a(i, subscriberArr, subscriberArr2, this.f39322b.mo4526b());
                }
            }
            this.f39321a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {

        /* renamed from: a */
        public final int f39324a;

        /* renamed from: b */
        public final int f39325b;

        /* renamed from: c */
        public final SpscArrayQueue<T> f39326c;

        /* renamed from: d */
        public final Scheduler.Worker f39327d;

        /* renamed from: e */
        public Subscription f39328e;

        /* renamed from: f */
        public volatile boolean f39329f;

        /* renamed from: g */
        public Throwable f39330g;

        /* renamed from: h */
        public final AtomicLong f39331h = new AtomicLong();

        /* renamed from: i */
        public volatile boolean f39332i;

        /* renamed from: j */
        public int f39333j;

        public BaseRunOnSubscriber(int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            this.f39324a = i;
            this.f39326c = spscArrayQueue;
            this.f39325b = i - (i >> 2);
            this.f39327d = worker;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            if (!this.f39329f) {
                if (!this.f39326c.offer(t)) {
                    this.f39328e.cancel();
                    mo290a((Throwable) new MissingBackpressureException("Queue is full?!"));
                    return;
                }
                m4849b();
            }
        }

        /* renamed from: b */
        public final void m4849b() {
            if (getAndIncrement() == 0) {
                this.f39327d.mo4525a(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public final void mo288c() {
            if (!this.f39329f) {
                this.f39329f = true;
                m4849b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (!this.f39332i) {
                this.f39332i = true;
                this.f39328e.cancel();
                this.f39327d.mo124a();
                if (getAndIncrement() == 0) {
                    this.f39326c.clear();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f39331h, j);
                m4849b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo290a(Throwable th) {
            if (this.f39329f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39330g = th;
            this.f39329f = true;
            m4849b();
        }
    }

    /* renamed from: a */
    public void m4850a(int i, Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2, Scheduler.Worker worker) {
        Subscriber<? super T> subscriber = subscriberArr[i];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f39323c);
        if (subscriber instanceof ConditionalSubscriber) {
            subscriberArr2[i] = new RunOnConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39323c, spscArrayQueue, worker);
        } else {
            subscriberArr2[i] = new RunOnSubscriber(subscriber, this.f39323c, spscArrayQueue, worker);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39321a.mo4608a();
    }
}
