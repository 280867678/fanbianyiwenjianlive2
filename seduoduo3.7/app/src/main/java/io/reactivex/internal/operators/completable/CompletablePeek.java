package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class CompletablePeek extends Completable {

    /* renamed from: a */
    public final CompletableSource f35799a;

    /* renamed from: b */
    public final Consumer<? super Disposable> f35800b;

    /* renamed from: c */
    public final Consumer<? super Throwable> f35801c;

    /* renamed from: d */
    public final Action f35802d;

    /* renamed from: e */
    public final Action f35803e;

    /* renamed from: f */
    public final Action f35804f;

    /* renamed from: g */
    public final Action f35805g;

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        this.f35799a.mo5750a(new CompletableObserverImplementation(completableObserver));
    }

    /* loaded from: classes2.dex */
    final class CompletableObserverImplementation implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35806a;

        /* renamed from: b */
        public Disposable f35807b;

        public CompletableObserverImplementation(CompletableObserver completableObserver) {
            this.f35806a = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            try {
                CompletablePeek.this.f35800b.accept(disposable);
                if (DisposableHelper.m5618a(this.f35807b, disposable)) {
                    this.f35807b = disposable;
                    this.f35806a.mo4508a(this);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                disposable.mo124a();
                this.f35807b = DisposableHelper.DISPOSED;
                EmptyDisposable.m5608a(th, this.f35806a);
            }
        }

        /* renamed from: b */
        public void m5537b() {
            try {
                CompletablePeek.this.f35804f.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            if (this.f35807b != DisposableHelper.DISPOSED) {
                try {
                    CompletablePeek.this.f35802d.run();
                    CompletablePeek.this.f35803e.run();
                    this.f35806a.mo4503c();
                    m5537b();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35806a.mo4506a(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35807b.mo123d();
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35807b == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            try {
                CompletablePeek.this.f35801c.accept(th);
                CompletablePeek.this.f35803e.run();
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f35806a.mo4506a(th);
            m5537b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            try {
                CompletablePeek.this.f35805g.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            this.f35807b.mo124a();
        }
    }
}
