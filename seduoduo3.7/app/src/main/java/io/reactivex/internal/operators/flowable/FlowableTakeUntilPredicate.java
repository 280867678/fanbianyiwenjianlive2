package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableTakeUntilPredicate<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Predicate<? super T> f37083c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new InnerSubscriber(subscriber, this.f37083c));
    }

    /* loaded from: classes2.dex */
    static final class InnerSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f37084a;

        /* renamed from: b */
        public final Predicate<? super T> f37085b;

        /* renamed from: c */
        public Subscription f37086c;

        /* renamed from: d */
        public boolean f37087d;

        public InnerSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            this.f37084a = subscriber;
            this.f37085b = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37086c, subscription)) {
                this.f37086c = subscription;
                this.f37084a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f37087d) {
                this.f37087d = true;
                this.f37084a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37086c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f37087d) {
                this.f37084a.mo291a((Subscriber<? super T>) t);
                try {
                    if (this.f37085b.test(t)) {
                        this.f37087d = true;
                        this.f37086c.cancel();
                        this.f37084a.mo288c();
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f37086c.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f37086c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f37087d) {
                this.f37087d = true;
                this.f37084a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }
    }
}
