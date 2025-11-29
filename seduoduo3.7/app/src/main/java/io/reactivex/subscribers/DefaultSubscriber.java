package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.EndConsumerHelper;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {

    /* renamed from: a */
    public Subscription f40121a;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public final void mo289a(Subscription subscription) {
        if (EndConsumerHelper.m4678a(this.f40121a, subscription, getClass())) {
            this.f40121a = subscription;
            m4460a();
        }
    }

    /* renamed from: a */
    public final void m4459a(long j) {
        Subscription subscription = this.f40121a;
        if (subscription != null) {
            subscription.mo287c(j);
        }
    }

    /* renamed from: a */
    public void m4460a() {
        m4459a(Long.MAX_VALUE);
    }
}
