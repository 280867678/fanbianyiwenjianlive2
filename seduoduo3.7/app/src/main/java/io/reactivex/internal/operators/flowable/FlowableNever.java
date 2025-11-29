package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableNever extends Flowable<Object> {

    /* renamed from: b */
    public static final Flowable<Object> f36635b = new FlowableNever();

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Object> subscriber) {
        subscriber.mo289a((Subscription) EmptySubscription.INSTANCE);
    }
}
