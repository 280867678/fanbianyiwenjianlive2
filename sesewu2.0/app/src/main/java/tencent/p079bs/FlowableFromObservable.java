package tencent.p079bs;

import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Flowable;
import tencent.p578rr.Observable;
import tencent.p640tr.Disposable;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.bs.i */
/* loaded from: classes.dex */
public final class FlowableFromObservable<T> extends Flowable<T> {

    /* renamed from: b */
    public final Observable<T> f6207b;

    /* compiled from: FlowableFromObservable.java */
    /* renamed from: tencent.bs.i$a */
    /* loaded from: classes.dex */
    public static final class C1158a<T> implements AbstractC5236i<T>, AbstractC7295c {

        /* renamed from: a */
        public final AbstractC7294b<? super T> f6208a;

        /* renamed from: b */
        public Disposable f6209b;

        public C1158a(AbstractC7294b<? super T> bVar) {
            this.f6208a = bVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: a */
        public void mo25a(Throwable th) {
            this.f6208a.mo18a(th);
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: b */
        public void mo24b() {
            this.f6208a.mo17b();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: c */
        public void mo23c(Disposable bVar) {
            this.f6209b = bVar;
            this.f6208a.mo16c(this);
        }

        @Override // tencent.p828zt.AbstractC7295c
        public void cancel() {
            this.f6209b.mo21f();
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            this.f6208a.mo15d(t);
        }

        @Override // tencent.p828zt.AbstractC7295c
        /* renamed from: f */
        public void mo14f(long j) {
        }
    }

    public FlowableFromObservable(Observable<T> gVar) {
        this.f6207b = gVar;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        this.f6207b.mo3717f(new C1158a(bVar));
    }
}
