package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.parallel.a */
/* loaded from: classes.dex */
public final class C18401a<T, R> extends AbstractC18562a<R> {

    /* renamed from: a */
    final AbstractC18562a<T> f58540a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f58541b;

    /* renamed from: c */
    final int f58542c;

    /* renamed from: d */
    final ErrorMode f58543d;

    public C18401a(AbstractC18562a<T> aVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar, int i, ErrorMode errorMode) {
        this.f58540a = aVar;
        this.f58541b = (AbstractC17774h) C17871a.m16931a(hVar, "mapper");
        this.f58542c = i;
        this.f58543d = (ErrorMode) C17871a.m16931a(errorMode, "errorMode");
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58540a.mo15940a();
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super R>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super T>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                cVarArr2[i] = FlowableConcatMap.m16901a(cVarArr[i], this.f58541b, this.f58542c, this.f58543d);
            }
            this.f58540a.mo15909a(cVarArr2);
        }
    }
}
