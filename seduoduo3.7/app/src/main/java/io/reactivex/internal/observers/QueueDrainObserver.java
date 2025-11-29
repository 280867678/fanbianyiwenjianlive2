package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;

/* loaded from: classes2.dex */
public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V> {

    /* renamed from: b */
    public final Observer<? super V> f35664b;

    /* renamed from: c */
    public final SimplePlainQueue<U> f35665c;

    /* renamed from: d */
    public volatile boolean f35666d;

    /* renamed from: e */
    public volatile boolean f35667e;

    /* renamed from: f */
    public Throwable f35668f;

    public QueueDrainObserver(Observer<? super V> observer, SimplePlainQueue<U> simplePlainQueue) {
        this.f35664b = observer;
        this.f35665c = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* renamed from: a */
    public void mo4649a(Observer<? super V> observer, U u) {
    }

    /* renamed from: a */
    public final void m5557a(U u, boolean z, Disposable disposable) {
        Observer<? super V> observer = this.f35664b;
        SimplePlainQueue<U> simplePlainQueue = this.f35665c;
        if (this.f35669a.get() != 0 || !this.f35669a.compareAndSet(0, 1)) {
            simplePlainQueue.offer(u);
            if (!m5555e()) {
                return;
            }
        } else {
            mo4649a(observer, u);
            if (mo4650a(-1) == 0) {
                return;
            }
        }
        QueueDrainHelper.m4631a(simplePlainQueue, observer, z, disposable, this);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* renamed from: b */
    public final boolean mo4648b() {
        return this.f35666d;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean done() {
        return this.f35667e;
    }

    /* renamed from: e */
    public final boolean m5555e() {
        return this.f35669a.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final Throwable error() {
        return this.f35668f;
    }

    /* renamed from: f */
    public final boolean m5554f() {
        return this.f35669a.get() == 0 && this.f35669a.compareAndSet(0, 1);
    }

    /* renamed from: b */
    public final void m5556b(U u, boolean z, Disposable disposable) {
        Observer<? super V> observer = this.f35664b;
        SimplePlainQueue<U> simplePlainQueue = this.f35665c;
        if (this.f35669a.get() != 0 || !this.f35669a.compareAndSet(0, 1)) {
            simplePlainQueue.offer(u);
            if (!m5555e()) {
                return;
            }
        } else if (simplePlainQueue.isEmpty()) {
            mo4649a(observer, u);
            if (mo4650a(-1) == 0) {
                return;
            }
        } else {
            simplePlainQueue.offer(u);
        }
        QueueDrainHelper.m4631a(simplePlainQueue, observer, z, disposable, this);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    /* renamed from: a */
    public final int mo4650a(int i) {
        return this.f35669a.addAndGet(i);
    }
}
