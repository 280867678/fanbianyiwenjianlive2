package tencent.p143ds;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p578rr.AbstractC5237j;
import tencent.p578rr.Single;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.ds.e */
/* loaded from: classes.dex */
public final class SingleObserveOn<T> extends Single<T> {

    /* renamed from: a */
    public final SingleSource<T> f8090a;

    /* renamed from: b */
    public final AbstractC5237j f8091b;

    /* compiled from: SingleObserveOn.java */
    /* renamed from: tencent.ds.e$a */
    /* loaded from: classes.dex */
    public static final class RunnableC1670a<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        public final SingleObserver<? super T> downstream;
        public Throwable error;
        public final AbstractC5237j scheduler;
        public T value;

        public RunnableC1670a(SingleObserver<? super T> mVar, AbstractC5237j jVar) {
            this.downstream = mVar;
            this.scheduler = jVar;
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: a */
        public void mo31a(Throwable th) {
            this.error = th;
            DisposableHelper.m1734g(this, this.scheduler.mo3716b(this));
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: c */
        public void mo30c(Disposable bVar) {
            if (DisposableHelper.m1733h(this, bVar)) {
                this.downstream.mo30c(this);
            }
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: d */
        public void mo29d(T t) {
            this.value = t;
            DisposableHelper.m1734g(this, this.scheduler.mo3716b(this));
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            DisposableHelper.m1736a(this);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return DisposableHelper.m1735b(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.downstream.mo31a(th);
            } else {
                this.downstream.mo29d((T) this.value);
            }
        }
    }

    public SingleObserveOn(SingleSource<T> oVar, AbstractC5237j jVar) {
        this.f8090a = oVar;
        this.f8091b = jVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super T> mVar) {
        this.f8090a.mo3705a(new RunnableC1670a(mVar, this.f8091b));
    }
}
