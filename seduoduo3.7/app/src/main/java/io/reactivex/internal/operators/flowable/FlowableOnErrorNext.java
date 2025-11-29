package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableOnErrorNext<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final Function<? super Throwable, ? extends Publisher<? extends T>> f36698c;

    /* renamed from: d */
    public final boolean f36699d;

    /* loaded from: classes2.dex */
    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* renamed from: i */
        public final Subscriber<? super T> f36700i;

        /* renamed from: j */
        public final Function<? super Throwable, ? extends Publisher<? extends T>> f36701j;

        /* renamed from: k */
        public final boolean f36702k;

        /* renamed from: l */
        public boolean f36703l;

        /* renamed from: m */
        public boolean f36704m;

        /* renamed from: n */
        public long f36705n;

        public OnErrorNextSubscriber(Subscriber<? super T> subscriber, Function<? super Throwable, ? extends Publisher<? extends T>> function, boolean z) {
            super(false);
            this.f36700i = subscriber;
            this.f36701j = function;
            this.f36702k = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            m4714b(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36704m) {
                this.f36704m = true;
                this.f36703l = true;
                this.f36700i.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36704m) {
                if (!this.f36703l) {
                    this.f36705n++;
                }
                this.f36700i.mo291a((Subscriber<? super T>) t);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (!this.f36703l) {
                this.f36703l = true;
                if (!this.f36702k || (th instanceof Exception)) {
                    try {
                        Publisher<? extends T> apply = this.f36701j.apply(th);
                        ObjectHelper.m5573a(apply, "The nextSupplier returned a null Publisher");
                        Publisher<? extends T> publisher = apply;
                        long j = this.f36705n;
                        if (j != 0) {
                            m4715b(j);
                        }
                        publisher.mo292a(this);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        this.f36700i.mo290a((Throwable) new CompositeException(th, th2));
                    }
                } else {
                    this.f36700i.mo290a(th);
                }
            } else if (this.f36704m) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f36700i.mo290a(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(subscriber, this.f36698c, this.f36699d);
        subscriber.mo289a((Subscription) onErrorNextSubscriber);
        this.f35855b.m5745a((FlowableSubscriber) onErrorNextSubscriber);
    }
}
