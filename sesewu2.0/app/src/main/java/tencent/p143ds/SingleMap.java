package tencent.p143ds;

import java.util.Objects;
import tencent.p485or.C4209e;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleSource;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5961d;

/* renamed from: tencent.ds.d */
/* loaded from: classes.dex */
public final class SingleMap<T, R> extends Single<R> {

    /* renamed from: a */
    public final SingleSource<? extends T> f8086a;

    /* renamed from: b */
    public final AbstractC5961d<? super T, ? extends R> f8087b;

    /* compiled from: SingleMap.java */
    /* renamed from: tencent.ds.d$a */
    /* loaded from: classes.dex */
    public static final class C1669a<T, R> implements SingleObserver<T> {

        /* renamed from: a */
        public final SingleObserver<? super R> f8088a;

        /* renamed from: b */
        public final AbstractC5961d<? super T, ? extends R> f8089b;

        public C1669a(SingleObserver<? super R> mVar, AbstractC5961d<? super T, ? extends R> dVar) {
            this.f8088a = mVar;
            this.f8089b = dVar;
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: a */
        public void mo31a(Throwable th) {
            this.f8088a.mo31a(th);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: c */
        public void mo30c(Disposable bVar) {
            this.f8088a.mo30c(bVar);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: d */
        public void mo29d(T t) {
            try {
                R apply = this.f8089b.apply(t);
                Objects.requireNonNull(apply, "The mapper function returned a null value.");
                this.f8088a.mo29d(apply);
            } catch (Throwable th) {
                C4209e.m5271h(th);
                this.f8088a.mo31a(th);
            }
        }
    }

    public SingleMap(SingleSource<? extends T> oVar, AbstractC5961d<? super T, ? extends R> dVar) {
        this.f8086a = oVar;
        this.f8087b = dVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super R> mVar) {
        this.f8086a.mo3705a(new C1669a(mVar, this.f8087b));
    }
}
