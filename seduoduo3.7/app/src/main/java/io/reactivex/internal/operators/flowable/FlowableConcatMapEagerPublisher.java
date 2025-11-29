package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableConcatMapEagerPublisher<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Publisher<T> f36123b;

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f36124c;

    /* renamed from: d */
    public final int f36125d;

    /* renamed from: e */
    public final int f36126e;

    /* renamed from: f */
    public final ErrorMode f36127f;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        this.f36123b.mo292a(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(subscriber, this.f36124c, this.f36125d, this.f36126e, this.f36127f));
    }
}
