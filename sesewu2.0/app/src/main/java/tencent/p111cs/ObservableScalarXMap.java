package tencent.p111cs;

import java.util.concurrent.atomic.AtomicInteger;
import tencent.p578rr.AbstractC5236i;
import tencent.p795yr.QueueDisposable;

/* renamed from: tencent.cs.k */
/* loaded from: classes.dex */
public final class ObservableScalarXMap<T> extends AtomicInteger implements QueueDisposable<T>, Runnable {
    private static final long serialVersionUID = 3880992722410194083L;
    public final AbstractC5236i<? super T> observer;
    public final T value;

    public ObservableScalarXMap(AbstractC5236i<? super T> iVar, T t) {
        this.observer = iVar;
        this.value = t;
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        lazySet(3);
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        set(3);
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: g */
    public T mo487g() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.value;
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public boolean mo32h(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return get() == 3;
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return get() != 1;
    }

    @Override // tencent.p795yr.QueueFuseable
    /* renamed from: j */
    public int mo488j(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        lazySet(1);
        return 1;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.observer.mo22d((T) this.value);
            if (get() == 2) {
                lazySet(3);
                this.observer.mo24b();
            }
        }
    }
}
