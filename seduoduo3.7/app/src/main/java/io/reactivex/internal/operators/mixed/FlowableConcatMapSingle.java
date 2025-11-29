package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatMapSingle<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Flowable<T> f37743b;

    /* renamed from: c */
    public final Function<? super T, ? extends SingleSource<? extends R>> f37744c;

    /* renamed from: d */
    public final ErrorMode f37745d;

    /* renamed from: e */
    public final int f37746e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37743b.m5745a((FlowableSubscriber) new ConcatMapSingleSubscriber(subscriber, this.f37744c, this.f37746e, this.f37745d));
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37747a;

        /* renamed from: b */
        public final Function<? super T, ? extends SingleSource<? extends R>> f37748b;

        /* renamed from: c */
        public final int f37749c;

        /* renamed from: d */
        public final AtomicLong f37750d = new AtomicLong();

        /* renamed from: e */
        public final AtomicThrowable f37751e = new AtomicThrowable();

        /* renamed from: f */
        public final ConcatMapSingleObserver<R> f37752f = new ConcatMapSingleObserver<>(this);

        /* renamed from: g */
        public final SimplePlainQueue<T> f37753g;

        /* renamed from: h */
        public final ErrorMode f37754h;

        /* renamed from: i */
        public Subscription f37755i;

        /* renamed from: j */
        public volatile boolean f37756j;

        /* renamed from: k */
        public volatile boolean f37757k;

        /* renamed from: l */
        public long f37758l;

        /* renamed from: m */
        public int f37759m;

        /* renamed from: n */
        public R f37760n;

        /* renamed from: o */
        public volatile int f37761o;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* renamed from: a */
            public final ConcatMapSingleSubscriber<?, R> f37762a;

            public ConcatMapSingleObserver(ConcatMapSingleSubscriber<?, R> concatMapSingleSubscriber) {
                this.f37762a = concatMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                this.f37762a.m5183c((ConcatMapSingleSubscriber<?, R>) r);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f37762a.m5184b(th);
            }

            /* renamed from: a */
            public void m5182a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapSingleSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.f37747a = subscriber;
            this.f37748b = function;
            this.f37749c = i;
            this.f37754h = errorMode;
            this.f37753g = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37755i, subscription)) {
                this.f37755i = subscription;
                this.f37747a.mo289a((Subscription) this);
                subscription.mo287c(this.f37749c);
            }
        }

        /* renamed from: b */
        public void m5184b(Throwable th) {
            if (this.f37751e.m4696a(th)) {
                if (this.f37754h != ErrorMode.END) {
                    this.f37755i.cancel();
                }
                this.f37761o = 0;
                m5185b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37756j = true;
            m5185b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37757k = true;
            this.f37755i.cancel();
            this.f37752f.m5182a();
            if (getAndIncrement() == 0) {
                this.f37753g.clear();
                this.f37760n = null;
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f37750d, j);
            m5185b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37753g.offer(t)) {
                this.f37755i.cancel();
                mo290a((Throwable) new MissingBackpressureException("queue full?!"));
                return;
            }
            m5185b();
        }

        /* renamed from: c */
        public void m5183c(R r) {
            this.f37760n = r;
            this.f37761o = 2;
            m5185b();
        }

        /* renamed from: b */
        public void m5185b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f37747a;
                ErrorMode errorMode = this.f37754h;
                SimplePlainQueue<T> simplePlainQueue = this.f37753g;
                AtomicThrowable atomicThrowable = this.f37751e;
                AtomicLong atomicLong = this.f37750d;
                int i = this.f37749c;
                int i2 = i - (i >> 1);
                int i3 = 1;
                while (true) {
                    if (this.f37757k) {
                        simplePlainQueue.clear();
                        this.f37760n = null;
                    } else {
                        int i4 = this.f37761o;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i4 == 0))) {
                            if (i4 == 0) {
                                boolean z = this.f37756j;
                                T poll = simplePlainQueue.poll();
                                boolean z2 = poll == null;
                                if (z && z2) {
                                    Throwable b = atomicThrowable.m4695b();
                                    if (b == null) {
                                        subscriber.mo288c();
                                        return;
                                    } else {
                                        subscriber.mo290a(b);
                                        return;
                                    }
                                } else if (!z2) {
                                    int i5 = this.f37759m + 1;
                                    if (i5 == i2) {
                                        this.f37759m = 0;
                                        this.f37755i.mo287c(i2);
                                    } else {
                                        this.f37759m = i5;
                                    }
                                    try {
                                        SingleSource<? extends R> apply = this.f37748b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                                        SingleSource<? extends R> singleSource = apply;
                                        this.f37761o = 1;
                                        singleSource.mo5655a(this.f37752f);
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        this.f37755i.cancel();
                                        simplePlainQueue.clear();
                                        atomicThrowable.m4696a(th);
                                        subscriber.mo290a(atomicThrowable.m4695b());
                                        return;
                                    }
                                }
                            } else if (i4 == 2) {
                                long j = this.f37758l;
                                if (j != atomicLong.get()) {
                                    this.f37760n = null;
                                    subscriber.mo291a((Subscriber<? super R>) ((R) this.f37760n));
                                    this.f37758l = j + 1;
                                    this.f37761o = 0;
                                }
                            }
                        }
                    }
                    i3 = addAndGet(-i3);
                    if (i3 == 0) {
                        return;
                    }
                }
                simplePlainQueue.clear();
                this.f37760n = null;
                subscriber.mo290a(atomicThrowable.m4695b());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37751e.m4696a(th)) {
                if (this.f37754h == ErrorMode.IMMEDIATE) {
                    this.f37752f.m5182a();
                }
                this.f37756j = true;
                m5185b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
