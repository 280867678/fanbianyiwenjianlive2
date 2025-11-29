package tencent.p111cs;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.cs.o */
/* loaded from: classes.dex */
public final class ObservableSubscribeOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final AbstractC5237j f7104b;

    /* compiled from: ObservableSubscribeOn.java */
    /* renamed from: tencent.cs.o$a */
    /* loaded from: classes.dex */
    public static final class C1450a<T> extends AtomicReference<Disposable> implements AbstractC5236i<T>, Disposable {
        private static final long serialVersionUID = 8094547886072529208L;
        public final AbstractC5236i<? super T> downstream;
        public final AtomicReference<Disposable> upstream = new AtomicReference<>();

        public C1450a(AbstractC5236i<? super T> iVar) {
            this.downstream = iVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            this.downstream.mo25a(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.downstream.mo24b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            DisposableHelper.m1733h(this.upstream, bVar);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            this.downstream.mo22d(t);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this.upstream);
            DisposableHelper.m1736a(this);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(get());
        }
    }

    /* compiled from: ObservableSubscribeOn.java */
    /* renamed from: tencent.cs.o$b */
    /* loaded from: classes.dex */
    public final class RunnableC1451b implements Runnable {

        /* renamed from: a */
        public final C1450a<T> f7105a;

        public RunnableC1451b(C1450a<T> aVar) {
            this.f7105a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.f7073a.mo3717f(this.f7105a);
        }
    }

    public ObservableSubscribeOn(ObservableSource<T> hVar, AbstractC5237j jVar) {
        super(hVar);
        this.f7104b = jVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        C1450a aVar = new C1450a(iVar);
        iVar.mo23c(aVar);
        DisposableHelper.m1733h(aVar, this.f7104b.mo3716b(new RunnableC1451b(aVar)));
    }
}
