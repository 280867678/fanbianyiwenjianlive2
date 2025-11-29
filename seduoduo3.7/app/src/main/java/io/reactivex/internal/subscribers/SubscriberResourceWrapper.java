package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, Disposable, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f39784a;

    /* renamed from: b */
    public final AtomicReference<Subscription> f39785b = new AtomicReference<>();

    public SubscriberResourceWrapper(Subscriber<? super T> subscriber) {
        this.f39784a = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4706a(this.f39785b, subscription)) {
            this.f39784a.mo289a((Subscription) this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        this.f39784a.mo288c();
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        mo124a();
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39785b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        this.f39784a.mo291a((Subscriber<? super T>) t);
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        if (SubscriptionHelper.m4703b(j)) {
            this.f39785b.get().mo287c(j);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        this.f39784a.mo290a(th);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        SubscriptionHelper.m4709a(this.f39785b);
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }

    /* renamed from: a */
    public void m4722a(Disposable disposable) {
        DisposableHelper.m5615b(this, disposable);
    }
}
