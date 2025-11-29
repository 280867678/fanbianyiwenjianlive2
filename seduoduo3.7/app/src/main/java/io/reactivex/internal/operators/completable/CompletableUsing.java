package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableUsing<R> extends Completable {

    /* renamed from: a */
    public final Callable<R> f35847a;

    /* renamed from: b */
    public final Function<? super R, ? extends CompletableSource> f35848b;

    /* renamed from: c */
    public final Consumer<? super R> f35849c;

    /* renamed from: d */
    public final boolean f35850d;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        try {
            R call = this.f35847a.call();
            try {
                CompletableSource apply = this.f35848b.apply(call);
                ObjectHelper.m5573a(apply, "The completableFunction returned a null CompletableSource");
                apply.mo5750a(new UsingObserver(completableObserver, call, this.f35849c, this.f35850d));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (this.f35850d) {
                    try {
                        this.f35849c.accept(call);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        EmptyDisposable.m5608a(new CompositeException(th, th2), completableObserver);
                        return;
                    }
                }
                EmptyDisposable.m5608a(th, completableObserver);
                if (!this.f35850d) {
                    try {
                        this.f35849c.accept(call);
                    } catch (Throwable th3) {
                        Exceptions.m5628b(th3);
                        RxJavaPlugins.m4582b(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            Exceptions.m5628b(th4);
            EmptyDisposable.m5608a(th4, completableObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class UsingObserver<R> extends AtomicReference<Object> implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35851a;

        /* renamed from: b */
        public final Consumer<? super R> f35852b;

        /* renamed from: c */
        public final boolean f35853c;

        /* renamed from: d */
        public Disposable f35854d;

        public UsingObserver(CompletableObserver completableObserver, R r, Consumer<? super R> consumer, boolean z) {
            super(r);
            this.f35851a = completableObserver;
            this.f35852b = consumer;
            this.f35853c = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35854d.mo124a();
            this.f35854d = DisposableHelper.DISPOSED;
            m5533b();
        }

        /* renamed from: b */
        public void m5533b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f35852b.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35854d = DisposableHelper.DISPOSED;
            if (this.f35853c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f35852b.accept(andSet);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f35851a.mo4506a(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f35851a.mo4503c();
            if (!this.f35853c) {
                m5533b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35854d.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f35854d, disposable)) {
                this.f35854d = disposable;
                this.f35851a.mo4508a(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            this.f35854d = DisposableHelper.DISPOSED;
            if (this.f35853c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f35852b.accept(andSet);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        th = new CompositeException(th, th2);
                    }
                } else {
                    return;
                }
            }
            this.f35851a.mo4506a(th);
            if (!this.f35853c) {
                m5533b();
            }
        }
    }
}
