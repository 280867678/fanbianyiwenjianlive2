package tencent.p143ds;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p733wr.SequentialDisposable;

/* renamed from: tencent.ds.f */
/* loaded from: classes.dex */
public final class SingleSubscribeOn<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<? extends T> f8092a;

    /* renamed from: b */
    public final AbstractC5237j f8093b;

    /* compiled from: SingleSubscribeOn.java */
    /* renamed from: tencent.ds.f$a */
    /* loaded from: classes.dex */
    public static final class RunnableC1671a<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        public final SingleObserver<? super T> downstream;
        public final SingleSource<? extends T> source;
        public final SequentialDisposable task = new SequentialDisposable();

        public RunnableC1671a(SingleObserver<? super T> mVar, SingleSource<? extends T> oVar) {
            this.downstream = mVar;
            this.source = oVar;
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: a */
        public void mo31a(Throwable th) {
            this.downstream.mo31a(th);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: c */
        public void mo30c(Disposable bVar) {
            DisposableHelper.m1733h(this, bVar);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: d */
        public void mo29d(T t) {
            this.downstream.mo29d(t);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this);
            this.task.mo21f();
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.mo3705a(this);
        }
    }

    public SingleSubscribeOn(SingleSource<? extends T> oVar, AbstractC5237j jVar) {
        this.f8092a = oVar;
        this.f8093b = jVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super T> mVar) {
        RunnableC1671a aVar = new RunnableC1671a(mVar, this.f8092a);
        mVar.mo30c(aVar);
        DisposableHelper.m1734g(aVar.task, this.f8093b.mo3716b(aVar));
    }
}
