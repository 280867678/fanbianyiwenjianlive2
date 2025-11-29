package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;

/* loaded from: classes2.dex */
public abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T> {

    /* renamed from: b */
    public final Flowable<T> f35855b;

    public AbstractFlowableWithUpstream(Flowable<T> flowable) {
        ObjectHelper.m5573a(flowable, "source is null");
        this.f35855b = flowable;
    }
}
