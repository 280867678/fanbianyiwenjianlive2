package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.parallel.f */
/* loaded from: classes.dex */
public final class C18416f<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC20359b<T>[] f58580a;

    public C18416f(AbstractC20359b<T>[] bVarArr) {
        this.f58580a = bVarArr;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58580a.length;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super T>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            for (int i = 0; i < length; i++) {
                this.f58580a[i].subscribe(cVarArr[i]);
            }
        }
    }
}
