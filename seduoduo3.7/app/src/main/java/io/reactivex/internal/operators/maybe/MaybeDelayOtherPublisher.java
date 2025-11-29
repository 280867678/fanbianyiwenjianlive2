package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeDelayOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Publisher<U> f37436b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class OtherSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37440a;

        /* renamed from: b */
        public T f37441b;

        /* renamed from: c */
        public Throwable f37442c;

        public OtherSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.f37440a = maybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Throwable th = this.f37442c;
            if (th != null) {
                this.f37440a.mo4500a(th);
                return;
            }
            T t = this.f37441b;
            if (t != null) {
                this.f37440a.mo4496c(t);
            } else {
                this.f37440a.mo4497c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                subscription.cancel();
                mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Throwable th2 = this.f37442c;
            if (th2 == null) {
                this.f37440a.mo4500a(th);
            } else {
                this.f37440a.mo4500a(new CompositeException(th2, th));
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new DelayMaybeObserver(maybeObserver, this.f37436b));
    }

    /* loaded from: classes2.dex */
    static final class DelayMaybeObserver<T, U> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final OtherSubscriber<T> f37437a;

        /* renamed from: b */
        public final Publisher<U> f37438b;

        /* renamed from: c */
        public Disposable f37439c;

        public DelayMaybeObserver(MaybeObserver<? super T> maybeObserver, Publisher<U> publisher) {
            this.f37437a = new OtherSubscriber<>(maybeObserver);
            this.f37438b = publisher;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37439c.mo124a();
            this.f37439c = DisposableHelper.DISPOSED;
            SubscriptionHelper.m4709a(this.f37437a);
        }

        /* renamed from: b */
        public void m5229b() {
            this.f37438b.mo292a(this.f37437a);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37439c = DisposableHelper.DISPOSED;
            this.f37437a.f37441b = t;
            m5229b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37437a.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37439c, disposable)) {
                this.f37439c = disposable;
                this.f37437a.f37440a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37439c = DisposableHelper.DISPOSED;
            m5229b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37439c = DisposableHelper.DISPOSED;
            this.f37437a.f37442c = th;
            m5229b();
        }
    }
}
