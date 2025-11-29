package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class DisposableLambdaObserver<T> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final Observer<? super T> f35641a;

    /* renamed from: b */
    public final Consumer<? super Disposable> f35642b;

    /* renamed from: c */
    public final Action f35643c;

    /* renamed from: d */
    public Disposable f35644d;

    public DisposableLambdaObserver(Observer<? super T> observer, Consumer<? super Disposable> consumer, Action action) {
        this.f35641a = observer;
        this.f35642b = consumer;
        this.f35643c = action;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        try {
            this.f35642b.accept(disposable);
            if (DisposableHelper.m5618a(this.f35644d, disposable)) {
                this.f35644d = disposable;
                this.f35641a.mo119a((Disposable) this);
            }
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            disposable.mo124a();
            this.f35644d = DisposableHelper.DISPOSED;
            EmptyDisposable.m5606a(th, this.f35641a);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        Disposable disposable = this.f35644d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.f35644d = disposableHelper;
            this.f35641a.mo115c();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f35644d.mo123d();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        this.f35641a.mo118a((Observer<? super T>) t);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        Disposable disposable = this.f35644d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.f35644d = disposableHelper;
            this.f35641a.mo117a(th);
            return;
        }
        RxJavaPlugins.m4582b(th);
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        Disposable disposable = this.f35644d;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.f35644d = disposableHelper;
            try {
                this.f35643c.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            disposable.mo124a();
        }
    }
}
