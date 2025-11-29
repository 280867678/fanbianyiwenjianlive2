package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableLastSingle<T> extends Single<T> {

    /* renamed from: a */
    public final Publisher<T> f36572a;

    /* renamed from: b */
    public final T f36573b;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        this.f36572a.mo292a(new LastSubscriber(singleObserver, this.f36573b));
    }

    /* loaded from: classes2.dex */
    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f36574a;

        /* renamed from: b */
        public final T f36575b;

        /* renamed from: c */
        public Subscription f36576c;

        /* renamed from: d */
        public T f36577d;

        public LastSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.f36574a = singleObserver;
            this.f36575b = t;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36576c.cancel();
            this.f36576c = SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36576c = SubscriptionHelper.CANCELLED;
            T t = this.f36577d;
            if (t != null) {
                this.f36577d = null;
                this.f36574a.mo4472c(t);
                return;
            }
            T t2 = this.f36575b;
            if (t2 != null) {
                this.f36574a.mo4472c(t2);
            } else {
                this.f36574a.mo4475a(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36576c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36576c, subscription)) {
                this.f36576c = subscription;
                this.f36574a.mo4477a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36577d = t;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36576c = SubscriptionHelper.CANCELLED;
            this.f36577d = null;
            this.f36574a.mo4475a(th);
        }
    }
}
