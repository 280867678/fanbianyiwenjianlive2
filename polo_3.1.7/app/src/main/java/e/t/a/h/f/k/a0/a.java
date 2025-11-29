package e.t.a.h.f.k.a0;

import f.a.m;
import f.a.r;

/* compiled from: InitialValueObservable.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends m<T> {
    @Override // f.a.m
    public final void b(r<? super T> rVar) {
        c(rVar);
        rVar.onNext(l());
    }

    public abstract void c(r<? super T> rVar);

    public abstract T l();
}
