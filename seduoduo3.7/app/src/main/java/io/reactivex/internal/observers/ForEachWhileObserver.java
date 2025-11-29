package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final Predicate<? super T> f35645a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f35646b;

    /* renamed from: c */
    public final Action f35647c;

    /* renamed from: d */
    public boolean f35648d;

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        DisposableHelper.m5613c(this, disposable);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f35648d) {
            this.f35648d = true;
            try {
                this.f35647c.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return DisposableHelper.m5619a(get());
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        if (!this.f35648d) {
            try {
                if (!this.f35645a.test(t)) {
                    mo124a();
                    mo115c();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo124a();
                mo117a(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        if (this.f35648d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f35648d = true;
        try {
            this.f35646b.accept(th);
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        DisposableHelper.m5617a((AtomicReference<Disposable>) this);
    }
}
