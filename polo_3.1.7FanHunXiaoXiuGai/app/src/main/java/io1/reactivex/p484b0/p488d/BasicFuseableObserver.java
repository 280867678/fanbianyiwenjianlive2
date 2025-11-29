package io1.reactivex.p484b0.p488d;

import io.reactivex.internal.disposables.DisposableHelper;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p487c.QueueDisposable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.d.a */
/* loaded from: classes2.dex */
public abstract class BasicFuseableObserver<T, R> implements Observer<T>, QueueDisposable<R> {

    /* renamed from: b */
    public final Observer<? super R> f20538b;

    /* renamed from: c */
    public Disposable f20539c;

    /* renamed from: d */
    public QueueDisposable<T> f20540d;

    /* renamed from: e */
    public boolean f20541e;

    /* renamed from: f */
    public int f20542f;

    public BasicFuseableObserver(Observer<? super R> rVar) {
        this.f20538b = rVar;
    }

    /* renamed from: a */
    public void m693a() {
    }

    /* renamed from: a */
    public final void m691a(Throwable th) {
        Exceptions.m440b(th);
        this.f20539c.dispose();
        onError(th);
    }

    /* renamed from: b */
    public boolean m690b() {
        return true;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
        this.f20540d.clear();
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        this.f20539c.dispose();
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20539c.isDisposed();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return this.f20540d.isEmpty();
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        if (!this.f20541e) {
            this.f20541e = true;
            this.f20538b.onComplete();
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        if (this.f20541e) {
            RxJavaPlugins.m586b(th);
            return;
        }
        this.f20541e = true;
        this.f20538b.onError(th);
    }

    @Override // p481f.p482a.Observer
    public final void onSubscribe(Disposable bVar) {
        if (DisposableHelper.validate(this.f20539c, bVar)) {
            this.f20539c = bVar;
            if (bVar instanceof QueueDisposable) {
                this.f20540d = (QueueDisposable) bVar;
            }
            if (m690b()) {
                this.f20538b.onSubscribe(this);
                m693a();
            }
        }
    }

    /* renamed from: a */
    public final int m692a(int i) {
        QueueDisposable<T> fVar = this.f20540d;
        if (fVar == null || (i & 4) != 0) {
            return 0;
        }
        int requestFusion = fVar.requestFusion(i);
        if (requestFusion != 0) {
            this.f20542f = requestFusion;
        }
        return requestFusion;
    }
}
