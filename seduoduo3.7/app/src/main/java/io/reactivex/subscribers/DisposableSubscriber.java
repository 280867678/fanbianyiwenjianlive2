package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class DisposableSubscriber<T> implements FlowableSubscriber<T>, Disposable {

    /* renamed from: a */
    public final AtomicReference<Subscription> f40122a = new AtomicReference<>();

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (EndConsumerHelper.m4679a(this.f40122a, subscription, getClass())) {
            m4457g();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f40122a.get() == SubscriptionHelper.CANCELLED;
    }

    /* renamed from: f */
    public final void m4458f() {
        mo124a();
    }

    /* renamed from: g */
    public void m4457g() {
        this.f40122a.get().mo287c(Long.MAX_VALUE);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        SubscriptionHelper.m4709a(this.f40122a);
    }
}
