package tencent.p211g1;

import java.util.concurrent.Callable;
import tencent.p143ds.SingleCreate;
import tencent.p578rr.Single;
import tencent.p578rr.SingleEmitter;
import tencent.p578rr.SingleOnSubscribe;
import tencent.p640tr.Disposable;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.g1.k */
/* loaded from: classes.dex */
public class RxRoom {

    /* compiled from: RxRoom.java */
    /* renamed from: tencent.g1.k$a */
    /* loaded from: classes.dex */
    public class C2085a implements SingleOnSubscribe<T> {

        /* renamed from: a */
        public final /* synthetic */ Callable f9569a;

        public C2085a(Callable callable) {
            this.f9569a = callable;
        }

        /* renamed from: a */
        public void m8499a(SingleEmitter<T> lVar) {
            Disposable andSet;
            try {
                Object call = this.f9569a.call();
                SingleCreate.C1668a aVar = (SingleCreate.C1668a) lVar;
                Disposable bVar = aVar.get();
                DisposableHelper bVar2 = DisposableHelper.DISPOSED;
                if (bVar != bVar2 && (andSet = aVar.getAndSet(bVar2)) != bVar2) {
                    if (call == null) {
                        aVar.downstream.mo31a(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        aVar.downstream.mo29d(call);
                    }
                    if (andSet != null) {
                        andSet.mo21f();
                    }
                }
            } catch (EmptyResultSetException e) {
                ((SingleCreate.C1668a) lVar).m9022a(e);
            }
        }
    }

    /* renamed from: a */
    public static <T> Single<T> m8500a(Callable<T> callable) {
        return new SingleCreate(new C2085a(callable));
    }
}
