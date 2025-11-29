package io1.reactivex.p484b0.p488d;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;

/* renamed from: f.a.b0.d.c */
/* loaded from: classes2.dex */
public final class DisposableLambdaObserver<T> implements Observer<T>, Disposable {

    /* renamed from: b */
    public final Observer<? super T> f20543b;

    /* renamed from: c */
    public final Consumer<? super Disposable> f20544c;

    /* renamed from: d */
    public final Action f20545d;

    /* renamed from: e */
    public Disposable f20546e;

    public DisposableLambdaObserver(Observer<? super T> rVar, Consumer<? super Disposable> eVar, Action aVar) {
        this.f20543b = rVar;
        this.f20544c = eVar;
        this.f20545d = aVar;
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        Disposable bVar = this.f20546e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f20546e = disposableHelper;
            try {
                this.f20545d.run();
            } catch (Throwable th) {
                Exceptions.m440b(th);
                RxJavaPlugins.m586b(th);
            }
            bVar.dispose();
        }
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this.f20546e.isDisposed();
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        Disposable bVar = this.f20546e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f20546e = disposableHelper;
            this.f20543b.onComplete();
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        Disposable bVar = this.f20546e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f20546e = disposableHelper;
            this.f20543b.onError(th);
            return;
        }
        RxJavaPlugins.m586b(th);
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        this.f20543b.onNext(t);
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        try {
            this.f20544c.accept(bVar);
            if (DisposableHelper.validate(this.f20546e, bVar)) {
                this.f20546e = bVar;
                this.f20543b.onSubscribe(this);
            }
        } catch (Throwable th) {
            Exceptions.m440b(th);
            bVar.dispose();
            this.f20546e = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.f20543b);
        }
    }
}
