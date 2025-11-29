package tencent.p111cs;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p578rr.ObservableSource;
import tencent.p702vr.AbstractC5961d;
import tencent.p733wr.EmptyDisposable;

/* compiled from: ObservableScalarXMap.java */
/* renamed from: tencent.cs.l */
/* loaded from: classes.dex */
public final class C1448l<T, R> extends Observable<R> {

    /* renamed from: a */
    public final T f7095a;

    /* renamed from: b */
    public final AbstractC5961d<? super T, ? extends ObservableSource<? extends R>> f7096b;

    public C1448l(T t, AbstractC5961d<? super T, ? extends ObservableSource<? extends R>> dVar) {
        this.f7095a = t;
        this.f7096b = dVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super R> iVar) {
        EmptyDisposable cVar = EmptyDisposable.INSTANCE;
        try {
            ObservableSource<? extends R> apply = this.f7096b.apply((T) this.f7095a);
            Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
            ObservableSource<? extends R> hVar = apply;
            if (hVar instanceof Callable) {
                try {
                    Object call = ((Callable) hVar).call();
                    if (call == null) {
                        iVar.mo23c(cVar);
                        iVar.mo24b();
                        return;
                    }
                    ObservableScalarXMap kVar = new ObservableScalarXMap(iVar, call);
                    iVar.mo23c(kVar);
                    kVar.run();
                } catch (Throwable th) {
                    C4209e.m5271h(th);
                    iVar.mo23c(cVar);
                    iVar.mo25a(th);
                }
            } else {
                hVar.mo3717f(iVar);
            }
        } catch (Throwable th2) {
            iVar.mo23c(cVar);
            iVar.mo25a(th2);
        }
    }
}
