package tencent.p143ds;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p640tr.Disposable;
import tencent.p640tr.ReferenceDisposable;

/* renamed from: tencent.ds.b */
/* loaded from: classes.dex */
public final class SingleFromCallable<T> extends Single<T> {

    /* renamed from: a */
    public final Callable<? extends T> f8083a;

    public SingleFromCallable(Callable<? extends T> callable) {
        this.f8083a = callable;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super T> mVar) {
        Disposable c = C4209e.m5276c();
        mVar.mo30c(c);
        ReferenceDisposable cVar = (ReferenceDisposable) c;
        if (!cVar.mo20i()) {
            try {
                Object obj = (T) this.f8083a.call();
                Objects.requireNonNull(obj, "The callable returned a null value");
                if (!cVar.mo20i()) {
                    mVar.mo29d(obj);
                }
            } catch (Throwable th) {
                C4209e.m5271h(th);
                if (!cVar.mo20i()) {
                    mVar.mo31a(th);
                } else {
                    RxJavaPlugins.m7678m(th);
                }
            }
        }
    }
}
