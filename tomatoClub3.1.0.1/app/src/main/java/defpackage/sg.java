package defpackage;

import io.reactivex.n;
import io.reactivex.u;

/* compiled from: InitialValueObservable.java */
/* renamed from: sg  reason: default package */
/* loaded from: classes.dex */
public abstract class sg<T> extends n<T> {
    protected abstract T a();

    protected abstract void a(u<? super T> uVar);

    @Override // io.reactivex.n
    protected final void subscribeActual(u<? super T> uVar) {
        a(uVar);
        uVar.onNext(a());
    }
}
