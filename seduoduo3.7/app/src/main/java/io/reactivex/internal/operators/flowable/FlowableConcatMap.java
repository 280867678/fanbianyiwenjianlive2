package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatMap<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f36082c;

    /* renamed from: d */
    public final int f36083d;

    /* renamed from: e */
    public final ErrorMode f36084e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C51591 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f36085a = new int[ErrorMode.values().length];

        static {
            try {
                f36085a[ErrorMode.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36085a[ErrorMode.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {

        /* renamed from: m */
        public final Subscriber<? super R> f36098m;

        /* renamed from: n */
        public final boolean f36099n;

        public ConcatMapDelayed(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
            super(function, i);
            this.f36098m = subscriber;
            this.f36099n = z;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36095j.m4696a(th)) {
                this.f36093h = true;
                mo5493d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* renamed from: b */
        public void mo5490b(Throwable th) {
            if (this.f36095j.m4696a(th)) {
                if (!this.f36099n) {
                    this.f36090e.cancel();
                    this.f36093h = true;
                }
                this.f36096k = false;
                mo5493d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* renamed from: c */
        public void mo5489c(R r) {
            this.f36098m.mo291a((Subscriber<? super R>) r);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36094i) {
                this.f36094i = true;
                this.f36086a.cancel();
                this.f36090e.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* renamed from: d */
        public void mo5493d() {
            if (getAndIncrement() == 0) {
                while (!this.f36094i) {
                    if (!this.f36096k) {
                        boolean z = this.f36093h;
                        if (!z || this.f36099n || this.f36095j.get() == null) {
                            try {
                                T poll = this.f36092g.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    Throwable b = this.f36095j.m4695b();
                                    if (b != null) {
                                        this.f36098m.mo290a(b);
                                        return;
                                    } else {
                                        this.f36098m.mo288c();
                                        return;
                                    }
                                } else if (!z2) {
                                    try {
                                        Publisher<? extends R> apply = this.f36087b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                                        Publisher<? extends R> publisher = apply;
                                        if (this.f36097l != 1) {
                                            int i = this.f36091f + 1;
                                            if (i == this.f36089d) {
                                                this.f36091f = 0;
                                                this.f36090e.mo287c(i);
                                            } else {
                                                this.f36091f = i;
                                            }
                                        }
                                        if (publisher instanceof Callable) {
                                            try {
                                                Object call = ((Callable) publisher).call();
                                                if (call == null) {
                                                    continue;
                                                } else if (this.f36086a.m4711f()) {
                                                    this.f36098m.mo291a((Subscriber<? super R>) call);
                                                } else {
                                                    this.f36096k = true;
                                                    ConcatMapInner<R> concatMapInner = this.f36086a;
                                                    concatMapInner.m4714b(new WeakScalarSubscription(call, concatMapInner));
                                                }
                                            } catch (Throwable th) {
                                                Exceptions.m5628b(th);
                                                this.f36090e.cancel();
                                                this.f36095j.m4696a(th);
                                                this.f36098m.mo290a(this.f36095j.m4695b());
                                                return;
                                            }
                                        } else {
                                            this.f36096k = true;
                                            publisher.mo292a(this.f36086a);
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m5628b(th2);
                                        this.f36090e.cancel();
                                        this.f36095j.m4696a(th2);
                                        this.f36098m.mo290a(this.f36095j.m4695b());
                                        return;
                                    }
                                }
                            } catch (Throwable th3) {
                                Exceptions.m5628b(th3);
                                this.f36090e.cancel();
                                this.f36095j.m4696a(th3);
                                this.f36098m.mo290a(this.f36095j.m4695b());
                                return;
                            }
                        } else {
                            this.f36098m.mo290a(this.f36095j.m4695b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* renamed from: e */
        public void mo5492e() {
            this.f36098m.mo289a((Subscription) this);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36086a.mo287c(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ConcatMapInner<R> extends SubscriptionArbiter implements FlowableSubscriber<R> {

        /* renamed from: i */
        public final ConcatMapSupport<R> f36102i;

        /* renamed from: j */
        public long f36103j;

        public ConcatMapInner(ConcatMapSupport<R> concatMapSupport) {
            super(false);
            this.f36102i = concatMapSupport;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            m4714b(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            long j = this.f36103j;
            if (j != 0) {
                this.f36103j = 0L;
                m4715b(j);
            }
            this.f36102i.mo5491b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(R r) {
            this.f36103j++;
            this.f36102i.mo5489c(r);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            long j = this.f36103j;
            if (j != 0) {
                this.f36103j = 0L;
                m4715b(j);
            }
            this.f36102i.mo5490b(th);
        }
    }

    /* loaded from: classes2.dex */
    interface ConcatMapSupport<T> {
        /* renamed from: b */
        void mo5491b();

        /* renamed from: b */
        void mo5490b(Throwable th);

        /* renamed from: c */
        void mo5489c(T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WeakScalarSubscription<T> implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36104a;

        /* renamed from: b */
        public final T f36105b;

        /* renamed from: c */
        public boolean f36106c;

        public WeakScalarSubscription(T t, Subscriber<? super T> subscriber) {
            this.f36105b = t;
            this.f36104a = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (j > 0 && !this.f36106c) {
                this.f36106c = true;
                Subscriber<? super T> subscriber = this.f36104a;
                subscriber.mo291a((Subscriber<? super T>) ((T) this.f36105b));
                subscriber.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
        }
    }

    /* renamed from: a */
    public static <T, R> Subscriber<T> m5494a(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, ErrorMode errorMode) {
        int i2 = C51591.f36085a[errorMode.ordinal()];
        if (i2 == 1) {
            return new ConcatMapDelayed(subscriber, function, i, false);
        }
        if (i2 != 2) {
            return new ConcatMapImmediate(subscriber, function, i);
        }
        return new ConcatMapDelayed(subscriber, function, i, true);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        if (!FlowableScalarXMap.m5305a(this.f35855b, subscriber, this.f36082c)) {
            this.f35855b.mo292a(m5494a(subscriber, this.f36082c, this.f36083d, this.f36084e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {

        /* renamed from: m */
        public final Subscriber<? super R> f36100m;

        /* renamed from: n */
        public final AtomicInteger f36101n = new AtomicInteger();

        public ConcatMapImmediate(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            super(function, i);
            this.f36100m = subscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36095j.m4696a(th)) {
                this.f36086a.cancel();
                if (getAndIncrement() == 0) {
                    this.f36100m.mo290a(this.f36095j.m4695b());
                    return;
                }
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* renamed from: b */
        public void mo5490b(Throwable th) {
            if (this.f36095j.m4696a(th)) {
                this.f36090e.cancel();
                if (getAndIncrement() == 0) {
                    this.f36100m.mo290a(this.f36095j.m4695b());
                    return;
                }
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* renamed from: c */
        public void mo5489c(R r) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f36100m.mo291a((Subscriber<? super R>) r);
                if (!compareAndSet(1, 0)) {
                    this.f36100m.mo290a(this.f36095j.m4695b());
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36094i) {
                this.f36094i = true;
                this.f36086a.cancel();
                this.f36090e.cancel();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* renamed from: d */
        public void mo5493d() {
            if (this.f36101n.getAndIncrement() == 0) {
                while (!this.f36094i) {
                    if (!this.f36096k) {
                        boolean z = this.f36093h;
                        try {
                            T poll = this.f36092g.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.f36100m.mo288c();
                                return;
                            } else if (!z2) {
                                try {
                                    Publisher<? extends R> apply = this.f36087b.apply(poll);
                                    ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                                    Publisher<? extends R> publisher = apply;
                                    if (this.f36097l != 1) {
                                        int i = this.f36091f + 1;
                                        if (i == this.f36089d) {
                                            this.f36091f = 0;
                                            this.f36090e.mo287c(i);
                                        } else {
                                            this.f36091f = i;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            Object call = ((Callable) publisher).call();
                                            if (call == null) {
                                                continue;
                                            } else if (!this.f36086a.m4711f()) {
                                                this.f36096k = true;
                                                ConcatMapInner<R> concatMapInner = this.f36086a;
                                                concatMapInner.m4714b(new WeakScalarSubscription(call, concatMapInner));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.f36100m.mo291a((Subscriber<? super R>) call);
                                                if (!compareAndSet(1, 0)) {
                                                    this.f36100m.mo290a(this.f36095j.m4695b());
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            Exceptions.m5628b(th);
                                            this.f36090e.cancel();
                                            this.f36095j.m4696a(th);
                                            this.f36100m.mo290a(this.f36095j.m4695b());
                                            return;
                                        }
                                    } else {
                                        this.f36096k = true;
                                        publisher.mo292a(this.f36086a);
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.m5628b(th2);
                                    this.f36090e.cancel();
                                    this.f36095j.m4696a(th2);
                                    this.f36100m.mo290a(this.f36095j.m4695b());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.m5628b(th3);
                            this.f36090e.cancel();
                            this.f36095j.m4696a(th3);
                            this.f36100m.mo290a(this.f36095j.m4695b());
                            return;
                        }
                    }
                    if (this.f36101n.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* renamed from: e */
        public void mo5492e() {
            this.f36100m.mo289a((Subscription) this);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36086a.mo287c(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, ConcatMapSupport<R>, Subscription {

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<? extends R>> f36087b;

        /* renamed from: c */
        public final int f36088c;

        /* renamed from: d */
        public final int f36089d;

        /* renamed from: e */
        public Subscription f36090e;

        /* renamed from: f */
        public int f36091f;

        /* renamed from: g */
        public SimpleQueue<T> f36092g;

        /* renamed from: h */
        public volatile boolean f36093h;

        /* renamed from: i */
        public volatile boolean f36094i;

        /* renamed from: k */
        public volatile boolean f36096k;

        /* renamed from: l */
        public int f36097l;

        /* renamed from: a */
        public final ConcatMapInner<R> f36086a = new ConcatMapInner<>(this);

        /* renamed from: j */
        public final AtomicThrowable f36095j = new AtomicThrowable();

        public BaseConcatMapSubscriber(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            this.f36087b = function;
            this.f36088c = i;
            this.f36089d = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36090e, subscription)) {
                this.f36090e = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f36097l = a;
                        this.f36092g = queueSubscription;
                        this.f36093h = true;
                        mo5492e();
                        mo5493d();
                        return;
                    } else if (a == 2) {
                        this.f36097l = a;
                        this.f36092g = queueSubscription;
                        mo5492e();
                        subscription.mo287c(this.f36088c);
                        return;
                    }
                }
                this.f36092g = new SpscArrayQueue(this.f36088c);
                mo5492e();
                subscription.mo287c(this.f36088c);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* renamed from: b */
        public final void mo5491b() {
            this.f36096k = false;
            mo5493d();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public final void mo288c() {
            this.f36093h = true;
            mo5493d();
        }

        /* renamed from: d */
        public abstract void mo5493d();

        /* renamed from: e */
        public abstract void mo5492e();

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            if (this.f36097l == 2 || this.f36092g.offer(t)) {
                mo5493d();
                return;
            }
            this.f36090e.cancel();
            mo290a((Throwable) new IllegalStateException("Queue full?!"));
        }
    }
}
