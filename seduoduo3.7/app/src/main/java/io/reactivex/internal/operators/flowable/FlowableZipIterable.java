package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableZipIterable<T, U, V> extends AbstractFlowableWithUpstream<T, V> {

    /* renamed from: c */
    public final Iterable<U> f37368c;

    /* renamed from: d */
    public final BiFunction<? super T, ? super U, ? extends V> f37369d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super V> subscriber) {
        try {
            Iterator<U> it = this.f37368c.iterator();
            ObjectHelper.m5573a(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (!it2.hasNext()) {
                    EmptySubscription.m4717a(subscriber);
                } else {
                    this.f35855b.m5745a((FlowableSubscriber) new ZipIterableSubscriber(subscriber, it2, this.f37369d));
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptySubscription.m4718a(th, subscriber);
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            EmptySubscription.m4718a(th2, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipIterableSubscriber<T, U, V> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super V> f37370a;

        /* renamed from: b */
        public final Iterator<U> f37371b;

        /* renamed from: c */
        public final BiFunction<? super T, ? super U, ? extends V> f37372c;

        /* renamed from: d */
        public Subscription f37373d;

        /* renamed from: e */
        public boolean f37374e;

        public ZipIterableSubscriber(Subscriber<? super V> subscriber, Iterator<U> it, BiFunction<? super T, ? super U, ? extends V> biFunction) {
            this.f37370a = subscriber;
            this.f37371b = it;
            this.f37372c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37373d, subscription)) {
                this.f37373d = subscription;
                this.f37370a.mo289a((Subscription) this);
            }
        }

        /* renamed from: b */
        public void m5238b(Throwable th) {
            Exceptions.m5628b(th);
            this.f37374e = true;
            this.f37373d.cancel();
            this.f37370a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37374e) {
                this.f37374e = true;
                this.f37370a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37373d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37374e) {
                try {
                    U next = this.f37371b.next();
                    ObjectHelper.m5573a(next, "The iterator returned a null value");
                    try {
                        V apply = this.f37372c.apply(t, next);
                        ObjectHelper.m5573a(apply, "The zipper function returned a null value");
                        this.f37370a.mo291a((Subscriber<? super V>) apply);
                        try {
                            if (!this.f37371b.hasNext()) {
                                this.f37374e = true;
                                this.f37373d.cancel();
                                this.f37370a.mo288c();
                            }
                        } catch (Throwable th) {
                            m5238b(th);
                        }
                    } catch (Throwable th2) {
                        m5238b(th2);
                    }
                } catch (Throwable th3) {
                    m5238b(th3);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37373d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37374e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37374e = true;
            this.f37370a.mo290a(th);
        }
    }
}
