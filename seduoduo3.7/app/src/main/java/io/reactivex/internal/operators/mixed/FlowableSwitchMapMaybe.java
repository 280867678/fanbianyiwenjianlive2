package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSwitchMapMaybe<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Flowable<T> f37775b;

    /* renamed from: c */
    public final Function<? super T, ? extends MaybeSource<? extends R>> f37776c;

    /* renamed from: d */
    public final boolean f37777d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37775b.m5745a((FlowableSubscriber) new SwitchMapMaybeSubscriber(subscriber, this.f37776c, this.f37777d));
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public static final SwitchMapMaybeObserver<Object> f37778a = new SwitchMapMaybeObserver<>(null);

        /* renamed from: b */
        public final Subscriber<? super R> f37779b;

        /* renamed from: c */
        public final Function<? super T, ? extends MaybeSource<? extends R>> f37780c;

        /* renamed from: d */
        public final boolean f37781d;

        /* renamed from: e */
        public final AtomicThrowable f37782e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicLong f37783f = new AtomicLong();

        /* renamed from: g */
        public final AtomicReference<SwitchMapMaybeObserver<R>> f37784g = new AtomicReference<>();

        /* renamed from: h */
        public Subscription f37785h;

        /* renamed from: i */
        public volatile boolean f37786i;

        /* renamed from: j */
        public volatile boolean f37787j;

        /* renamed from: k */
        public long f37788k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* renamed from: a */
            public final SwitchMapMaybeSubscriber<?, R> f37789a;

            /* renamed from: b */
            public volatile R f37790b;

            public SwitchMapMaybeObserver(SwitchMapMaybeSubscriber<?, R> switchMapMaybeSubscriber) {
                this.f37789a = switchMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4502a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4496c(R r) {
                this.f37790b = r;
                this.f37789a.m5174d();
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: a */
            public void mo4500a(Throwable th) {
                this.f37789a.m5176a(this, th);
            }

            /* renamed from: a */
            public void m5173a() {
                DisposableHelper.m5617a(this);
            }

            @Override // io.reactivex.MaybeObserver
            /* renamed from: c */
            public void mo4497c() {
                this.f37789a.m5177a((SwitchMapMaybeObserver) this);
            }
        }

        public SwitchMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.f37779b = subscriber;
            this.f37780c = function;
            this.f37781d = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37785h, subscription)) {
                this.f37785h = subscription;
                this.f37779b.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5175b() {
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = (SwitchMapMaybeObserver) this.f37784g.getAndSet(f37778a);
            if (switchMapMaybeObserver != null && switchMapMaybeObserver != f37778a) {
                switchMapMaybeObserver.m5173a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37786i = true;
            m5174d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37787j = true;
            this.f37785h.cancel();
            m5175b();
        }

        /* renamed from: d */
        public void m5174d() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f37779b;
                AtomicThrowable atomicThrowable = this.f37782e;
                AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.f37784g;
                AtomicLong atomicLong = this.f37783f;
                long j = this.f37788k;
                int i = 1;
                while (!this.f37787j) {
                    if (atomicThrowable.get() == null || this.f37781d) {
                        boolean z = this.f37786i;
                        SwitchMapMaybeObserver<R> switchMapMaybeObserver = atomicReference.get();
                        boolean z2 = switchMapMaybeObserver == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b != null) {
                                subscriber.mo290a(b);
                                return;
                            } else {
                                subscriber.mo288c();
                                return;
                            }
                        } else if (z2 || switchMapMaybeObserver.f37790b == null || j == atomicLong.get()) {
                            this.f37788k = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            atomicReference.compareAndSet(switchMapMaybeObserver, null);
                            subscriber.mo291a((Subscriber<? super R>) ((R) switchMapMaybeObserver.f37790b));
                            j++;
                        }
                    } else {
                        subscriber.mo290a(atomicThrowable.m4695b());
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            BackpressureHelper.m4693a(this.f37783f, j);
            m5174d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            SwitchMapMaybeObserver<R> switchMapMaybeObserver;
            SwitchMapMaybeObserver<R> switchMapMaybeObserver2 = this.f37784g.get();
            if (switchMapMaybeObserver2 != null) {
                switchMapMaybeObserver2.m5173a();
            }
            try {
                MaybeSource<? extends R> apply = this.f37780c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = apply;
                SwitchMapMaybeObserver<R> switchMapMaybeObserver3 = new SwitchMapMaybeObserver<>(this);
                do {
                    switchMapMaybeObserver = this.f37784g.get();
                    if (switchMapMaybeObserver == f37778a) {
                        return;
                    }
                } while (!this.f37784g.compareAndSet(switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.mo5723a(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37785h.cancel();
                this.f37784g.getAndSet(f37778a);
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37782e.m4696a(th)) {
                if (!this.f37781d) {
                    m5175b();
                }
                this.f37786i = true;
                m5174d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5176a(SwitchMapMaybeObserver<R> switchMapMaybeObserver, Throwable th) {
            if (!this.f37784g.compareAndSet(switchMapMaybeObserver, null) || !this.f37782e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f37781d) {
                this.f37785h.cancel();
                m5175b();
            }
            m5174d();
        }

        /* renamed from: a */
        public void m5177a(SwitchMapMaybeObserver<R> switchMapMaybeObserver) {
            if (this.f37784g.compareAndSet(switchMapMaybeObserver, null)) {
                m5174d();
            }
        }
    }
}
