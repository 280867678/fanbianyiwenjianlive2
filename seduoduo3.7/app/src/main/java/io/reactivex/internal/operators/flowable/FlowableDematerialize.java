package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableDematerialize<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super T, ? extends Notification<R>> f36213c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new DematerializeSubscriber(subscriber, this.f36213c));
    }

    /* loaded from: classes2.dex */
    static final class DematerializeSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f36214a;

        /* renamed from: b */
        public final Function<? super T, ? extends Notification<R>> f36215b;

        /* renamed from: c */
        public boolean f36216c;

        /* renamed from: d */
        public Subscription f36217d;

        public DematerializeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Notification<R>> function) {
            this.f36214a = subscriber;
            this.f36215b = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36217d, subscription)) {
                this.f36217d = subscription;
                this.f36214a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36216c) {
                this.f36216c = true;
                this.f36214a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36217d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36216c) {
                try {
                    Notification<R> apply = this.f36215b.apply(t);
                    ObjectHelper.m5573a(apply, "The selector returned a null Notification");
                    Notification<R> notification = apply;
                    if (notification.m5716e()) {
                        this.f36217d.cancel();
                        mo290a(notification.m5719b());
                    } else if (notification.m5717d()) {
                        this.f36217d.cancel();
                        mo288c();
                    } else {
                        this.f36214a.mo291a((Subscriber<? super R>) notification.m5718c());
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36217d.cancel();
                    mo290a(th);
                }
            } else if (t instanceof Notification) {
                Notification notification2 = (Notification) t;
                if (notification2.m5716e()) {
                    RxJavaPlugins.m4582b(notification2.m5719b());
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36217d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36216c) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36216c = true;
            this.f36214a.mo290a(th);
        }
    }
}
