package tencent.p376lb;

import java.util.Objects;
import tencent.p111cs.C1448l;
import tencent.p111cs.ObservableEmpty;
import tencent.p111cs.ObservableFlatMap;
import tencent.p111cs.ObservableRange;
import tencent.p578rr.Flowable;
import tencent.p578rr.Observable;
import tencent.p578rr.ObservableSource;
import tencent.p702vr.AbstractC5961d;
import tencent.p764xr.ObjectHelper;
import tencent.p795yr.ScalarCallable;

/* compiled from: RetryWhenNetworkException.java */
/* renamed from: tencent.lb.d */
/* loaded from: classes.dex */
public class C3072d implements AbstractC5961d<Observable<? extends Throwable>, ObservableSource<?>> {

    /* compiled from: RetryWhenNetworkException.java */
    /* renamed from: tencent.lb.d$a */
    /* loaded from: classes.dex */
    public class C3073a {

        /* renamed from: a */
        public int f13260a;

        /* renamed from: b */
        public Throwable f13261b;

        public C3073a(C3072d dVar, Throwable th, int i) {
            this.f13260a = i;
            this.f13261b = th;
        }
    }

    @Override // tencent.p702vr.AbstractC5961d
    public ObservableSource<?> apply(Observable<? extends Throwable> gVar) {
        Observable<? extends Throwable> gVar2 = gVar;
        if (1 + 3 <= 2147483647L) {
            ObservableRange iVar = new ObservableRange(1, 4);
            C3071c cVar = new C3071c(this);
            Objects.requireNonNull(gVar2);
            Observable m = Observable.m3718m(gVar2, iVar, cVar);
            RetryWhenNetworkException bVar = new RetryWhenNetworkException(this);
            int i = Flowable.f20054a;
            ObjectHelper.m1188a(Integer.MAX_VALUE, "maxConcurrency");
            ObjectHelper.m1188a(i, "bufferSize");
            if (!(m instanceof ScalarCallable)) {
                return new ObservableFlatMap(m, bVar, false, Integer.MAX_VALUE, i);
            }
            Object call = ((ScalarCallable) m).call();
            if (call == null) {
                return ObservableEmpty.f7074a;
            }
            return new C1448l(call, bVar);
        }
        throw new IllegalArgumentException("Integer overflow");
    }
}
