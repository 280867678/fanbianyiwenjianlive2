package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableUsing<T, D> extends Flowable<T> {

    /* renamed from: b */
    public final Callable<? extends D> f37186b;

    /* renamed from: c */
    public final Function<? super D, ? extends Publisher<? extends T>> f37187c;

    /* renamed from: d */
    public final Consumer<? super D> f37188d;

    /* renamed from: e */
    public final boolean f37189e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        try {
            D call = this.f37186b.call();
            try {
                Publisher<? extends T> apply = this.f37187c.apply(call);
                ObjectHelper.m5573a(apply, "The sourceSupplier returned a null Publisher");
                apply.mo292a(new UsingSubscriber(subscriber, call, this.f37188d, this.f37189e));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                try {
                    this.f37188d.accept(call);
                    EmptySubscription.m4718a(th, subscriber);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    EmptySubscription.m4718a(new CompositeException(th, th2), subscriber);
                }
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            EmptySubscription.m4718a(th3, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class UsingSubscriber<T, D> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37190a;

        /* renamed from: b */
        public final D f37191b;

        /* renamed from: c */
        public final Consumer<? super D> f37192c;

        /* renamed from: d */
        public final boolean f37193d;

        /* renamed from: e */
        public Subscription f37194e;

        public UsingSubscriber(Subscriber<? super T> subscriber, D d, Consumer<? super D> consumer, boolean z) {
            this.f37190a = subscriber;
            this.f37191b = d;
            this.f37192c = consumer;
            this.f37193d = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37194e, subscription)) {
                this.f37194e = subscription;
                this.f37190a.mo289a((Subscription) this);
            }
        }

        /* renamed from: b */
        public void m5276b() {
            if (compareAndSet(false, true)) {
                try {
                    this.f37192c.accept((D) this.f37191b);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f37193d) {
                if (compareAndSet(false, true)) {
                    try {
                        this.f37192c.accept((D) this.f37191b);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f37190a.mo290a(th);
                        return;
                    }
                }
                this.f37194e.cancel();
                this.f37190a.mo288c();
                return;
            }
            this.f37190a.mo288c();
            this.f37194e.cancel();
            m5276b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            m5276b();
            this.f37194e.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f37190a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37193d) {
                Throwable th2 = null;
                if (compareAndSet(false, true)) {
                    try {
                        this.f37192c.accept((D) this.f37191b);
                    } catch (Throwable th3) {
                        th2 = th3;
                        Exceptions.m5628b(th2);
                    }
                }
                this.f37194e.cancel();
                if (th2 != null) {
                    this.f37190a.mo290a((Throwable) new CompositeException(th, th2));
                } else {
                    this.f37190a.mo290a(th);
                }
            } else {
                this.f37190a.mo290a(th);
                this.f37194e.cancel();
                m5276b();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37194e.mo287c(j);
        }
    }
}
