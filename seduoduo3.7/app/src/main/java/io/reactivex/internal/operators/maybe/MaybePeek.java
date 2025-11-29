package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes2.dex */
public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Consumer<? super Disposable> f37610b;

    /* renamed from: c */
    public final Consumer<? super T> f37611c;

    /* renamed from: d */
    public final Consumer<? super Throwable> f37612d;

    /* renamed from: e */
    public final Action f37613e;

    /* renamed from: f */
    public final Action f37614f;

    /* renamed from: g */
    public final Action f37615g;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new MaybePeekObserver(maybeObserver, this));
    }

    /* loaded from: classes2.dex */
    static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37616a;

        /* renamed from: b */
        public final MaybePeek<T> f37617b;

        /* renamed from: c */
        public Disposable f37618c;

        public MaybePeekObserver(MaybeObserver<? super T> maybeObserver, MaybePeek<T> maybePeek) {
            this.f37616a = maybeObserver;
            this.f37617b = maybePeek;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            try {
                this.f37617b.f37615g.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
            this.f37618c.mo124a();
            this.f37618c = DisposableHelper.DISPOSED;
        }

        /* renamed from: b */
        public void m5212b(Throwable th) {
            try {
                this.f37617b.f37612d.accept(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                th = new CompositeException(th, th2);
            }
            this.f37618c = DisposableHelper.DISPOSED;
            this.f37616a.mo4500a(th);
            m5213b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            if (this.f37618c != DisposableHelper.DISPOSED) {
                try {
                    this.f37617b.f37611c.accept(t);
                    this.f37618c = DisposableHelper.DISPOSED;
                    this.f37616a.mo4496c(t);
                    m5213b();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    m5212b(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37618c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37618c, disposable)) {
                try {
                    this.f37617b.f37610b.accept(disposable);
                    this.f37618c = disposable;
                    this.f37616a.mo4502a(this);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    disposable.mo124a();
                    this.f37618c = DisposableHelper.DISPOSED;
                    EmptyDisposable.m5607a(th, this.f37616a);
                }
            }
        }

        /* renamed from: b */
        public void m5213b() {
            try {
                this.f37617b.f37614f.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            if (this.f37618c != DisposableHelper.DISPOSED) {
                try {
                    this.f37617b.f37613e.run();
                    this.f37618c = DisposableHelper.DISPOSED;
                    this.f37616a.mo4497c();
                    m5213b();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    m5212b(th);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            if (this.f37618c == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m4582b(th);
            } else {
                m5212b(th);
            }
        }
    }
}
