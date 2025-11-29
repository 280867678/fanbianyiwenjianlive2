package tencent.p113cu;

import tencent.p081bu.Response;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;

/* renamed from: tencent.cu.a */
/* loaded from: classes.dex */
public final class BodyObservable<T> extends Observable<T> {

    /* renamed from: a */
    public final Observable<Response<T>> f7123a;

    /* compiled from: BodyObservable.java */
    /* renamed from: tencent.cu.a$a */
    /* loaded from: classes.dex */
    public static class C1457a<R> implements AbstractC5236i<Response<R>> {

        /* renamed from: a */
        public final AbstractC5236i<? super R> f7124a;

        /* renamed from: b */
        public boolean f7125b;

        public C1457a(AbstractC5236i<? super R> iVar) {
            this.f7124a = iVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            if (!this.f7125b) {
                this.f7124a.mo25a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.m7678m(assertionError);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            if (!this.f7125b) {
                this.f7124a.mo24b();
            }
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            this.f7124a.mo23c(bVar);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(Object obj) {
            Response a0Var = (Response) obj;
            if (a0Var.m9613a()) {
                this.f7124a.mo22d((T) a0Var.f6239b);
                return;
            }
            this.f7125b = true;
            C1459c cVar = new C1459c(a0Var);
            try {
                this.f7124a.mo25a(cVar);
            } catch (Throwable th) {
                C4209e.m5271h(th);
                RxJavaPlugins.m7678m(new CompositeException(cVar, th));
            }
        }
    }

    public BodyObservable(Observable<Response<T>> gVar) {
        this.f7123a = gVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        this.f7123a.mo3717f(new C1457a(iVar));
    }
}
