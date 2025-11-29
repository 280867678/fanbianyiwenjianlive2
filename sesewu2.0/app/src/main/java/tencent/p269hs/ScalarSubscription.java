package tencent.p269hs;

import java.util.concurrent.atomic.AtomicInteger;
import tencent.p795yr.QueueSubscription;
import tencent.p828zt.AbstractC7294b;

/* renamed from: tencent.hs.e */
/* loaded from: classes.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements QueueSubscription<T> {
    private static final long serialVersionUID = -3830916580126663321L;
    public final AbstractC7294b<? super T> subscriber;
    public final T value;

    public ScalarSubscription(AbstractC7294b<? super T> bVar, T t) {
        this.subscriber = bVar;
        this.value = t;
    }

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
        lazySet(2);
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        lazySet(1);
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        if (SubscriptionHelper.m8222g(j) && compareAndSet(0, 1)) {
            AbstractC7294b<? super T> bVar = this.subscriber;
            bVar.mo15d((T) this.value);
            if (get() != 2) {
                bVar.mo17b();
            }
        }
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: g */
    public T mo487g() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public boolean mo32h(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // tencent.p795yr.QueueFuseable
    /* renamed from: j */
    public int mo488j(int i) {
        return i & 1;
    }
}
