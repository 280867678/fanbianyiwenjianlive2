package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public abstract class BasicFuseableObserver<T, R> implements Observer<T>, QueueDisposable<R> {

    /* renamed from: a */
    public final Observer<? super R> f35618a;

    /* renamed from: b */
    public Disposable f35619b;

    /* renamed from: c */
    public QueueDisposable<T> f35620c;

    /* renamed from: d */
    public boolean f35621d;

    /* renamed from: e */
    public int f35622e;

    public BasicFuseableObserver(Observer<? super R> observer) {
        this.f35618a = observer;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public final void mo119a(Disposable disposable) {
        if (DisposableHelper.m5618a(this.f35619b, disposable)) {
            this.f35619b = disposable;
            if (disposable instanceof QueueDisposable) {
                this.f35620c = (QueueDisposable) disposable;
            }
            if (m5569e()) {
                this.f35618a.mo119a((Disposable) this);
                m5572b();
            }
        }
    }

    /* renamed from: b */
    public void m5572b() {
    }

    /* renamed from: b */
    public final void m5570b(Throwable th) {
        Exceptions.m5628b(th);
        this.f35619b.mo124a();
        mo117a(th);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f35621d) {
            this.f35621d = true;
            this.f35618a.mo115c();
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.f35620c.clear();
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f35619b.mo123d();
    }

    /* renamed from: e */
    public boolean m5569e() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f35620c.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    /* renamed from: b */
    public final int m5571b(int i) {
        QueueDisposable<T> queueDisposable = this.f35620c;
        if (queueDisposable == null || (i & 4) != 0) {
            return 0;
        }
        int a = queueDisposable.mo4461a(i);
        if (a != 0) {
            this.f35622e = a;
        }
        return a;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        if (this.f35621d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f35621d = true;
        this.f35618a.mo117a(th);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        this.f35619b.mo124a();
    }
}
