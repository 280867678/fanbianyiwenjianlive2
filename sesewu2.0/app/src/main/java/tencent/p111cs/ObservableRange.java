package tencent.p111cs;

import tencent.p578rr.AbstractC5236i;
import tencent.p578rr.Observable;
import tencent.p826zr.BasicIntQueueDisposable;

/* renamed from: tencent.cs.i */
/* loaded from: classes.dex */
public final class ObservableRange extends Observable<Integer> {

    /* renamed from: a */
    public final int f7092a;

    /* renamed from: b */
    public final long f7093b;

    /* compiled from: ObservableRange.java */
    /* renamed from: tencent.cs.i$a */
    /* loaded from: classes.dex */
    public static final class C1445a extends BasicIntQueueDisposable<Integer> {
        private static final long serialVersionUID = 396518478098735504L;
        public final AbstractC5236i<? super Integer> downstream;
        public final long end;
        public boolean fused;
        public long index;

        public C1445a(AbstractC5236i<? super Integer> iVar, long j, long j2) {
            this.downstream = iVar;
            this.index = j;
            this.end = j2;
        }

        @Override // tencent.p795yr.SimpleQueue
        public void clear() {
            this.index = this.end;
            lazySet(1);
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: f */
        public void mo21f() {
            set(1);
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public Object mo487g() {
            long j = this.index;
            if (j != this.end) {
                this.index = 1 + j;
                return Integer.valueOf((int) j);
            }
            lazySet(1);
            return null;
        }

        @Override // tencent.p640tr.Disposable
        /* renamed from: i */
        public boolean mo20i() {
            return get() != 0;
        }

        @Override // tencent.p795yr.SimpleQueue
        public boolean isEmpty() {
            return this.index == this.end;
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public int mo488j(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.fused = true;
            return 1;
        }
    }

    public ObservableRange(int i, int i2) {
        this.f7092a = i;
        this.f7093b = i + i2;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super Integer> iVar) {
        C1445a aVar = new C1445a(iVar, this.f7092a, this.f7093b);
        iVar.mo23c(aVar);
        if (!aVar.fused) {
            AbstractC5236i<? super Integer> iVar2 = aVar.downstream;
            long j = aVar.end;
            for (long j2 = aVar.index; j2 != j && aVar.get() == 0; j2++) {
                iVar2.mo22d(Integer.valueOf((int) j2));
            }
            if (aVar.get() == 0) {
                aVar.lazySet(1);
                iVar2.mo24b();
            }
        }
    }
}
