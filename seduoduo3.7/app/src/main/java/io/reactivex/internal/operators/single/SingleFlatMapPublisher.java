package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SingleFlatMapPublisher<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final SingleSource<T> f39486b;

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f39487c;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f39486b.mo5655a(new SingleFlatMapPublisherObserver(subscriber, this.f39487c));
    }

    /* loaded from: classes2.dex */
    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements SingleObserver<S>, FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39488a;

        /* renamed from: b */
        public final Function<? super S, ? extends Publisher<? extends T>> f39489b;

        /* renamed from: c */
        public final AtomicReference<Subscription> f39490c = new AtomicReference<>();

        /* renamed from: d */
        public Disposable f39491d;

        public SingleFlatMapPublisherObserver(Subscriber<? super T> subscriber, Function<? super S, ? extends Publisher<? extends T>> function) {
            this.f39488a = subscriber;
            this.f39489b = function;
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            this.f39491d = disposable;
            this.f39488a.mo289a((Subscription) this);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(S s) {
            try {
                Publisher<? extends T> apply = this.f39489b.apply(s);
                ObjectHelper.m5573a(apply, "the mapper returned a null Publisher");
                apply.mo292a(this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39488a.mo290a(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39491d.mo124a();
            SubscriptionHelper.m4709a(this.f39490c);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f39490c, this, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f39488a.mo291a((Subscriber<? super T>) t);
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39488a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f39488a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f39490c, (AtomicLong) this, j);
        }
    }
}
