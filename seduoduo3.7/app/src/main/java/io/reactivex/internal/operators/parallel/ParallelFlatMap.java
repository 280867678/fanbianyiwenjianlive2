package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class ParallelFlatMap<T, R> extends ParallelFlowable<R> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39225a;

    /* renamed from: b */
    public final Function<? super T, ? extends Publisher<? extends R>> f39226b;

    /* renamed from: c */
    public final boolean f39227c;

    /* renamed from: d */
    public final int f39228d;

    /* renamed from: e */
    public final int f39229e;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39225a.mo4608a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super R>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                subscriberArr2[i] = FlowableFlatMap.m5466a(subscriberArr[i], this.f39226b, this.f39227c, this.f39228d, this.f39229e);
            }
            this.f39225a.mo4607a(subscriberArr2);
        }
    }
}
