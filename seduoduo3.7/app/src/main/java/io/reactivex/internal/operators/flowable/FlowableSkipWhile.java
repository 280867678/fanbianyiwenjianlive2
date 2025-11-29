package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSkipWhile<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Predicate<? super T> f37001c;

    /* loaded from: classes2.dex */
    static final class SkipWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37002a;

        /* renamed from: b */
        public final Predicate<? super T> f37003b;

        /* renamed from: c */
        public Subscription f37004c;

        /* renamed from: d */
        public boolean f37005d;

        public SkipWhileSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            this.f37002a = subscriber;
            this.f37003b = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37004c, subscription)) {
                this.f37004c = subscription;
                this.f37002a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37002a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37004c.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37004c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f37005d) {
                this.f37002a.mo291a((Subscriber<? super T>) t);
                return;
            }
            try {
                if (this.f37003b.test(t)) {
                    this.f37004c.mo287c(1L);
                    return;
                }
                this.f37005d = true;
                this.f37002a.mo291a((Subscriber<? super T>) t);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37004c.cancel();
                this.f37002a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37002a.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SkipWhileSubscriber(subscriber, this.f37001c));
    }
}
