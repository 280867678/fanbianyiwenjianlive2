package tencent.p111cs;

import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p733wr.EmptyDisposable;
import tencent.p795yr.ScalarCallable;

/* renamed from: tencent.cs.b */
/* loaded from: classes.dex */
public final class ObservableEmpty extends Observable<Object> implements ScalarCallable<Object> {

    /* renamed from: a */
    public static final Observable<Object> f7074a = new ObservableEmpty();

    @Override // tencent.p795yr.ScalarCallable, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super Object> iVar) {
        iVar.mo23c(EmptyDisposable.INSTANCE);
        iVar.mo24b();
    }
}
