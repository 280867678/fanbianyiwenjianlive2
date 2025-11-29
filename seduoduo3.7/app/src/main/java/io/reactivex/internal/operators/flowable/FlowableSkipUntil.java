package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSkipUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Publisher<U> f36994c;

    /* loaded from: classes2.dex */
    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36995a;

        /* renamed from: b */
        public final AtomicReference<Subscription> f36996b = new AtomicReference<>();

        /* renamed from: c */
        public final AtomicLong f36997c = new AtomicLong();

        /* renamed from: d */
        public final SkipUntilMainSubscriber<T>.OtherSubscriber f36998d = new OtherSubscriber();

        /* renamed from: e */
        public final AtomicThrowable f36999e = new AtomicThrowable();

        /* renamed from: f */
        public volatile boolean f37000f;

        /* loaded from: classes2.dex */
        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            public OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo289a(Subscription subscription) {
                SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: c */
            public void mo288c() {
                SkipUntilMainSubscriber.this.f37000f = true;
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo291a(Object obj) {
                SkipUntilMainSubscriber.this.f37000f = true;
                get().cancel();
            }

            @Override // org.reactivestreams.Subscriber
            /* renamed from: a */
            public void mo290a(Throwable th) {
                SubscriptionHelper.m4709a(SkipUntilMainSubscriber.this.f36996b);
                SkipUntilMainSubscriber skipUntilMainSubscriber = SkipUntilMainSubscriber.this;
                HalfSerializer.m4668a((Subscriber<?>) skipUntilMainSubscriber.f36995a, th, (AtomicInteger) skipUntilMainSubscriber, skipUntilMainSubscriber.f36999e);
            }
        }

        public SkipUntilMainSubscriber(Subscriber<? super T> subscriber) {
            this.f36995a = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f36996b, this.f36997c, subscription);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        public boolean mo4858b(T t) {
            if (!this.f37000f) {
                return false;
            }
            HalfSerializer.m4669a(this.f36995a, t, this, this.f36999e);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            SubscriptionHelper.m4709a(this.f36998d);
            HalfSerializer.m4667a(this.f36995a, this, this.f36999e);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f36996b);
            SubscriptionHelper.m4709a(this.f36998d);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t)) {
                this.f36996b.get().mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f36996b, this.f36997c, j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SubscriptionHelper.m4709a(this.f36998d);
            HalfSerializer.m4668a((Subscriber<?>) this.f36995a, th, (AtomicInteger) this, this.f36999e);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(subscriber);
        subscriber.mo289a((Subscription) skipUntilMainSubscriber);
        this.f36994c.mo292a(skipUntilMainSubscriber.f36998d);
        this.f35855b.m5745a((FlowableSubscriber) skipUntilMainSubscriber);
    }
}
