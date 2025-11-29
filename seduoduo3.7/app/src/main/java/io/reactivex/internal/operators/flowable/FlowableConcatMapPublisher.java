package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Publisher<T> f36128b;

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends R>> f36129c;

    /* renamed from: d */
    public final int f36130d;

    /* renamed from: e */
    public final ErrorMode f36131e;

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        if (!FlowableScalarXMap.m5305a(this.f36128b, subscriber, this.f36129c)) {
            this.f36128b.mo292a(FlowableConcatMap.m5494a(subscriber, this.f36129c, this.f36130d, this.f36131e));
        }
    }
}
