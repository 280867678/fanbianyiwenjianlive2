package tencent.p111cs;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p733wr.EmptyDisposable;

/* renamed from: tencent.cs.c */
/* loaded from: classes.dex */
public final class ObservableError<T> extends Observable<T> {

    /* renamed from: a */
    public final Callable<? extends Throwable> f7075a;

    public ObservableError(Callable<? extends Throwable> callable) {
        this.f7075a = callable;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        Throwable th;
        try {
            Throwable call = this.f7075a.call();
            Objects.requireNonNull(call, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = call;
        } catch (Throwable th2) {
            th = th2;
            C4209e.m5271h(th);
        }
        iVar.mo23c(EmptyDisposable.INSTANCE);
        iVar.mo25a(th);
    }
}
