package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableAmb<T> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<? extends T>[] f35894b;

    /* renamed from: c */
    public final Iterable<? extends Publisher<? extends T>> f35895c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AmbInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final AmbCoordinator<T> f35899a;

        /* renamed from: b */
        public final int f35900b;

        /* renamed from: c */
        public final Subscriber<? super T> f35901c;

        /* renamed from: d */
        public boolean f35902d;

        /* renamed from: e */
        public final AtomicLong f35903e = new AtomicLong();

        public AmbInnerSubscriber(AmbCoordinator<T> ambCoordinator, int i, Subscriber<? super T> subscriber) {
            this.f35899a = ambCoordinator;
            this.f35900b = i;
            this.f35901c = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this, this.f35903e, subscription);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this, this.f35903e, j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f35902d) {
                this.f35901c.mo291a((Subscriber<? super T>) t);
            } else if (this.f35899a.m5525a(this.f35900b)) {
                this.f35902d = true;
                this.f35901c.mo291a((Subscriber<? super T>) t);
            } else {
                get().cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f35902d) {
                this.f35901c.mo288c();
            } else if (this.f35899a.m5525a(this.f35900b)) {
                this.f35902d = true;
                this.f35901c.mo288c();
            } else {
                get().cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f35902d) {
                this.f35901c.mo290a(th);
            } else if (this.f35899a.m5525a(this.f35900b)) {
                this.f35902d = true;
                this.f35901c.mo290a(th);
            } else {
                get().cancel();
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        int i;
        Publisher<? extends T>[] publisherArr = this.f35894b;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                i = 0;
                for (Publisher<? extends T> publisher : this.f35895c) {
                    if (publisher == null) {
                        EmptySubscription.m4718a(new NullPointerException("One of the sources is null"), subscriber);
                        return;
                    }
                    if (i == publisherArr.length) {
                        Publisher<? extends T>[] publisherArr2 = new Publisher[(i >> 2) + i];
                        System.arraycopy(publisherArr, 0, publisherArr2, 0, i);
                        publisherArr = publisherArr2;
                    }
                    i++;
                    publisherArr[i] = publisher;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptySubscription.m4718a(th, subscriber);
                return;
            }
        } else {
            i = publisherArr.length;
        }
        if (i == 0) {
            EmptySubscription.m4717a(subscriber);
        } else if (i == 1) {
            publisherArr[0].mo292a(subscriber);
        } else {
            new AmbCoordinator(subscriber, i).m5524a(publisherArr);
        }
    }

    /* loaded from: classes2.dex */
    static final class AmbCoordinator<T> implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f35896a;

        /* renamed from: b */
        public final AmbInnerSubscriber<T>[] f35897b;

        /* renamed from: c */
        public final AtomicInteger f35898c = new AtomicInteger();

        public AmbCoordinator(Subscriber<? super T> subscriber, int i) {
            this.f35896a = subscriber;
            this.f35897b = new AmbInnerSubscriber[i];
        }

        /* renamed from: a */
        public void m5524a(Publisher<? extends T>[] publisherArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f35897b;
            int length = ambInnerSubscriberArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(this, i2, this.f35896a);
                i = i2;
            }
            this.f35898c.lazySet(0);
            this.f35896a.mo289a((Subscription) this);
            for (int i3 = 0; i3 < length && this.f35898c.get() == 0; i3++) {
                publisherArr[i3].mo292a(ambInnerSubscriberArr[i3]);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                int i = this.f35898c.get();
                if (i > 0) {
                    this.f35897b[i - 1].mo287c(j);
                } else if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f35897b) {
                        ambInnerSubscriber.mo287c(j);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f35898c.get() != -1) {
                this.f35898c.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.f35897b) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        /* renamed from: a */
        public boolean m5525a(int i) {
            int i2 = 0;
            if (this.f35898c.get() != 0 || !this.f35898c.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.f35897b;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }
    }
}
