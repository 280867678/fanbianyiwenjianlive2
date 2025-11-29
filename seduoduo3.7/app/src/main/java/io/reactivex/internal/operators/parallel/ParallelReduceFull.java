package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelReduceFull<T> extends Flowable<T> {

    /* renamed from: b */
    public final ParallelFlowable<? extends T> f39307b;

    /* renamed from: c */
    public final BiFunction<T, T, T> f39308c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* renamed from: a */
        public final ParallelReduceFullMainSubscriber<T> f39309a;

        /* renamed from: b */
        public final BiFunction<T, T, T> f39310b;

        /* renamed from: c */
        public T f39311c;

        /* renamed from: d */
        public boolean f39312d;

        public ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> parallelReduceFullMainSubscriber, BiFunction<T, T, T> biFunction) {
            this.f39309a = parallelReduceFullMainSubscriber;
            this.f39310b = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        /* renamed from: b */
        public void m4856b() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39312d) {
                this.f39312d = true;
                this.f39309a.m4853f(this.f39311c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f39312d) {
                T t2 = this.f39311c;
                if (t2 == null) {
                    this.f39311c = t;
                    return;
                }
                try {
                    T apply = this.f39310b.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The reducer returned a null value");
                    this.f39311c = apply;
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    get().cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39312d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39312d = true;
            this.f39309a.m4855b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {

        /* renamed from: c */
        public final ParallelReduceFullInnerSubscriber<T>[] f39313c;

        /* renamed from: d */
        public final BiFunction<T, T, T> f39314d;

        /* renamed from: e */
        public final AtomicReference<SlotPair<T>> f39315e = new AtomicReference<>();

        /* renamed from: f */
        public final AtomicInteger f39316f = new AtomicInteger();

        /* renamed from: g */
        public final AtomicReference<Throwable> f39317g = new AtomicReference<>();

        public ParallelReduceFullMainSubscriber(Subscriber<? super T> subscriber, int i, BiFunction<T, T, T> biFunction) {
            super(subscriber);
            ParallelReduceFullInnerSubscriber<T>[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                parallelReduceFullInnerSubscriberArr[i2] = new ParallelReduceFullInnerSubscriber<>(this, biFunction);
            }
            this.f39313c = parallelReduceFullInnerSubscriberArr;
            this.f39314d = biFunction;
            this.f39316f.lazySet(i);
        }

        /* renamed from: b */
        public void m4855b(Throwable th) {
            if (this.f39317g.compareAndSet(null, th)) {
                cancel();
                this.f39788a.mo290a(th);
            } else if (th != this.f39317g.get()) {
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            for (ParallelReduceFullInnerSubscriber<T> parallelReduceFullInnerSubscriber : this.f39313c) {
                parallelReduceFullInnerSubscriber.m4856b();
            }
        }

        /* renamed from: e */
        public SlotPair<T> m4854e(T t) {
            SlotPair<T> slotPair;
            int c;
            while (true) {
                slotPair = this.f39315e.get();
                if (slotPair == null) {
                    slotPair = new SlotPair<>();
                    if (!this.f39315e.compareAndSet(null, slotPair)) {
                        continue;
                    }
                }
                c = slotPair.m4851c();
                if (c >= 0) {
                    break;
                }
                this.f39315e.compareAndSet(slotPair, null);
            }
            if (c == 0) {
                slotPair.f39318a = t;
            } else {
                slotPair.f39319b = t;
            }
            if (!slotPair.m4852b()) {
                return null;
            }
            this.f39315e.compareAndSet(slotPair, null);
            return slotPair;
        }

        /* renamed from: f */
        public void m4853f(T t) {
            if (t != null) {
                while (true) {
                    SlotPair<T> e = m4854e(t);
                    if (e == null) {
                        break;
                    }
                    try {
                        t = this.f39314d.apply(e.f39318a, e.f39319b);
                        ObjectHelper.m5573a((Object) t, "The reducer returned a null value");
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        m4855b(th);
                        return;
                    }
                }
            }
            if (this.f39316f.decrementAndGet() == 0) {
                SlotPair<T> slotPair = this.f39315e.get();
                this.f39315e.lazySet(null);
                if (slotPair != null) {
                    m4720d(slotPair.f39318a);
                } else {
                    this.f39788a.mo288c();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SlotPair<T> extends AtomicInteger {

        /* renamed from: a */
        public T f39318a;

        /* renamed from: b */
        public T f39319b;

        /* renamed from: c */
        public final AtomicInteger f39320c = new AtomicInteger();

        /* renamed from: b */
        public boolean m4852b() {
            return this.f39320c.incrementAndGet() == 2;
        }

        /* renamed from: c */
        public int m4851c() {
            int i;
            do {
                i = get();
                if (i >= 2) {
                    return -1;
                }
            } while (!compareAndSet(i, i + 1));
            return i;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(subscriber, this.f39307b.mo4608a(), this.f39308c);
        subscriber.mo289a((Subscription) parallelReduceFullMainSubscriber);
        this.f39307b.mo4607a(parallelReduceFullMainSubscriber.f39313c);
    }
}
