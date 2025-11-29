package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableSingle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final T f36952c;

    /* renamed from: d */
    public final boolean f36953d;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SingleElementSubscriber(subscriber, this.f36952c, this.f36953d));
    }

    /* loaded from: classes2.dex */
    static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {

        /* renamed from: c */
        public final T f36954c;

        /* renamed from: d */
        public final boolean f36955d;

        /* renamed from: e */
        public Subscription f36956e;

        /* renamed from: f */
        public boolean f36957f;

        public SingleElementSubscriber(Subscriber<? super T> subscriber, T t, boolean z) {
            super(subscriber);
            this.f36954c = t;
            this.f36955d = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36956e, subscription)) {
                this.f36956e = subscription;
                this.f39788a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36957f) {
                this.f36957f = true;
                T t = this.f39789b;
                this.f39789b = null;
                if (t == null) {
                    t = this.f36954c;
                }
                if (t != null) {
                    m4720d(t);
                } else if (this.f36955d) {
                    this.f39788a.mo290a((Throwable) new NoSuchElementException());
                } else {
                    this.f39788a.mo288c();
                }
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f36956e.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36957f) {
                if (this.f39789b != null) {
                    this.f36957f = true;
                    this.f36956e.cancel();
                    this.f39788a.mo290a((Throwable) new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f39789b = t;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36957f) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36957f = true;
            this.f39788a.mo290a(th);
        }
    }
}
