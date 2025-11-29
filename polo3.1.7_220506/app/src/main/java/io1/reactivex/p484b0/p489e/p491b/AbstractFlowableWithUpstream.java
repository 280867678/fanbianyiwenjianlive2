package io1.reactivex.p484b0.p489e.p491b;

import io1.reactivex.Flowable;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p487c.HasUpstreamPublisher;

/* renamed from: f.a.b0.e.b.a */
/* loaded from: classes2.dex */
public abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T> {

    /* renamed from: c */
    public final Flowable<T> f20548c;

    public AbstractFlowableWithUpstream(Flowable<T> fVar) {
        ObjectHelper.m694a(fVar, "source is null");
        this.f20548c = fVar;
    }
}
