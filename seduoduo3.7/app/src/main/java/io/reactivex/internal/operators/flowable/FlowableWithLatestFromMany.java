package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableWithLatestFromMany<T, R> extends AbstractFlowableWithUpstream<T, R> {
    @Nullable

    /* renamed from: c */
    public final Publisher<?>[] f37334c;
    @Nullable

    /* renamed from: d */
    public final Iterable<? extends Publisher<?>> f37335d;

    /* renamed from: e */
    public final Function<? super Object[], R> f37336e;

    /* loaded from: classes2.dex */
    final class SingletonArrayFunc implements Function<T, R> {
        public SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.functions.Function
        public R apply(T t) throws Exception {
            R apply = FlowableWithLatestFromMany.this.f37336e.apply(new Object[]{t});
            ObjectHelper.m5573a(apply, "The combiner returned a null value");
            return apply;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class WithLatestInnerSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* renamed from: a */
        public final WithLatestFromSubscriber<?, ?> f37345a;

        /* renamed from: b */
        public final int f37346b;

        /* renamed from: c */
        public boolean f37347c;

        public WithLatestInnerSubscriber(WithLatestFromSubscriber<?, ?> withLatestFromSubscriber, int i) {
            this.f37345a = withLatestFromSubscriber;
            this.f37346b = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37345a.m5245a(this.f37346b, this.f37347c);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            if (!this.f37347c) {
                this.f37347c = true;
            }
            this.f37345a.m5247a(this.f37346b, obj);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37345a.m5246a(this.f37346b, th);
        }

        /* renamed from: a */
        public void m5243a() {
            SubscriptionHelper.m4709a(this);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        int i;
        Publisher<?>[] publisherArr = this.f37334c;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                i = 0;
                for (Publisher<?> publisher : this.f37335d) {
                    if (i == publisherArr.length) {
                        publisherArr = (Publisher[]) Arrays.copyOf(publisherArr, (i >> 1) + i);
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
            new FlowableMap(this.f35855b, new SingletonArrayFunc()).mo4536b(subscriber);
            return;
        }
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(subscriber, this.f37336e, i);
        subscriber.mo289a((Subscription) withLatestFromSubscriber);
        withLatestFromSubscriber.m5244a(publisherArr, i);
        this.f35855b.m5745a((FlowableSubscriber) withLatestFromSubscriber);
    }

    /* loaded from: classes2.dex */
    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37337a;

        /* renamed from: b */
        public final Function<? super Object[], R> f37338b;

        /* renamed from: c */
        public final WithLatestInnerSubscriber[] f37339c;

        /* renamed from: d */
        public final AtomicReferenceArray<Object> f37340d;

        /* renamed from: e */
        public final AtomicReference<Subscription> f37341e;

        /* renamed from: f */
        public final AtomicLong f37342f;

        /* renamed from: g */
        public final AtomicThrowable f37343g;

        /* renamed from: h */
        public volatile boolean f37344h;

        public WithLatestFromSubscriber(Subscriber<? super R> subscriber, Function<? super Object[], R> function, int i) {
            this.f37337a = subscriber;
            this.f37338b = function;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = new WithLatestInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerSubscriberArr[i2] = new WithLatestInnerSubscriber(this, i2);
            }
            this.f37339c = withLatestInnerSubscriberArr;
            this.f37340d = new AtomicReferenceArray<>(i);
            this.f37341e = new AtomicReference<>();
            this.f37342f = new AtomicLong();
            this.f37343g = new AtomicThrowable();
        }

        /* renamed from: a */
        public void m5244a(Publisher<?>[] publisherArr, int i) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.f37339c;
            AtomicReference<Subscription> atomicReference = this.f37341e;
            for (int i2 = 0; i2 < i && atomicReference.get() != SubscriptionHelper.CANCELLED; i2++) {
                publisherArr[i2].mo292a(withLatestInnerSubscriberArr[i2]);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (this.f37344h) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f37340d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t;
            int i = 0;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return false;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                R apply = this.f37338b.apply(objArr);
                ObjectHelper.m5573a(apply, "The combiner returned a null value");
                HalfSerializer.m4669a(this.f37337a, apply, this, this.f37343g);
                return true;
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                cancel();
                mo290a(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37344h) {
                this.f37344h = true;
                m5248a(-1);
                HalfSerializer.m4667a(this.f37337a, this, this.f37343g);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f37341e);
            for (WithLatestInnerSubscriber withLatestInnerSubscriber : this.f37339c) {
                withLatestInnerSubscriber.m5243a();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f37341e, this.f37342f, subscription);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f37341e, this.f37342f, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t) && !this.f37344h) {
                this.f37341e.get().mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37344h) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37344h = true;
            m5248a(-1);
            HalfSerializer.m4668a((Subscriber<?>) this.f37337a, th, (AtomicInteger) this, this.f37343g);
        }

        /* renamed from: a */
        public void m5247a(int i, Object obj) {
            this.f37340d.set(i, obj);
        }

        /* renamed from: a */
        public void m5246a(int i, Throwable th) {
            this.f37344h = true;
            SubscriptionHelper.m4709a(this.f37341e);
            m5248a(i);
            HalfSerializer.m4668a((Subscriber<?>) this.f37337a, th, (AtomicInteger) this, this.f37343g);
        }

        /* renamed from: a */
        public void m5245a(int i, boolean z) {
            if (!z) {
                this.f37344h = true;
                SubscriptionHelper.m4709a(this.f37341e);
                m5248a(i);
                HalfSerializer.m4667a(this.f37337a, this, this.f37343g);
            }
        }

        /* renamed from: a */
        public void m5248a(int i) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.f37339c;
            for (int i2 = 0; i2 < withLatestInnerSubscriberArr.length; i2++) {
                if (i2 != i) {
                    withLatestInnerSubscriberArr[i2].m5243a();
                }
            }
        }
    }
}
