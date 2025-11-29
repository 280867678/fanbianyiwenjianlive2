package tencent.p269hs;

import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.hs.c */
/* loaded from: classes.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {
    private static final long serialVersionUID = -2151279923272604993L;
    public final AbstractC7294b<? super T> downstream;
    public T value;

    public DeferredScalarSubscription(AbstractC7294b<? super T> bVar) {
        this.downstream = bVar;
    }

    public void cancel() {
        set(4);
        this.value = null;
    }

    @Override // tencent.p795yr.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public final void mo14f(long j) {
        T t;
        if (SubscriptionHelper.m8222g(j)) {
            do {
                int i = get();
                if ((i & (-2)) == 0) {
                    if (i == 1) {
                        if (compareAndSet(1, 3) && (t = this.value) != null) {
                            this.value = null;
                            AbstractC7294b<? super T> bVar = this.downstream;
                            bVar.mo15d(t);
                            if (get() != 4) {
                                bVar.mo17b();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: g */
    public final T mo487g() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t = this.value;
        this.value = null;
        return t;
    }

    @Override // tencent.p795yr.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // tencent.p795yr.QueueFuseable
    /* renamed from: j */
    public final int mo488j(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }
}
