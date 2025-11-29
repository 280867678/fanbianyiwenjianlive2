package tencent.p143ds;

import tencent.p269hs.DeferredScalarSubscription;
import tencent.p578rr.Flowable;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleSource;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.ds.g */
/* loaded from: classes.dex */
public final class SingleToFlowable<T> extends Flowable<T> {

    /* renamed from: b */
    public final SingleSource<? extends T> f8094b;

    /* compiled from: SingleToFlowable.java */
    /* renamed from: tencent.ds.g$a */
    /* loaded from: classes.dex */
    public static final class C1672a<T> extends DeferredScalarSubscription<T> implements SingleObserver<T> {
        private static final long serialVersionUID = 187782011903685568L;
        public Disposable upstream;

        public C1672a(AbstractC7294b<? super T> bVar) {
            super(bVar);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: a */
        public void mo31a(Throwable th) {
            this.downstream.mo18a(th);
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: c */
        public void mo30c(Disposable bVar) {
            if (DisposableHelper.m1732j(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.mo16c(this);
            }
        }

        @Override // tencent.p269hs.DeferredScalarSubscription, tencent.p828zt.AbstractC7295c
        public void cancel() {
            super.cancel();
            this.upstream.mo21f();
        }

        @Override // tencent.p578rr.SingleObserver
        /* renamed from: d */
        public void mo29d(T t) {
            int i = get();
            while (i != 8) {
                if ((i & (-3)) == 0) {
                    if (i == 2) {
                        lazySet(3);
                        AbstractC7294b<? super T> bVar = this.downstream;
                        bVar.mo15d(t);
                        if (get() != 4) {
                            bVar.mo17b();
                            return;
                        }
                        return;
                    }
                    this.value = t;
                    if (!compareAndSet(0, 1)) {
                        i = get();
                        if (i == 4) {
                            this.value = null;
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.value = t;
            lazySet(16);
            AbstractC7294b<? super T> bVar2 = this.downstream;
            bVar2.mo15d(t);
            if (get() != 4) {
                bVar2.mo17b();
            }
        }
    }

    public SingleToFlowable(SingleSource<? extends T> oVar) {
        this.f8094b = oVar;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        this.f8094b.mo3705a(new C1672a(bVar));
    }
}
