package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17814g;
import io.reactivex.AbstractC18536j;
import io.reactivex.internal.observers.C17888p;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.completable.y */
/* loaded from: classes.dex */
public final class C17931y<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC17814g f56697b;

    public C17931y(AbstractC17814g gVar) {
        this.f56697b = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f56697b.mo16999a(new C17888p(cVar));
    }
}
