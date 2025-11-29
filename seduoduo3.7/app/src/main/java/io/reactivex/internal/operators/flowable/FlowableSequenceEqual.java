package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSequenceEqual<T> extends Flowable<Boolean> {

    /* renamed from: b */
    public final Publisher<? extends T> f36923b;

    /* renamed from: c */
    public final Publisher<? extends T> f36924c;

    /* renamed from: d */
    public final BiPredicate<? super T, ? super T> f36925d;

    /* renamed from: e */
    public final int f36926e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface EqualCoordinatorHelper {
        /* renamed from: b */
        void mo5297b();

        /* renamed from: b */
        void mo5296b(Throwable th);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Boolean> subscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(subscriber, this.f36926e, this.f36925d);
        subscriber.mo289a((Subscription) equalCoordinator);
        equalCoordinator.m5303a(this.f36923b, this.f36924c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final EqualCoordinatorHelper f36934a;

        /* renamed from: b */
        public final int f36935b;

        /* renamed from: c */
        public final int f36936c;

        /* renamed from: d */
        public long f36937d;

        /* renamed from: e */
        public volatile SimpleQueue<T> f36938e;

        /* renamed from: f */
        public volatile boolean f36939f;

        /* renamed from: g */
        public int f36940g;

        public EqualSubscriber(EqualCoordinatorHelper equalCoordinatorHelper, int i) {
            this.f36934a = equalCoordinatorHelper;
            this.f36936c = i - (i >> 2);
            this.f36935b = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(3);
                    if (a == 1) {
                        this.f36940g = a;
                        this.f36938e = queueSubscription;
                        this.f36939f = true;
                        this.f36934a.mo5297b();
                        return;
                    } else if (a == 2) {
                        this.f36940g = a;
                        this.f36938e = queueSubscription;
                        subscription.mo287c(this.f36935b);
                        return;
                    }
                }
                this.f36938e = new SpscArrayQueue(this.f36935b);
                subscription.mo287c(this.f36935b);
            }
        }

        /* renamed from: b */
        public void m5301b() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36939f = true;
            this.f36934a.mo5297b();
        }

        /* renamed from: d */
        public void m5300d() {
            SimpleQueue<T> simpleQueue = this.f36938e;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
        }

        /* renamed from: e */
        public void m5299e() {
            if (this.f36940g != 1) {
                long j = this.f36937d + 1;
                if (j >= this.f36936c) {
                    this.f36937d = 0L;
                    get().mo287c(j);
                    return;
                }
                this.f36937d = j;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f36940g != 0 || this.f36938e.offer(t)) {
                this.f36934a.mo5297b();
            } else {
                mo290a((Throwable) new MissingBackpressureException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36934a.mo5296b(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements EqualCoordinatorHelper {

        /* renamed from: c */
        public final BiPredicate<? super T, ? super T> f36927c;

        /* renamed from: d */
        public final EqualSubscriber<T> f36928d;

        /* renamed from: e */
        public final EqualSubscriber<T> f36929e;

        /* renamed from: h */
        public T f36932h;

        /* renamed from: i */
        public T f36933i;

        /* renamed from: g */
        public final AtomicInteger f36931g = new AtomicInteger();

        /* renamed from: f */
        public final AtomicThrowable f36930f = new AtomicThrowable();

        public EqualCoordinator(Subscriber<? super Boolean> subscriber, int i, BiPredicate<? super T, ? super T> biPredicate) {
            super(subscriber);
            this.f36927c = biPredicate;
            this.f36928d = new EqualSubscriber<>(this, i);
            this.f36929e = new EqualSubscriber<>(this, i);
        }

        /* renamed from: a */
        public void m5303a(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
            publisher.mo292a(this.f36928d);
            publisher2.mo292a(this.f36929e);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* renamed from: b */
        public void mo5297b() {
            if (this.f36931g.getAndIncrement() == 0) {
                int i = 1;
                do {
                    SimpleQueue<T> simpleQueue = this.f36928d.f36938e;
                    SimpleQueue<T> simpleQueue2 = this.f36929e.f36938e;
                    if (simpleQueue != null && simpleQueue2 != null) {
                        while (!m4721d()) {
                            if (this.f36930f.get() != null) {
                                m5302f();
                                this.f39788a.mo290a(this.f36930f.m4695b());
                                return;
                            }
                            boolean z = this.f36928d.f36939f;
                            T t = this.f36932h;
                            if (t == null) {
                                try {
                                    t = simpleQueue.poll();
                                    this.f36932h = t;
                                } catch (Throwable th) {
                                    Exceptions.m5628b(th);
                                    m5302f();
                                    this.f36930f.m4696a(th);
                                    this.f39788a.mo290a(this.f36930f.m4695b());
                                    return;
                                }
                            }
                            boolean z2 = t == null;
                            boolean z3 = this.f36929e.f36939f;
                            T t2 = this.f36933i;
                            if (t2 == null) {
                                try {
                                    t2 = simpleQueue2.poll();
                                    this.f36933i = t2;
                                } catch (Throwable th2) {
                                    Exceptions.m5628b(th2);
                                    m5302f();
                                    this.f36930f.m4696a(th2);
                                    this.f39788a.mo290a(this.f36930f.m4695b());
                                    return;
                                }
                            }
                            boolean z4 = t2 == null;
                            if (z && z3 && z2 && z4) {
                                m4720d(true);
                                return;
                            } else if (z && z3 && z2 != z4) {
                                m5302f();
                                m4720d(false);
                                return;
                            } else if (!z2 && !z4) {
                                try {
                                    if (!this.f36927c.test(t, t2)) {
                                        m5302f();
                                        m4720d(false);
                                        return;
                                    }
                                    this.f36932h = null;
                                    this.f36933i = null;
                                    this.f36928d.m5299e();
                                    this.f36929e.m5299e();
                                } catch (Throwable th3) {
                                    Exceptions.m5628b(th3);
                                    m5302f();
                                    this.f36930f.m4696a(th3);
                                    this.f39788a.mo290a(this.f36930f.m4695b());
                                    return;
                                }
                            }
                        }
                        this.f36928d.m5300d();
                        this.f36929e.m5300d();
                        return;
                    } else if (m4721d()) {
                        this.f36928d.m5300d();
                        this.f36929e.m5300d();
                        return;
                    } else if (this.f36930f.get() != null) {
                        m5302f();
                        this.f39788a.mo290a(this.f36930f.m4695b());
                        return;
                    }
                    i = this.f36931g.addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f36928d.m5301b();
            this.f36929e.m5301b();
            if (this.f36931g.getAndIncrement() == 0) {
                this.f36928d.m5300d();
                this.f36929e.m5300d();
            }
        }

        /* renamed from: f */
        public void m5302f() {
            this.f36928d.m5301b();
            this.f36928d.m5300d();
            this.f36929e.m5301b();
            this.f36929e.m5300d();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* renamed from: b */
        public void mo5296b(Throwable th) {
            if (this.f36930f.m4696a(th)) {
                mo5297b();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }
}
