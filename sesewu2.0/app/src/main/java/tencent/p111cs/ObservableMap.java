package tencent.p111cs;

import java.util.Objects;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.ObservableSource;
import tencent.p702vr.AbstractC5961d;
import tencent.p795yr.QueueDisposable;
import tencent.p826zr.BasicFuseableObserver;

/* renamed from: tencent.cs.g */
/* loaded from: classes.dex */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final AbstractC5961d<? super T, ? extends U> f7087b;

    /* compiled from: ObservableMap.java */
    /* renamed from: tencent.cs.g$a */
    /* loaded from: classes.dex */
    public static final class C1443a<T, U> extends BasicFuseableObserver<T, U> {

        /* renamed from: f */
        public final AbstractC5961d<? super T, ? extends U> f7088f;

        public C1443a(AbstractC5236i<? super U> iVar, AbstractC5961d<? super T, ? extends U> dVar) {
            super(iVar);
            this.f7088f = dVar;
        }

        @Override // tencent.p578rr.AbstractC5236i
        /* renamed from: d */
        public void mo22d(T t) {
            if (!this.f27618d) {
                if (this.f27619e != 0) {
                    this.f27615a.mo22d(null);
                    return;
                }
                try {
                    U apply = this.f7088f.apply(t);
                    Objects.requireNonNull(apply, "The mapper function returned a null value.");
                    this.f27615a.mo22d(apply);
                } catch (Throwable th) {
                    C4209e.m5271h(th);
                    this.f27616b.mo21f();
                    mo25a(th);
                }
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public U mo487g() {
            T g = this.f27617c.mo487g();
            if (g == null) {
                return null;
            }
            U apply = this.f7088f.apply(g);
            Objects.requireNonNull(apply, "The mapper function returned a null value.");
            return apply;
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public int mo488j(int i) {
            QueueDisposable<T> bVar = this.f27617c;
            if (bVar == null || (i & 4) != 0) {
                return 0;
            }
            int j = bVar.mo488j(i);
            if (j == 0) {
                return j;
            }
            this.f27619e = j;
            return j;
        }
    }

    public ObservableMap(ObservableSource<T> hVar, AbstractC5961d<? super T, ? extends U> dVar) {
        super(hVar);
        this.f7087b = dVar;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super U> iVar) {
        this.f7073a.mo3717f(new C1443a(iVar, this.f7087b));
    }
}
