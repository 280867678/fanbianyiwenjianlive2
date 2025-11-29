package tencent.p111cs;

import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p795yr.ScalarCallable;

/* renamed from: tencent.cs.f */
/* loaded from: classes.dex */
public final class ObservableJust<T> extends Observable<T> implements ScalarCallable<T> {

    /* renamed from: a */
    public final T f7086a;

    public ObservableJust(T t) {
        this.f7086a = t;
    }

    @Override // tencent.p795yr.ScalarCallable, java.util.concurrent.Callable
    public T call() {
        return this.f7086a;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        ObservableScalarXMap kVar = new ObservableScalarXMap(iVar, this.f7086a);
        iVar.mo23c(kVar);
        kVar.run();
    }
}
