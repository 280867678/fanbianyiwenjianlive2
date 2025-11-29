package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelJoin<T> extends Flowable<T> {

    /* renamed from: b */
    public final ParallelFlowable<? extends T> f39250b;

    /* renamed from: c */
    public final int f39251c;

    /* renamed from: d */
    public final boolean f39252d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final JoinSubscriptionBase<T> f39253a;

        /* renamed from: b */
        public final int f39254b;

        /* renamed from: c */
        public final int f39255c;

        /* renamed from: d */
        public long f39256d;

        /* renamed from: e */
        public volatile SimplePlainQueue<T> f39257e;

        public JoinInnerSubscriber(JoinSubscriptionBase<T> joinSubscriptionBase, int i) {
            this.f39253a = joinSubscriptionBase;
            this.f39254b = i;
            this.f39255c = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, this.f39254b);
        }

        /* renamed from: b */
        public boolean m4869b() {
            return SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39253a.mo4860e();
        }

        /* renamed from: d */
        public SimplePlainQueue<T> m4868d() {
            SimplePlainQueue<T> simplePlainQueue = this.f39257e;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f39254b);
            this.f39257e = spscArrayQueue;
            return spscArrayQueue;
        }

        /* renamed from: e */
        public void m4867e() {
            long j = this.f39256d + 1;
            if (j == this.f39255c) {
                this.f39256d = 0L;
                get().mo287c(j);
                return;
            }
            this.f39256d = j;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f39253a.mo4863a(this, t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39253a.mo4862a(th);
        }

        /* renamed from: a */
        public void m4870a(long j) {
            long j2 = this.f39256d + j;
            if (j2 >= this.f39255c) {
                this.f39256d = 0L;
                get().mo287c(j2);
                return;
            }
            this.f39256d = j2;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        JoinSubscriptionBase joinSubscriptionBase;
        if (this.f39252d) {
            joinSubscriptionBase = new JoinSubscriptionDelayError(subscriber, this.f39250b.mo4608a(), this.f39251c);
        } else {
            joinSubscriptionBase = new JoinSubscription(subscriber, this.f39250b.mo4608a(), this.f39251c);
        }
        subscriber.mo289a((Subscription) joinSubscriptionBase);
        this.f39250b.mo4607a(joinSubscriptionBase.f39259b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39258a;

        /* renamed from: b */
        public final JoinInnerSubscriber<T>[] f39259b;

        /* renamed from: e */
        public volatile boolean f39262e;

        /* renamed from: c */
        public final AtomicThrowable f39260c = new AtomicThrowable();

        /* renamed from: d */
        public final AtomicLong f39261d = new AtomicLong();

        /* renamed from: f */
        public final AtomicInteger f39263f = new AtomicInteger();

        public JoinSubscriptionBase(Subscriber<? super T> subscriber, int i, int i2) {
            this.f39258a = subscriber;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = new JoinInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                joinInnerSubscriberArr[i3] = new JoinInnerSubscriber<>(this, i2);
            }
            this.f39259b = joinInnerSubscriberArr;
            this.f39263f.lazySet(i);
        }

        /* renamed from: a */
        public abstract void mo4863a(JoinInnerSubscriber<T> joinInnerSubscriber, T t);

        /* renamed from: a */
        public abstract void mo4862a(Throwable th);

        /* renamed from: b */
        public void m4865b() {
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.f39259b) {
                joinInnerSubscriber.m4869b();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f39261d, j);
                mo4861d();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39262e) {
                this.f39262e = true;
                m4865b();
                if (getAndIncrement() == 0) {
                    m4864c();
                }
            }
        }

        /* renamed from: d */
        public abstract void mo4861d();

        /* renamed from: e */
        public abstract void mo4860e();

        /* renamed from: c */
        public void m4864c() {
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.f39259b) {
                joinInnerSubscriber.f39257e = null;
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
        public JoinSubscription(Subscriber<? super T> subscriber, int i, int i2) {
            super(subscriber, i, i2);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: a */
        public void mo4863a(JoinInnerSubscriber<T> joinInnerSubscriber, T t) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.f39261d.get() != 0) {
                    this.f39258a.mo291a((Subscriber<? super T>) t);
                    if (this.f39261d.get() != Long.MAX_VALUE) {
                        this.f39261d.decrementAndGet();
                    }
                    joinInnerSubscriber.m4870a(1L);
                } else if (!joinInnerSubscriber.m4868d().offer(t)) {
                    m4865b();
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    if (this.f39260c.compareAndSet(null, missingBackpressureException)) {
                        this.f39258a.mo290a((Throwable) missingBackpressureException);
                        return;
                    } else {
                        RxJavaPlugins.m4582b(missingBackpressureException);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!joinInnerSubscriber.m4868d().offer(t)) {
                m4865b();
                mo4862a(new MissingBackpressureException("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            m4866f();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: d */
        public void mo4861d() {
            if (getAndIncrement() == 0) {
                m4866f();
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: e */
        public void mo4860e() {
            this.f39263f.decrementAndGet();
            mo4861d();
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
            if (r13 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
            if (r11 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0063, code lost:
            r3.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
            if (r11 == false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
            r10 = r14;
         */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4866f() {
            /*
                Method dump skipped, instructions count: 216
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscription.m4866f():void");
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: a */
        public void mo4862a(Throwable th) {
            if (this.f39260c.compareAndSet(null, th)) {
                m4865b();
                mo4861d();
            } else if (th != this.f39260c.get()) {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
        public JoinSubscriptionDelayError(Subscriber<? super T> subscriber, int i, int i2) {
            super(subscriber, i, i2);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: a */
        public void mo4863a(JoinInnerSubscriber<T> joinInnerSubscriber, T t) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                if (!joinInnerSubscriber.m4868d().offer(t) && joinInnerSubscriber.m4869b()) {
                    this.f39260c.m4696a(new MissingBackpressureException("Queue full?!"));
                    this.f39263f.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            } else {
                if (this.f39261d.get() != 0) {
                    this.f39258a.mo291a((Subscriber<? super T>) t);
                    if (this.f39261d.get() != Long.MAX_VALUE) {
                        this.f39261d.decrementAndGet();
                    }
                    joinInnerSubscriber.m4870a(1L);
                } else if (!joinInnerSubscriber.m4868d().offer(t)) {
                    joinInnerSubscriber.m4869b();
                    this.f39260c.m4696a(new MissingBackpressureException("Queue full?!"));
                    this.f39263f.decrementAndGet();
                    m4859f();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            m4859f();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: d */
        public void mo4861d() {
            if (getAndIncrement() == 0) {
                m4859f();
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: e */
        public void mo4860e() {
            this.f39263f.decrementAndGet();
            mo4861d();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
            if (r13 == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
            if (r11 == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
            if (r17.f39260c.get() == null) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
            r3.mo290a(r17.f39260c.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
            r3.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
            if (r11 == false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
            r10 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:?, code lost:
            return;
         */
        /* renamed from: f */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4859f() {
            /*
                Method dump skipped, instructions count: 221
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionDelayError.m4859f():void");
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        /* renamed from: a */
        public void mo4862a(Throwable th) {
            this.f39260c.m4696a(th);
            this.f39263f.decrementAndGet();
            mo4861d();
        }
    }
}
