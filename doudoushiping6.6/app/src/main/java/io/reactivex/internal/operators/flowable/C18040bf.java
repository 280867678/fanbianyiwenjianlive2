package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.operators.flowable.FlowableTake;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.bf */
/* loaded from: classes.dex */
public final class C18040bf<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC20359b<T> f57204b;

    /* renamed from: c */
    final long f57205c;

    public C18040bf(AbstractC20359b<T> bVar, long j) {
        this.f57204b = bVar;
        this.f57205c = j;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57204b.subscribe(new FlowableTake.TakeSubscriber(cVar, this.f57205c));
    }
}
