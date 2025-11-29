package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class ResourceSubscriber<T> implements FlowableSubscriber<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Subscription> f40123a = new AtomicReference<>();

    /* renamed from: b */
    public final ListCompositeDisposable f40124b = new ListCompositeDisposable();

    /* renamed from: c */
    public final AtomicLong f40125c = new AtomicLong();

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (EndConsumerHelper.m4679a(this.f40123a, subscription, ResourceSubscriber.class)) {
            long andSet = this.f40125c.getAndSet(0L);
            if (andSet != 0) {
                subscription.mo287c(andSet);
            }
            m4455b();
        }
    }

    /* renamed from: b */
    public void m4455b() {
        m4456a(Long.MAX_VALUE);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f40123a.get() == SubscriptionHelper.CANCELLED;
    }

    /* renamed from: a */
    public final void m4456a(long j) {
        SubscriptionHelper.m4708a(this.f40123a, this.f40125c, j);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        if (SubscriptionHelper.m4709a(this.f40123a)) {
            this.f40124b.mo124a();
        }
    }
}
