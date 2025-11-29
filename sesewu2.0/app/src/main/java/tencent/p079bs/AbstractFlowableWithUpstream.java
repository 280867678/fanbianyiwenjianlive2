package tencent.p079bs;

import java.util.Objects;
import tencent.p578rr.Flowable;

/* renamed from: tencent.bs.a */
/* loaded from: classes.dex */
public abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Flowable<T> f6194b;

    public AbstractFlowableWithUpstream(Flowable<T> dVar) {
        Objects.requireNonNull(dVar, "source is null");
        this.f6194b = dVar;
    }
}
