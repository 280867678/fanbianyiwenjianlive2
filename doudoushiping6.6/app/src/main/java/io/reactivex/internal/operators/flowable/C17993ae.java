package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ae */
/* loaded from: classes.dex */
public final class C17993ae<T, U> extends AbstractC18536j<U> {

    /* renamed from: b */
    final AbstractC20359b<T> f57103b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> f57104c;

    /* renamed from: d */
    final boolean f57105d;

    /* renamed from: e */
    final int f57106e;

    /* renamed from: f */
    final int f57107f;

    public C17993ae(AbstractC20359b<T> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, boolean z, int i, int i2) {
        this.f57103b = bVar;
        this.f57104c = hVar;
        this.f57105d = z;
        this.f57106e = i;
        this.f57107f = i2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        if (!C18023ax.m16842a(this.f57103b, cVar, this.f57104c)) {
            this.f57103b.subscribe(FlowableFlatMap.m16899a(cVar, this.f57104c, this.f57105d, this.f57106e, this.f57107f));
        }
    }
}
