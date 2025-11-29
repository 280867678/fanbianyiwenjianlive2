package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableScan<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final BiFunction<T, T, T> f36903c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new ScanSubscriber(subscriber, this.f36903c));
    }

    /* loaded from: classes2.dex */
    static final class ScanSubscriber<T> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36904a;

        /* renamed from: b */
        public final BiFunction<T, T, T> f36905b;

        /* renamed from: c */
        public Subscription f36906c;

        /* renamed from: d */
        public T f36907d;

        /* renamed from: e */
        public boolean f36908e;

        public ScanSubscriber(Subscriber<? super T> subscriber, BiFunction<T, T, T> biFunction) {
            this.f36904a = subscriber;
            this.f36905b = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36906c, subscription)) {
                this.f36906c = subscription;
                this.f36904a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36908e) {
                this.f36908e = true;
                this.f36904a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36906c.cancel();
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36908e) {
                Subscriber<? super T> subscriber = this.f36904a;
                T t2 = this.f36907d;
                if (t2 == null) {
                    this.f36907d = t;
                    subscriber.mo291a((Subscriber<? super T>) t);
                    return;
                }
                try {
                    T apply = this.f36905b.apply(t2, t);
                    ObjectHelper.m5573a((Object) apply, "The value returned by the accumulator is null");
                    this.f36907d = apply;
                    subscriber.mo291a((Subscriber<? super T>) apply);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f36906c.cancel();
                    mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36906c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36908e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36908e = true;
            this.f36904a.mo290a(th);
        }
    }
}
