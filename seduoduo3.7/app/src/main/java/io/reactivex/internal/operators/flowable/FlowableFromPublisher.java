package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<? extends T> f36419b;

    public FlowableFromPublisher(Publisher<? extends T> publisher) {
        this.f36419b = publisher;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        this.f36419b.mo292a(subscriber);
    }
}
