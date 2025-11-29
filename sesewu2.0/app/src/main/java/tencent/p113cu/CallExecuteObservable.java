package tencent.p113cu;

import tencent.p081bu.Call;
import tencent.p081bu.Response;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;

/* renamed from: tencent.cu.b */
/* loaded from: classes.dex */
public final class CallExecuteObservable<T> extends Observable<Response<T>> {

    /* renamed from: a */
    public final Call<T> f7126a;

    /* compiled from: CallExecuteObservable.java */
    /* renamed from: tencent.cu.b$a */
    /* loaded from: classes.dex */
    public static final class C1458a implements Disposable {

        /* renamed from: a */
        public final Call<?> f7127a;

        /* renamed from: b */
        public volatile boolean f7128b;

        public C1458a(Call<?> dVar) {
            this.f7127a = dVar;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f7128b = true;
            this.f7127a.cancel();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f7128b;
        }
    }

    public CallExecuteObservable(Call<T> dVar) {
        this.f7126a = dVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super Response<T>> iVar) {
        boolean z;
        Throwable th;
        Call<T> T = this.f7126a.mo9579T();
        C1458a aVar = new C1458a(T);
        iVar.mo23c(aVar);
        if (!aVar.f7128b) {
            try {
                Response<T> S = T.mo9580S();
                if (!aVar.f7128b) {
                    iVar.mo22d(S);
                }
                if (!aVar.f7128b) {
                    try {
                        iVar.mo24b();
                    } catch (Throwable th2) {
                        th = th2;
                        z = true;
                        C4209e.m5271h(th);
                        if (z) {
                            RxJavaPlugins.m7678m(th);
                        } else if (!aVar.f7128b) {
                            try {
                                iVar.mo25a(th);
                            } catch (Throwable th3) {
                                C4209e.m5271h(th3);
                                RxJavaPlugins.m7678m(new CompositeException(th, th3));
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        }
    }
}
