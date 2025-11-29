package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSwitchMap<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f37021c;

    /* renamed from: d */
    public final int f37022d;

    /* renamed from: e */
    public final boolean f37023e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        if (!FlowableScalarXMap.m5305a(this.f35855b, subscriber, this.f37021c)) {
            this.f35855b.m5745a((FlowableSubscriber) new SwitchMapSubscriber(subscriber, this.f37021c, this.f37022d, this.f37023e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SwitchMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public static final SwitchMapInnerSubscriber<Object, Object> f37030a = new SwitchMapInnerSubscriber<>(null, -1, 1);

        /* renamed from: b */
        public final Subscriber<? super R> f37031b;

        /* renamed from: c */
        public final Function<? super T, ? extends Publisher<? extends R>> f37032c;

        /* renamed from: d */
        public final int f37033d;

        /* renamed from: e */
        public final boolean f37034e;

        /* renamed from: f */
        public volatile boolean f37035f;

        /* renamed from: h */
        public volatile boolean f37037h;

        /* renamed from: i */
        public Subscription f37038i;

        /* renamed from: l */
        public volatile long f37041l;

        /* renamed from: j */
        public final AtomicReference<SwitchMapInnerSubscriber<T, R>> f37039j = new AtomicReference<>();

        /* renamed from: k */
        public final AtomicLong f37040k = new AtomicLong();

        /* renamed from: g */
        public final AtomicThrowable f37036g = new AtomicThrowable();

        static {
            f37030a.m5291b();
        }

        public SwitchMapSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
            this.f37031b = subscriber;
            this.f37032c = function;
            this.f37033d = i;
            this.f37034e = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37038i, subscription)) {
                this.f37038i = subscription;
                this.f37031b.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5290b() {
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber;
            SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber2 = this.f37039j.get();
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber3 = f37030a;
            if (switchMapInnerSubscriber2 != switchMapInnerSubscriber3 && (switchMapInnerSubscriber = (SwitchMapInnerSubscriber) this.f37039j.getAndSet(switchMapInnerSubscriber3)) != f37030a && switchMapInnerSubscriber != null) {
                switchMapInnerSubscriber.m5291b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37035f) {
                this.f37035f = true;
                m5289d();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f37037h) {
                this.f37037h = true;
                this.f37038i.cancel();
                m5290b();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:111:0x000c, code lost:
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00e5, code lost:
            r14 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x011d, code lost:
            if (r12 == 0) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0121, code lost:
            if (r17.f37037h != false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x012a, code lost:
            if (r8 == Long.MAX_VALUE) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x012c, code lost:
            r17.f37040k.addAndGet(-r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0132, code lost:
            r6.get().mo287c(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
            if (r14 == false) goto L104;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5289d() {
            /*
                Method dump skipped, instructions count: 327
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableSwitchMap.SwitchMapSubscriber.m5289d():void");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber;
            if (!this.f37035f) {
                long j = this.f37041l + 1;
                this.f37041l = j;
                SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber2 = this.f37039j.get();
                if (switchMapInnerSubscriber2 != null) {
                    switchMapInnerSubscriber2.m5291b();
                }
                try {
                    Publisher<? extends R> apply = this.f37032c.apply(t);
                    ObjectHelper.m5573a(apply, "The publisher returned is null");
                    Publisher<? extends R> publisher = apply;
                    SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber3 = new SwitchMapInnerSubscriber<>(this, j, this.f37033d);
                    do {
                        switchMapInnerSubscriber = this.f37039j.get();
                        if (switchMapInnerSubscriber == f37030a) {
                            return;
                        }
                    } while (!this.f37039j.compareAndSet(switchMapInnerSubscriber, switchMapInnerSubscriber3));
                    publisher.mo292a(switchMapInnerSubscriber3);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37038i.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37040k, j);
                if (this.f37041l == 0) {
                    this.f37038i.mo287c(Long.MAX_VALUE);
                } else {
                    m5289d();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37035f || !this.f37036g.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f37034e) {
                m5290b();
            }
            this.f37035f = true;
            m5289d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SwitchMapInnerSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R> {

        /* renamed from: a */
        public final SwitchMapSubscriber<T, R> f37024a;

        /* renamed from: b */
        public final long f37025b;

        /* renamed from: c */
        public final int f37026c;

        /* renamed from: d */
        public volatile SimpleQueue<R> f37027d;

        /* renamed from: e */
        public volatile boolean f37028e;

        /* renamed from: f */
        public int f37029f;

        public SwitchMapInnerSubscriber(SwitchMapSubscriber<T, R> switchMapSubscriber, long j, int i) {
            this.f37024a = switchMapSubscriber;
            this.f37025b = j;
            this.f37026c = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f37029f = a;
                        this.f37027d = queueSubscription;
                        this.f37028e = true;
                        this.f37024a.m5289d();
                        return;
                    } else if (a == 2) {
                        this.f37029f = a;
                        this.f37027d = queueSubscription;
                        subscription.mo287c(this.f37026c);
                        return;
                    }
                }
                this.f37027d = new SpscArrayQueue(this.f37026c);
                subscription.mo287c(this.f37026c);
            }
        }

        /* renamed from: b */
        public void m5291b() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.f37024a;
            if (this.f37025b == switchMapSubscriber.f37041l) {
                this.f37028e = true;
                switchMapSubscriber.m5289d();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(R r) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.f37024a;
            if (this.f37025b != switchMapSubscriber.f37041l) {
                return;
            }
            if (this.f37029f != 0 || this.f37027d.offer(r)) {
                switchMapSubscriber.m5289d();
            } else {
                mo290a((Throwable) new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.f37024a;
            if (this.f37025b != switchMapSubscriber.f37041l || !switchMapSubscriber.f37036g.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!switchMapSubscriber.f37034e) {
                switchMapSubscriber.f37038i.cancel();
            }
            this.f37028e = true;
            switchMapSubscriber.m5289d();
        }
    }
}
