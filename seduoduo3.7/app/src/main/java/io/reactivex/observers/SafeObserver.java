package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class SafeObserver<T> implements Observer<T>, Disposable {

    /* renamed from: a */
    public final Observer<? super T> f39868a;

    /* renamed from: b */
    public Disposable f39869b;

    /* renamed from: c */
    public boolean f39870c;

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(@NonNull Disposable disposable) {
        if (DisposableHelper.m5618a(this.f39869b, disposable)) {
            this.f39869b = disposable;
            try {
                this.f39868a.mo119a((Disposable) this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f39870c = true;
                try {
                    disposable.mo124a();
                    RxJavaPlugins.m4582b(th);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    RxJavaPlugins.m4582b(new CompositeException(th, th2));
                }
            }
        }
    }

    /* renamed from: b */
    public void m4612b() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f39868a.mo119a((Disposable) EmptyDisposable.INSTANCE);
            try {
                this.f39868a.mo117a((Throwable) nullPointerException);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (!this.f39870c) {
            this.f39870c = true;
            if (this.f39869b == null) {
                m4612b();
                return;
            }
            try {
                this.f39868a.mo115c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f39869b.mo123d();
    }

    /* renamed from: e */
    public void m4611e() {
        this.f39870c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f39868a.mo119a((Disposable) EmptyDisposable.INSTANCE);
            try {
                this.f39868a.mo117a((Throwable) nullPointerException);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        this.f39869b.mo124a();
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(@NonNull T t) {
        if (!this.f39870c) {
            if (this.f39869b == null) {
                m4611e();
            } else if (t == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f39869b.mo124a();
                    mo117a((Throwable) nullPointerException);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo117a((Throwable) new CompositeException(nullPointerException, th));
                }
            } else {
                try {
                    this.f39868a.mo118a((Observer<? super T>) t);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    try {
                        this.f39869b.mo124a();
                        mo117a(th2);
                    } catch (Throwable th3) {
                        Exceptions.m5628b(th3);
                        mo117a((Throwable) new CompositeException(th2, th3));
                    }
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(@NonNull Throwable th) {
        if (this.f39870c) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39870c = true;
        if (this.f39869b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f39868a.mo119a((Disposable) EmptyDisposable.INSTANCE);
                try {
                    this.f39868a.mo117a((Throwable) new CompositeException(th, nullPointerException));
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    RxJavaPlugins.m4582b(new CompositeException(th, nullPointerException, th2));
                }
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(new CompositeException(th, nullPointerException, th3));
            }
        } else {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f39868a.mo117a(th);
            } catch (Throwable th4) {
                Exceptions.m5628b(th4);
                RxJavaPlugins.m4582b(new CompositeException(th, th4));
            }
        }
    }
}
