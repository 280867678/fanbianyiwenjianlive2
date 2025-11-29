package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTakeWhile<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Predicate<? super T> f37088c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new TakeWhileSubscriber(subscriber, this.f37088c));
    }

    /* loaded from: classes2.dex */
    static final class TakeWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37089a;

        /* renamed from: b */
        public final Predicate<? super T> f37090b;

        /* renamed from: c */
        public Subscription f37091c;

        /* renamed from: d */
        public boolean f37092d;

        public TakeWhileSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            this.f37089a = subscriber;
            this.f37090b = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37091c, subscription)) {
                this.f37091c = subscription;
                this.f37089a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37092d) {
                this.f37092d = true;
                this.f37089a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37091c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37092d) {
                try {
                    if (!this.f37090b.test(t)) {
                        this.f37092d = true;
                        this.f37091c.cancel();
                        this.f37089a.mo288c();
                        return;
                    }
                    this.f37089a.mo291a((Subscriber<? super T>) t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37091c.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37091c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f37092d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f37092d = true;
            this.f37089a.mo290a(th);
        }
    }
}
