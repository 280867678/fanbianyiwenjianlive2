package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {

    /* renamed from: b */
    public final CompletableSource f37700b;

    /* renamed from: c */
    public final Publisher<? extends R> f37701c;

    /* loaded from: classes2.dex */
    static final class AndThenPublisherSubscriber<R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, CompletableObserver, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37702a;

        /* renamed from: b */
        public Publisher<? extends R> f37703b;

        /* renamed from: c */
        public Disposable f37704c;

        /* renamed from: d */
        public final AtomicLong f37705d = new AtomicLong();

        public AndThenPublisherSubscriber(Subscriber<? super R> subscriber, Publisher<? extends R> publisher) {
            this.f37702a = subscriber;
            this.f37703b = publisher;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(R r) {
            this.f37702a.mo291a((Subscriber<? super R>) r);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Publisher<? extends R> publisher = this.f37703b;
            if (publisher == null) {
                this.f37702a.mo288c();
                return;
            }
            this.f37703b = null;
            publisher.mo292a(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37704c.mo124a();
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37702a.mo290a(th);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37704c, disposable)) {
                this.f37704c = disposable;
                this.f37702a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this, this.f37705d, j);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this, this.f37705d, subscription);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37700b.mo5750a(new AndThenPublisherSubscriber(subscriber, this.f37701c));
    }
}
