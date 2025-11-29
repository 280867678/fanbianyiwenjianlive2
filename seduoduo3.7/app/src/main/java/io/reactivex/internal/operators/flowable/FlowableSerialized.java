package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableSerialized<T> extends AbstractFlowableWithUpstream<T, T> {
    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new SerializedSubscriber(subscriber));
    }
}
