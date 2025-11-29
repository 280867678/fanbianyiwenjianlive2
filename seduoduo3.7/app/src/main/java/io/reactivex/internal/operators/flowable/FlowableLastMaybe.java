package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableLastMaybe<T> extends Maybe<T> {

    /* renamed from: a */
    public final Publisher<T> f36568a;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f36568a.mo292a(new LastSubscriber(maybeObserver));
    }

    /* loaded from: classes2.dex */
    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f36569a;

        /* renamed from: b */
        public Subscription f36570b;

        /* renamed from: c */
        public T f36571c;

        public LastSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.f36569a = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36570b.cancel();
            this.f36570b = SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36570b = SubscriptionHelper.CANCELLED;
            T t = this.f36571c;
            if (t != null) {
                this.f36571c = null;
                this.f36569a.mo4496c(t);
                return;
            }
            this.f36569a.mo4497c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36570b == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36570b, subscription)) {
                this.f36570b = subscription;
                this.f36569a.mo4502a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36571c = t;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36570b = SubscriptionHelper.CANCELLED;
            this.f36571c = null;
            this.f36569a.mo4500a(th);
        }
    }
}
