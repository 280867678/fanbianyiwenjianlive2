package tencent.p113cu;

import java.util.Objects;
import tencent.p081bu.Response;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;

/* renamed from: tencent.cu.e */
/* loaded from: classes.dex */
public final class ResultObservable<T> extends Observable<Result<T>> {

    /* renamed from: a */
    public final Observable<Response<T>> f7129a;

    /* compiled from: ResultObservable.java */
    /* renamed from: tencent.cu.e$a */
    /* loaded from: classes.dex */
    public static class C1460a<R> implements AbstractC5236i<Response<R>> {

        /* renamed from: a */
        public final AbstractC5236i<? super Result<R>> f7130a;

        public C1460a(AbstractC5236i<? super Result<R>> iVar) {
            this.f7130a = iVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            try {
                AbstractC5236i<? super Result<R>> iVar = this.f7130a;
                Objects.requireNonNull(th, "error == null");
                iVar.mo22d(new Result(null, th));
                this.f7130a.mo24b();
            } catch (Throwable th2) {
                try {
                    this.f7130a.mo25a(th2);
                } catch (Throwable th3) {
                    C4209e.m5271h(th3);
                    RxJavaPlugins.m7678m(new CompositeException(th2, th3));
                }
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.f7130a.mo24b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            this.f7130a.mo23c(bVar);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(Object obj) {
            Response a0Var = (Response) obj;
            AbstractC5236i<? super Result<R>> iVar = this.f7130a;
            Objects.requireNonNull(a0Var, "response == null");
            iVar.mo22d(new Result(a0Var, null));
        }
    }

    public ResultObservable(Observable<Response<T>> gVar) {
        this.f7129a = gVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super Result<T>> iVar) {
        this.f7129a.mo3717f(new C1460a(iVar));
    }
}
