package tencent.p079bs;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p269hs.SubscriptionHelper;
import tencent.p485or.C4209e;
import tencent.p578rr.Flowable;
import tencent.p578rr.FlowableSubscriber;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.bs.k */
/* loaded from: classes.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T> {

    /* compiled from: FlowableOnBackpressureLatest.java */
    /* renamed from: tencent.bs.k$a */
    /* loaded from: classes.dex */
    public static final class C1159a<T> extends AtomicInteger implements FlowableSubscriber<T>, AbstractC7295c {
        private static final long serialVersionUID = 163080509307634843L;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final AbstractC7294b<? super T> downstream;
        public Throwable error;
        public AbstractC7295c upstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicReference<T> current = new AtomicReference<>();

        public C1159a(AbstractC7294b<? super T> bVar) {
            this.downstream = bVar;
        }

        @Override // tencent.p828zt.AbstractC7294b
        /* renamed from: a */
        public void mo18a(Throwable th) {
            this.error = th;
            this.done = true;
            m9633h();
        }

        @Override // tencent.p828zt.AbstractC7294b
        /* renamed from: b */
        public void mo17b() {
            this.done = true;
            m9633h();
        }

        @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
        /* renamed from: c */
        public void mo16c(AbstractC7295c cVar) {
            if (SubscriptionHelper.m8221h(this.upstream, cVar)) {
                this.upstream = cVar;
                this.downstream.mo16c(this);
                cVar.mo14f(RecyclerView.FOREVER_NS);
            }
        }

        @Override // tencent.p828zt.AbstractC7295c
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.current.lazySet(null);
                }
            }
        }

        @Override // tencent.p828zt.AbstractC7294b
        /* renamed from: d */
        public void mo15d(T t) {
            this.current.lazySet(t);
            m9633h();
        }

        @Override // tencent.p828zt.AbstractC7295c
        /* renamed from: f */
        public void mo14f(long j) {
            if (SubscriptionHelper.m8222g(j)) {
                C4209e.m5278a(this.requested, j);
                m9633h();
            }
        }

        /* renamed from: g */
        public boolean m9634g(boolean z, boolean z2, AbstractC7294b<?> bVar, AtomicReference<T> atomicReference) {
            if (this.cancelled) {
                atomicReference.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (th != null) {
                    atomicReference.lazySet(null);
                    bVar.mo18a(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    bVar.mo17b();
                    return true;
                }
            }
        }

        /* renamed from: h */
        public void m9633h() {
            boolean z;
            if (getAndIncrement() == 0) {
                AbstractC7294b<? super T> bVar = this.downstream;
                AtomicLong atomicLong = this.requested;
                AtomicReference<T> atomicReference = this.current;
                int i = 1;
                do {
                    long j = 0;
                    while (true) {
                        z = false;
                        if (j == atomicLong.get()) {
                            break;
                        }
                        boolean z2 = this.done;
                        Object obj = (T) atomicReference.getAndSet(null);
                        boolean z3 = obj == null;
                        if (!m9634g(z2, z3, bVar, atomicReference)) {
                            if (z3) {
                                break;
                            }
                            bVar.mo15d(obj);
                            j++;
                        } else {
                            return;
                        }
                    }
                    if (j == atomicLong.get()) {
                        boolean z4 = this.done;
                        if (atomicReference.get() == null) {
                            z = true;
                        }
                        if (m9634g(z4, z, bVar, atomicReference)) {
                            return;
                        }
                    }
                    if (j != 0) {
                        C4209e.m5273f(atomicLong, j);
                    }
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }
    }

    public FlowableOnBackpressureLatest(Flowable<T> dVar) {
        super(dVar);
    }

    @Override // tencent.p578rr.Flowable
    /* renamed from: e */
    public void mo3725e(AbstractC7294b<? super T> bVar) {
        this.f6194b.m3726d(new C1159a(bVar));
    }
}
