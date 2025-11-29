package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Publisher<U> f37443b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37444a;

        public DelayMaybeObserver(MaybeObserver<? super T> maybeObserver) {
            this.f37444a = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37444a.mo4496c(t);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37444a.mo4500a(th);
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37444a.mo4497c();
        }
    }

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37443b.mo292a(new OtherSubscriber(maybeObserver, this.f37375a));
    }

    /* loaded from: classes2.dex */
    static final class OtherSubscriber<T> implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final DelayMaybeObserver<T> f37445a;

        /* renamed from: b */
        public MaybeSource<T> f37446b;

        /* renamed from: c */
        public Subscription f37447c;

        public OtherSubscriber(MaybeObserver<? super T> maybeObserver, MaybeSource<T> maybeSource) {
            this.f37445a = new DelayMaybeObserver<>(maybeObserver);
            this.f37446b = maybeSource;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f37447c, subscription)) {
                this.f37447c = subscription;
                this.f37445a.f37444a.mo4502a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        /* renamed from: b */
        public void m5228b() {
            MaybeSource<T> maybeSource = this.f37446b;
            this.f37446b = null;
            maybeSource.mo5723a(this.f37445a);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            Subscription subscription = this.f37447c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f37447c = subscriptionHelper;
                m5228b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(this.f37445a.get());
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            Subscription subscription = this.f37447c;
            if (subscription != SubscriptionHelper.CANCELLED) {
                subscription.cancel();
                this.f37447c = SubscriptionHelper.CANCELLED;
                m5228b();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            Subscription subscription = this.f37447c;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f37447c = subscriptionHelper;
                this.f37445a.f37444a.mo4500a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37447c.cancel();
            this.f37447c = SubscriptionHelper.CANCELLED;
            DisposableHelper.m5617a(this.f37445a);
        }
    }
}
