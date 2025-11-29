package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableElementAtMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {

    /* renamed from: a */
    public final Flowable<T> f36277a;

    /* renamed from: b */
    public final long f36278b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f36277a.m5745a((FlowableSubscriber) new ElementAtSubscriber(maybeObserver, this.f36278b));
    }

    /* loaded from: classes2.dex */
    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f36279a;

        /* renamed from: b */
        public final long f36280b;

        /* renamed from: c */
        public Subscription f36281c;

        /* renamed from: d */
        public long f36282d;

        /* renamed from: e */
        public boolean f36283e;

        public ElementAtSubscriber(MaybeObserver<? super T> maybeObserver, long j) {
            this.f36279a = maybeObserver;
            this.f36280b = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36281c, subscription)) {
                this.f36281c = subscription;
                this.f36279a.mo4502a(this);
                subscription.mo287c(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36281c = SubscriptionHelper.CANCELLED;
            if (!this.f36283e) {
                this.f36283e = true;
                this.f36279a.mo4497c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36281c == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36283e) {
                long j = this.f36282d;
                if (j == this.f36280b) {
                    this.f36283e = true;
                    this.f36281c.cancel();
                    this.f36281c = SubscriptionHelper.CANCELLED;
                    this.f36279a.mo4496c(t);
                    return;
                }
                this.f36282d = j + 1;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36283e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36283e = true;
            this.f36281c = SubscriptionHelper.CANCELLED;
            this.f36279a.mo4500a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f36281c.cancel();
            this.f36281c = SubscriptionHelper.CANCELLED;
        }
    }
}
