package tencent.p143ds;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p211g1.RxRoom;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.Single;
import tencent.p578rr.SingleEmitter;
import tencent.p578rr.SingleObserver;
import tencent.p578rr.SingleOnSubscribe;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.ds.a */
/* loaded from: classes.dex */
public final class SingleCreate<T> extends Single<T> {

    /* renamed from: a */
    public final SingleOnSubscribe<T> f8082a;

    /* compiled from: SingleCreate.java */
    /* renamed from: tencent.ds.a$a */
    /* loaded from: classes.dex */
    public static final class C1668a<T> extends AtomicReference<Disposable> implements SingleEmitter<T>, Disposable {
        private static final long serialVersionUID = -2467358622224974244L;
        public final SingleObserver<? super T> downstream;

        public C1668a(SingleObserver<? super T> mVar) {
            this.downstream = mVar;
        }

        /* renamed from: a */
        public boolean m9022a(Throwable th) {
            Disposable andSet;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            Disposable bVar = get();
            DisposableHelper bVar2 = DisposableHelper.DISPOSED;
            if (bVar == bVar2 || (andSet = getAndSet(bVar2)) == bVar2) {
                return false;
            }
            try {
                this.downstream.mo31a(th);
            } finally {
                if (andSet != null) {
                    andSet.mo21f();
                }
            }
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

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", C1668a.class.getSimpleName(), super.toString());
        }
    }

    public SingleCreate(SingleOnSubscribe<T> nVar) {
        this.f8082a = nVar;
    }

    @Override // tencent.p578rr.Single
    /* renamed from: g */
    public void mo3708g(SingleObserver<? super T> mVar) {
        C1668a aVar = new C1668a(mVar);
        mVar.mo30c(aVar);
        try {
            ((RxRoom.C2085a) this.f8082a).m8499a(aVar);
        } catch (Throwable th) {
            C4209e.m5271h(th);
            if (!aVar.m9022a(th)) {
                RxJavaPlugins.m7678m(th);
            }
        }
    }
}
