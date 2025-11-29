package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeFlatMapPublisher<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final MaybeSource<T> f37813b;

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f37814c;

    /* loaded from: classes2.dex */
    static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, MaybeObserver<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37815a;

        /* renamed from: b */
        public final Function<? super T, ? extends Publisher<? extends R>> f37816b;

        /* renamed from: c */
        public Disposable f37817c;

        /* renamed from: d */
        public final AtomicLong f37818d = new AtomicLong();

        public FlatMapPublisherSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
            this.f37815a = subscriber;
            this.f37816b = function;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(R r) {
            this.f37815a.mo291a((Subscriber<? super R>) r);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37815a.mo288c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f37817c.mo124a();
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37815a.mo290a(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this, this.f37818d, j);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37817c, disposable)) {
                this.f37817c = disposable;
                this.f37815a.mo289a((Subscription) this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            try {
                Publisher<? extends R> apply = this.f37816b.apply(t);
                ObjectHelper.m5573a(apply, "The mapper returned a null Publisher");
                apply.mo292a(this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37815a.mo290a(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this, this.f37818d, subscription);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f37813b.mo5723a(new FlatMapPublisherSubscriber(subscriber, this.f37814c));
    }
}
