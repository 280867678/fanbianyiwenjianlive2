package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.internal.operators.flowable.C18011aq;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ar */
/* loaded from: classes.dex */
public final class C18014ar<T, U> extends AbstractC18536j<U> {

    /* renamed from: b */
    final AbstractC20359b<T> f57138b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends U> f57139c;

    public C18014ar(AbstractC20359b<T> bVar, AbstractC17774h<? super T, ? extends U> hVar) {
        this.f57138b = bVar;
        this.f57139c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        this.f57138b.subscribe(new C18011aq.C18013b(cVar, this.f57139c));
    }
}
