package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final InnerQueuedObserverSupport<T> f35655a;

    /* renamed from: b */
    public final int f35656b;

    /* renamed from: c */
    public SimpleQueue<T> f35657c;

    /* renamed from: d */
    public volatile boolean f35658d;

    /* renamed from: e */
    public int f35659e;

    public InnerQueuedObserver(InnerQueuedObserverSupport<T> innerQueuedObserverSupport, int i) {
        this.f35655a = innerQueuedObserverSupport;
        this.f35656b = i;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (DisposableHelper.m5613c(this, disposable)) {
            if (disposable instanceof QueueDisposable) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int a = queueDisposable.mo4461a(3);
                if (a == 1) {
                    this.f35659e = a;
                    this.f35657c = queueDisposable;
                    this.f35658d = true;
                    this.f35655a.mo5096a(this);
                    return;
                } else if (a == 2) {
                    this.f35659e = a;
                    this.f35657c = queueDisposable;
                    return;
                }
            }
            this.f35657c = QueueDrainHelper.m4634a(-this.f35656b);
        }
    }

    /* renamed from: b */
    public boolean m5560b() {
        return this.f35658d;
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        this.f35655a.mo5096a(this);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return DisposableHelper.m5619a(get());
    }

    /* renamed from: e */
    public SimpleQueue<T> m5559e() {
        return this.f35657c;
    }

    /* renamed from: f */
    public void m5558f() {
        this.f35658d = true;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (this.f35659e == 0) {
            this.f35655a.mo5095a((InnerQueuedObserver<InnerQueuedObserver<T>>) this, (InnerQueuedObserver<T>) t);
        } else {
            this.f35655a.mo5093b();
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f35655a.mo5094a((InnerQueuedObserver) this, th);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
