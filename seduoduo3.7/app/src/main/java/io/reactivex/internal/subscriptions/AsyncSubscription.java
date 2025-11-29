package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class AsyncSubscription extends AtomicLong implements Subscription, Disposable {

    /* renamed from: b */
    public final AtomicReference<Disposable> f39787b = new AtomicReference<>();

    /* renamed from: a */
    public final AtomicReference<Subscription> f39786a = new AtomicReference<>();

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        SubscriptionHelper.m4709a(this.f39786a);
        DisposableHelper.m5617a(this.f39787b);
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        SubscriptionHelper.m4708a(this.f39786a, (AtomicLong) this, j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        mo124a();
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39786a.get() == SubscriptionHelper.CANCELLED;
    }
}
