package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class FlowableConcatMapMaybe<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Flowable<T> f37723b;

    /* renamed from: c */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37724c;

    /* renamed from: d */
    public final ErrorMode f37725d;

    /* renamed from: e */
    public final int f37726e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37723b.m5745a((FlowableSubscriber) new ConcatMapMaybeSubscriber(subscriber, this.f37724c, this.f37726e, this.f37725d));
    }

    /* loaded from: classes2.dex */
    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37727a;

        /* renamed from: b */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37728b;

        /* renamed from: c */
        public final int f37729c;

        /* renamed from: d */
        public final AtomicLong f37730d = new AtomicLong();

        /* renamed from: e */
        public final AtomicThrowable f37731e = new AtomicThrowable();

        /* renamed from: f */
        public final ConcatMapMaybeObserver<R> f37732f = new ConcatMapMaybeObserver<>(this);

        /* renamed from: g */
        public final SimplePlainQueue<T> f37733g;

        /* renamed from: h */
        public final ErrorMode f37734h;

        /* renamed from: i */
        public Subscription f37735i;

        /* renamed from: j */
        public volatile boolean f37736j;

        /* renamed from: k */
        public volatile boolean f37737k;

        /* renamed from: l */
        public long f37738l;

        /* renamed from: m */
        public int f37739m;

        /* renamed from: n */
        public R f37740n;

        /* renamed from: o */
        public volatile int f37741o;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* renamed from: a */
            public final ConcatMapMaybeSubscriber<?, R> f37742a;

            public ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.f37742a = concatMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5616a(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                this.f37742a.m5188c((ConcatMapMaybeSubscriber<?, R>) r);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37742a.m5189b(th);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37742a.m5187d();
            }

            /* renamed from: a */
            public void m5186a() {
                DisposableHelper.m5617a(this);
            }
        }

        public ConcatMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.f37727a = subscriber;
            this.f37728b = function;
            this.f37729c = i;
            this.f37734h = errorMode;
            this.f37733g = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37735i, subscription)) {
                this.f37735i = subscription;
                this.f37727a.mo289a((Subscription) this);
                subscription.mo287c(this.f37729c);
            }
        }

        /* renamed from: b */
        public void m5189b(Throwable th) {
            if (this.f37731e.m4696a(th)) {
                if (this.f37734h != ErrorMode.END) {
                    this.f37735i.cancel();
                }
                this.f37741o = 0;
                m5190b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37736j = true;
            m5190b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37737k = true;
            this.f37735i.cancel();
            this.f37732f.m5186a();
            if (getAndIncrement() == 0) {
                this.f37733g.clear();
                this.f37740n = null;
            }
        }

        /* renamed from: d */
        public void m5187d() {
            this.f37741o = 0;
            m5190b();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f37730d, j);
            m5190b();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37733g.offer(t)) {
                this.f37735i.cancel();
                mo290a((Throwable) new MissingBackpressureException("queue full?!"));
                return;
            }
            m5190b();
        }

        /* renamed from: c */
        public void m5188c(R r) {
            this.f37740n = r;
            this.f37741o = 2;
            m5190b();
        }

        /* renamed from: b */
        public void m5190b() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f37727a;
                ErrorMode errorMode = this.f37734h;
                SimplePlainQueue<T> simplePlainQueue = this.f37733g;
                AtomicThrowable atomicThrowable = this.f37731e;
                AtomicLong atomicLong = this.f37730d;
                int i = this.f37729c;
                int i2 = i - (i >> 1);
                int i3 = 1;
                while (true) {
                    if (this.f37737k) {
                        simplePlainQueue.clear();
                        this.f37740n = null;
                    } else {
                        int i4 = this.f37741o;
                        if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i4 == 0))) {
                            if (i4 == 0) {
                                boolean z = this.f37736j;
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
                                    int i5 = this.f37739m + 1;
                                    if (i5 == i2) {
                                        this.f37739m = 0;
                                        this.f37735i.mo287c(i2);
                                    } else {
                                        this.f37739m = i5;
                                    }
                                    try {
                                        MaybeSource<? extends R> apply = this.f37728b.apply(poll);
                                        ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                                        MaybeSource<? extends R> maybeSource = apply;
                                        this.f37741o = 1;
                                        maybeSource.mo5723a(this.f37732f);
                                    } catch (Throwable th) {
                                        Exceptions.m5628b(th);
                                        this.f37735i.cancel();
                                        simplePlainQueue.clear();
                                        atomicThrowable.m4696a(th);
                                        subscriber.mo290a(atomicThrowable.m4695b());
                                        return;
                                    }
                                }
                            } else if (i4 == 2) {
                                long j = this.f37738l;
                                if (j != atomicLong.get()) {
                                    this.f37740n = null;
                                    subscriber.mo291a((Subscriber<? super R>) ((R) this.f37740n));
                                    this.f37738l = j + 1;
                                    this.f37741o = 0;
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
                this.f37740n = null;
                subscriber.mo290a(atomicThrowable.m4695b());
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37731e.m4696a(th)) {
                if (this.f37734h == ErrorMode.IMMEDIATE) {
                    this.f37732f.m5186a();
                }
                this.f37736j = true;
                m5190b();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
