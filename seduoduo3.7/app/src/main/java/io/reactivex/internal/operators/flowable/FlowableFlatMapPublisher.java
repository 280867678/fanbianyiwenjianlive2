package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {

    /* renamed from: b */
    public final Publisher<T> f36366b;

    /* renamed from: c */
    public final Function<? super T, ? extends Publisher<? extends U>> f36367c;

    /* renamed from: d */
    public final boolean f36368d;

    /* renamed from: e */
    public final int f36369e;

    /* renamed from: f */
    public final int f36370f;

    public FlowableFlatMapPublisher(Publisher<T> publisher, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        this.f36366b = publisher;
        this.f36367c = function;
        this.f36368d = z;
        this.f36369e = i;
        this.f36370f = i2;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        if (!FlowableScalarXMap.m5305a(this.f36366b, subscriber, this.f36367c)) {
            this.f36366b.mo292a(FlowableFlatMap.m5466a(subscriber, this.f36367c, this.f36368d, this.f36369e, this.f36370f));
        }
    }
}
