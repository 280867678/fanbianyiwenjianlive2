package tencent.p111cs;

import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Completable;
import tencent.p578rr.CompletableObserver;
import tencent.p578rr.ObservableSource;
import tencent.p640tr.Disposable;

/* renamed from: tencent.cs.e */
/* loaded from: classes.dex */
public final class ObservableIgnoreElementsCompletable<T> extends Completable {

    /* renamed from: a */
    public final ObservableSource<T> f7083a;

    /* compiled from: ObservableIgnoreElementsCompletable.java */
    /* renamed from: tencent.cs.e$a */
    /* loaded from: classes.dex */
    public static final class C1442a<T> implements AbstractC5236i<T>, Disposable {

        /* renamed from: a */
        public final CompletableObserver f7084a;

        /* renamed from: b */
        public Disposable f7085b;

        public C1442a(CompletableObserver bVar) {
            this.f7084a = bVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            this.f7084a.mo28a(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.f7084a.mo27b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            this.f7085b = bVar;
            this.f7084a.mo26c(this);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            this.f7085b.mo21f();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return this.f7085b.mo20i();
        }
    }

    public ObservableIgnoreElementsCompletable(ObservableSource<T> hVar) {
        this.f7083a = hVar;
    }

    @Override // tencent.p578rr.Completable
    /* renamed from: c */
    public void mo3730c(CompletableObserver bVar) {
        this.f7083a.mo3717f(new C1442a(bVar));
    }
}
