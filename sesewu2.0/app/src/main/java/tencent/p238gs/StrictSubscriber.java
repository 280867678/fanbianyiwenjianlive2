package tencent.p238gs;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p269hs.SubscriptionHelper;
import tencent.p300is.AtomicThrowable;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.FlowableSubscriber;
import tencent.p583s1.outline;
import tencent.p828zt.AbstractC7294b;
import tencent.p828zt.AbstractC7295c;

/* renamed from: tencent.gs.d */
/* loaded from: classes.dex */
public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, AbstractC7295c {
    private static final long serialVersionUID = -4945028590049415624L;
    public volatile boolean done;
    public final AbstractC7294b<? super T> downstream;
    public final AtomicThrowable error = new AtomicThrowable();
    public final AtomicLong requested = new AtomicLong();
    public final AtomicReference<AbstractC7295c> upstream = new AtomicReference<>();
    public final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(AbstractC7294b<? super T> bVar) {
        this.downstream = bVar;
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: a */
    public void mo18a(Throwable th) {
        this.done = true;
        AbstractC7294b<? super T> bVar = this.downstream;
        AtomicThrowable bVar2 = this.error;
        if (!bVar2.m8071a(th)) {
            RxJavaPlugins.m7678m(th);
        } else if (getAndIncrement() == 0) {
            bVar.mo18a(bVar2.m8070b());
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: b */
    public void mo17b() {
        this.done = true;
        AbstractC7294b<? super T> bVar = this.downstream;
        AtomicThrowable bVar2 = this.error;
        if (getAndIncrement() == 0) {
            Throwable b = bVar2.m8070b();
            if (b != null) {
                bVar.mo18a(b);
            } else {
                bVar.mo17b();
            }
        }
    }

    @Override // tencent.p578rr.FlowableSubscriber, tencent.p828zt.AbstractC7294b
    /* renamed from: c */
    public void mo16c(AbstractC7295c cVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.mo16c(this);
            AtomicReference<AbstractC7295c> atomicReference = this.upstream;
            AtomicLong atomicLong = this.requested;
            if (SubscriptionHelper.m8223b(atomicReference, cVar)) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar.mo14f(andSet);
                    return;
                }
                return;
            }
            return;
        }
        cVar.cancel();
        cancel();
        mo18a(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.m8224a(this.upstream);
        }
    }

    @Override // tencent.p828zt.AbstractC7294b
    /* renamed from: d */
    public void mo15d(T t) {
        AbstractC7294b<? super T> bVar = this.downstream;
        AtomicThrowable bVar2 = this.error;
        if (get() == 0 && compareAndSet(0, 1)) {
            bVar.mo15d(t);
            if (decrementAndGet() != 0) {
                Throwable b = bVar2.m8070b();
                if (b != null) {
                    bVar.mo18a(b);
                } else {
                    bVar.mo17b();
                }
            }
        }
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        if (j <= 0) {
            cancel();
            mo18a(new IllegalArgumentException(outline.m3665A("§3.9 violated: positive request amount required but it was ", j)));
            return;
        }
        AtomicReference<AbstractC7295c> atomicReference = this.upstream;
        AtomicLong atomicLong = this.requested;
        AbstractC7295c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.mo14f(j);
        } else if (SubscriptionHelper.m8222g(j)) {
            C4209e.m5278a(atomicLong, j);
            AbstractC7295c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.mo14f(andSet);
                }
            }
        }
    }
}
