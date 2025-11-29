package tencent.p079bs;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p175es.SpscArrayQueue;
import tencent.p269hs.SubscriptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.FlowableSubscriber;
import tencent.p640tr.Disposable;
import tencent.p671ur.MissingBackpressureException;
import tencent.p795yr.QueueSubscription;
import tencent.p795yr.SimpleQueue;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.bs.e */
/* loaded from: classes.dex */
public final class FlowableFlatMap<T, U> extends AtomicReference<AbstractC7295c> implements FlowableSubscriber<U>, Disposable {
    private static final long serialVersionUID = -4606175640614850599L;
    public final int bufferSize;
    public volatile boolean done;
    public int fusionMode;

    /* renamed from: id */
    public final long f6200id;
    public final int limit;
    public final C1154f<T, U> parent;
    public long produced;
    public volatile SimpleQueue<U> queue;

    public FlowableFlatMap(C1154f<T, U> fVar, long j) {
        this.f6200id = j;
        this.parent = fVar;
        int i = fVar.bufferSize;
        this.bufferSize = i;
        this.limit = i >> 2;
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        lazySet(SubscriptionHelper.CANCELLED);
        C1154f<T, U> fVar = this.parent;
        if (fVar.errs.m8071a(th)) {
            this.done = true;
            if (!fVar.delayErrors) {
                fVar.upstream.cancel();
                for (FlowableFlatMap<?, ?> eVar : fVar.subscribers.getAndSet(C1154f.f6202b)) {
                    SubscriptionHelper.m8224a(eVar);
                }
            }
            fVar.m9640h();
            return;
        }
        RxJavaPlugins.m7678m(th);
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public void mo17b() {
        this.done = true;
        this.parent.m9640h();
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public void mo16c(AbstractC7295c cVar) {
        if (SubscriptionHelper.m8223b(this, cVar)) {
            if (cVar instanceof QueueSubscription) {
                QueueSubscription dVar = (QueueSubscription) cVar;
                int j = dVar.mo488j(7);
                if (j == 1) {
                    this.fusionMode = j;
                    this.queue = dVar;
                    this.done = true;
                    this.parent.m9640h();
                    return;
                } else if (j == 2) {
                    this.fusionMode = j;
                    this.queue = dVar;
                }
            }
            cVar.mo14f(this.bufferSize);
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: d */
    public void mo15d(U u) {
        if (this.fusionMode != 2) {
            C1154f<T, U> fVar = this.parent;
            if (fVar.get() != 0 || !fVar.compareAndSet(0, 1)) {
                SimpleQueue gVar = this.queue;
                if (gVar == null) {
                    gVar = new SpscArrayQueue(fVar.bufferSize);
                    this.queue = gVar;
                }
                if (!gVar.mo32h(u)) {
                    fVar.mo18a(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (fVar.getAndIncrement() != 0) {
                    return;
                }
            } else {
                long j = fVar.requested.get();
                SimpleQueue gVar2 = this.queue;
                if (j == 0 || (gVar2 != null && !gVar2.isEmpty())) {
                    if (gVar2 == null && (gVar2 = this.queue) == null) {
                        gVar2 = new SpscArrayQueue(fVar.bufferSize);
                        this.queue = gVar2;
                    }
                    if (!gVar2.mo32h(u)) {
                        fVar.mo18a(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    fVar.downstream.mo15d(u);
                    if (j != RecyclerView.FOREVER_NS) {
                        fVar.requested.decrementAndGet();
                    }
                    m9642g(1L);
                }
                if (fVar.decrementAndGet() == 0) {
                    return;
                }
            }
            fVar.m9639i();
            return;
        }
        this.parent.m9640h();
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        SubscriptionHelper.m8224a(this);
    }

    /* renamed from: g */
    public void m9642g(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 >= this.limit) {
                this.produced = 0L;
                get().mo14f(j2);
                return;
            }
            this.produced = j2;
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return get() == SubscriptionHelper.CANCELLED;
    }
}
