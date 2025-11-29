package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractFlowableWithUpstream<T, T> implements Consumer<T> {

    /* renamed from: c */
    public final Consumer<? super T> f36683c = this;

    public FlowableOnBackpressureDrop(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.functions.Consumer
    public void accept(T t) {
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new BackpressureDropSubscriber(subscriber, this.f36683c));
    }

    /* loaded from: classes2.dex */
    static final class BackpressureDropSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36684a;

        /* renamed from: b */
        public final Consumer<? super T> f36685b;

        /* renamed from: c */
        public Subscription f36686c;

        /* renamed from: d */
        public boolean f36687d;

        public BackpressureDropSubscriber(Subscriber<? super T> subscriber, Consumer<? super T> consumer) {
            this.f36684a = subscriber;
            this.f36685b = consumer;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36686c, subscription)) {
                this.f36686c = subscription;
                this.f36684a.mo289a((Subscription) this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36687d) {
                this.f36687d = true;
                this.f36684a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36686c.cancel();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this, j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36687d) {
                if (get() != 0) {
                    this.f36684a.mo291a((Subscriber<? super T>) t);
                    BackpressureHelper.m4690c(this, 1L);
                    return;
                }
                try {
                    this.f36685b.accept(t);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36687d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36687d = true;
            this.f36684a.mo290a(th);
        }
    }
}
