package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ai */
/* loaded from: classes3.dex */
public final class C17998ai<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC20359b<? extends T> f57115b;

    public C17998ai(AbstractC20359b<? extends T> bVar) {
        this.f57115b = bVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57115b.subscribe(cVar);
    }
}
