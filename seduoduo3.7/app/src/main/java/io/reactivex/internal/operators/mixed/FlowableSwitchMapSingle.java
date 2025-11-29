package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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
public final class FlowableSwitchMapSingle<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Flowable<T> f37791b;

    /* renamed from: c */
    public final Function<? super T, ? extends SingleSource<? extends R>> f37792c;

    /* renamed from: d */
    public final boolean f37793d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37791b.m5745a((FlowableSubscriber) new SwitchMapSingleSubscriber(subscriber, this.f37792c, this.f37793d));
    }

    /* loaded from: classes2.dex */
    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public static final SwitchMapSingleObserver<Object> f37794a = new SwitchMapSingleObserver<>(null);

        /* renamed from: b */
        public final Subscriber<? super R> f37795b;

        /* renamed from: c */
        public final Function<? super T, ? extends SingleSource<? extends R>> f37796c;

        /* renamed from: d */
        public final boolean f37797d;

        /* renamed from: e */
        public final AtomicThrowable f37798e = new AtomicThrowable();

        /* renamed from: f */
        public final AtomicLong f37799f = new AtomicLong();

        /* renamed from: g */
        public final AtomicReference<SwitchMapSingleObserver<R>> f37800g = new AtomicReference<>();

        /* renamed from: h */
        public Subscription f37801h;

        /* renamed from: i */
        public volatile boolean f37802i;

        /* renamed from: j */
        public volatile boolean f37803j;

        /* renamed from: k */
        public long f37804k;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* renamed from: a */
            public final SwitchMapSingleSubscriber<?, R> f37805a;

            /* renamed from: b */
            public volatile R f37806b;

            public SwitchMapSingleObserver(SwitchMapSingleSubscriber<?, R> switchMapSingleSubscriber) {
                this.f37805a = switchMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4477a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: c */
            public void mo4472c(R r) {
                this.f37806b = r;
                this.f37805a.m5170d();
            }

            @Override // io.reactivex.SingleObserver
            /* renamed from: a */
            public void mo4475a(Throwable th) {
                this.f37805a.m5172a(this, th);
            }

            /* renamed from: a */
            public void m5169a() {
                DisposableHelper.m5617a(this);
            }
        }

        public SwitchMapSingleSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
            this.f37795b = subscriber;
            this.f37796c = function;
            this.f37797d = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37801h, subscription)) {
                this.f37801h = subscription;
                this.f37795b.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public void m5171b() {
            SwitchMapSingleObserver<Object> switchMapSingleObserver = (SwitchMapSingleObserver) this.f37800g.getAndSet(f37794a);
            if (switchMapSingleObserver != null && switchMapSingleObserver != f37794a) {
                switchMapSingleObserver.m5169a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37802i = true;
            m5170d();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37803j = true;
            this.f37801h.cancel();
            m5171b();
        }

        /* renamed from: d */
        public void m5170d() {
            if (getAndIncrement() == 0) {
                Subscriber<? super R> subscriber = this.f37795b;
                AtomicThrowable atomicThrowable = this.f37798e;
                AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.f37800g;
                AtomicLong atomicLong = this.f37799f;
                long j = this.f37804k;
                int i = 1;
                while (!this.f37803j) {
                    if (atomicThrowable.get() == null || this.f37797d) {
                        boolean z = this.f37802i;
                        SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                        boolean z2 = switchMapSingleObserver == null;
                        if (z && z2) {
                            Throwable b = atomicThrowable.m4695b();
                            if (b != null) {
                                subscriber.mo290a(b);
                                return;
                            } else {
                                subscriber.mo288c();
                                return;
                            }
                        } else if (z2 || switchMapSingleObserver.f37806b == null || j == atomicLong.get()) {
                            this.f37804k = j;
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            atomicReference.compareAndSet(switchMapSingleObserver, null);
                            subscriber.mo291a((Subscriber<? super R>) ((R) switchMapSingleObserver.f37806b));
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
            BackpressureHelper.m4693a(this.f37799f, j);
            m5170d();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.f37800g.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.m5169a();
            }
            try {
                SingleSource<? extends R> apply = this.f37796c.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null SingleSource");
                SingleSource<? extends R> singleSource = apply;
                SwitchMapSingleObserver<R> switchMapSingleObserver3 = new SwitchMapSingleObserver<>(this);
                do {
                    switchMapSingleObserver = this.f37800g.get();
                    if (switchMapSingleObserver == f37794a) {
                        return;
                    }
                } while (!this.f37800g.compareAndSet(switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.mo5655a(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37801h.cancel();
                this.f37800g.getAndSet(f37794a);
                mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37798e.m4696a(th)) {
                if (!this.f37797d) {
                    m5171b();
                }
                this.f37802i = true;
                m5170d();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5172a(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th) {
            if (!this.f37800g.compareAndSet(switchMapSingleObserver, null) || !this.f37798e.m4696a(th)) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            if (!this.f37797d) {
                this.f37801h.cancel();
                m5171b();
            }
            m5170d();
        }
    }
}
