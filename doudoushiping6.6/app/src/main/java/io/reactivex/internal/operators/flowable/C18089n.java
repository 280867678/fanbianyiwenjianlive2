package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.n */
/* loaded from: classes.dex */
public final class C18089n<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC20359b<T> f57390b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f57391c;

    /* renamed from: d */
    final int f57392d;

    /* renamed from: e */
    final ErrorMode f57393e;

    public C18089n(AbstractC20359b<T> bVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, ErrorMode errorMode) {
        this.f57390b = bVar;
        this.f57391c = hVar;
        this.f57392d = i;
        this.f57393e = errorMode;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        if (!C18023ax.m16842a(this.f57390b, cVar, this.f57391c)) {
            this.f57390b.subscribe(FlowableConcatMap.m16901a(cVar, this.f57391c, this.f57392d, this.f57393e));
        }
    }
}
