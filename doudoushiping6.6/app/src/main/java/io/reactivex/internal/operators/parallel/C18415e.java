package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.parallel.e */
/* loaded from: classes.dex */
public final class C18415e<T, R> extends AbstractC18562a<R> {

    /* renamed from: a */
    final AbstractC18562a<T> f58575a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f58576b;

    /* renamed from: c */
    final boolean f58577c;

    /* renamed from: d */
    final int f58578d;

    /* renamed from: e */
    final int f58579e;

    public C18415e(AbstractC18562a<T> aVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, boolean z, int i, int i2) {
        this.f58575a = aVar;
        this.f58576b = hVar;
        this.f58577c = z;
        this.f58578d = i;
        this.f58579e = i2;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58575a.mo15940a();
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super R>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super T>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                cVarArr2[i] = FlowableFlatMap.m16899a(cVarArr[i], this.f58576b, this.f58577c, this.f58578d, this.f58579e);
            }
            this.f58575a.mo15909a(cVarArr2);
        }
    }
}
