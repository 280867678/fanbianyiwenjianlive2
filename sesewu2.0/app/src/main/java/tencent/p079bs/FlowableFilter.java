package tencent.p079bs;

import tencent.p238gs.BasicFuseableConditionalSubscriber;
import tencent.p238gs.BasicFuseableSubscriber;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p702vr.AbstractC5962e;
import tencent.p795yr.ConditionalSubscriber;
import tencent.p795yr.QueueSubscription;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.bs.d */
/* loaded from: classes.dex */
public final class FlowableFilter<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final AbstractC5962e<? super T> f6197c;

    /* compiled from: FlowableFilter.java */
    /* renamed from: tencent.bs.d$a */
    /* loaded from: classes.dex */
    public static final class C1152a<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* renamed from: f */
        public final AbstractC5962e<? super T> f6198f;

        public C1152a(ConditionalSubscriber<? super T> aVar, AbstractC5962e<? super T> eVar) {
            super(aVar);
            this.f6198f = eVar;
        }

        @Override // tencent.p828zt.AbstractC7294b
        /* renamed from: d */
        public void mo15d(T t) {
            if (!mo489e(t)) {
                this.f10014b.mo14f(1L);
            }
        }

        @Override // tencent.p795yr.ConditionalSubscriber
        /* renamed from: e */
        public boolean mo489e(T t) {
            if (this.f10016d) {
                return false;
            }
            if (this.f10017e != 0) {
                return this.f10013a.mo489e(null);
            }
            try {
                return this.f6198f.mo2163e(t) && this.f10013a.mo489e(t);
            } catch (Throwable th) {
                C4209e.m5271h(th);
                this.f10014b.cancel();
                mo18a(th);
                return true;
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public T mo487g() {
            QueueSubscription<T> dVar = this.f10015c;
            AbstractC5962e<? super T> eVar = this.f6198f;
            while (true) {
                T g = dVar.mo487g();
                if (g == null) {
                    return null;
                }
                if (eVar.mo2163e(g)) {
                    return g;
                }
                if (this.f10017e == 2) {
                    dVar.mo14f(1L);
                }
            }
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public int mo488j(int i) {
            QueueSubscription<T> dVar = this.f10015c;
            if (dVar == null || (i & 4) != 0) {
                return 0;
            }
            int j = dVar.mo488j(i);
            if (j == 0) {
                return j;
            }
            this.f10017e = j;
            return j;
        }
    }

    /* compiled from: FlowableFilter.java */
    /* renamed from: tencent.bs.d$b */
    /* loaded from: classes.dex */
    public static final class C1153b<T> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {

        /* renamed from: f */
        public final AbstractC5962e<? super T> f6199f;

        public C1153b(AbstractC7294b<? super T> bVar, AbstractC5962e<? super T> eVar) {
            super(bVar);
            this.f6199f = eVar;
        }

        @Override // tencent.p828zt.AbstractC7294b
        /* renamed from: d */
        public void mo15d(T t) {
            if (!mo489e(t)) {
                this.f10019b.mo14f(1L);
            }
        }

        @Override // tencent.p795yr.ConditionalSubscriber
        /* renamed from: e */
        public boolean mo489e(T t) {
            if (this.f10021d) {
                return false;
            }
            if (this.f10022e != 0) {
                this.f10018a.mo15d(null);
                return true;
            }
            try {
                boolean e = this.f6199f.mo2163e(t);
                if (e) {
                    this.f10018a.mo15d(t);
                }
                return e;
            } catch (Throwable th) {
                C4209e.m5271h(th);
                this.f10019b.cancel();
                mo18a(th);
                return true;
            }
        }

        @Override // tencent.p795yr.SimpleQueue
        /* renamed from: g */
        public T mo487g() {
            QueueSubscription<T> dVar = this.f10020c;
            AbstractC5962e<? super T> eVar = this.f6199f;
            while (true) {
                T g = dVar.mo487g();
                if (g == null) {
                    return null;
                }
                if (eVar.mo2163e(g)) {
                    return g;
                }
                if (this.f10022e == 2) {
                    dVar.mo14f(1L);
                }
            }
        }

        @Override // tencent.p795yr.QueueFuseable
        /* renamed from: j */
        public int mo488j(int i) {
            QueueSubscription<T> dVar = this.f10020c;
            if (dVar == null || (i & 4) != 0) {
                return 0;
            }
            int j = dVar.mo488j(i);
            if (j == 0) {
                return j;
            }
            this.f10022e = j;
            return j;
        }
    }

    public FlowableFilter(Flowable<T> dVar, AbstractC5962e<? super T> eVar) {
        super(dVar);
        this.f6197c = eVar;
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        if (bVar instanceof ConditionalSubscriber) {
            this.f6194b.m3726d(new C1152a((ConditionalSubscriber) bVar, this.f6197c));
        } else {
            this.f6194b.m3726d(new C1153b(bVar, this.f6197c));
        }
    }
}
