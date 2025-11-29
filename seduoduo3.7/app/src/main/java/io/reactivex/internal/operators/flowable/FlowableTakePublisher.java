package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.operators.flowable.FlowableTake;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<T> f37075b;

    /* renamed from: c */
    public final long f37076c;

    public FlowableTakePublisher(Publisher<T> publisher, long j) {
        this.f37075b = publisher;
        this.f37076c = j;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f37075b.mo292a(new FlowableTake.TakeSubscriber(subscriber, this.f37076c));
    }
}
