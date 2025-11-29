package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class MaybeUsing<T, D> extends Maybe<T> {

    /* renamed from: a */
    public final Callable<? extends D> f37678a;

    /* renamed from: b */
    public final Function<? super D, ? extends MaybeSource<? extends T>> f37679b;

    /* renamed from: c */
    public final Consumer<? super D> f37680c;

    /* renamed from: d */
    public final boolean f37681d;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        try {
            D call = this.f37678a.call();
            try {
                MaybeSource<? extends T> apply = this.f37679b.apply(call);
                ObjectHelper.m5573a(apply, "The sourceSupplier returned a null MaybeSource");
                apply.mo5723a(new UsingObserver(maybeObserver, call, this.f37680c, this.f37681d));
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                if (this.f37681d) {
                    try {
                        this.f37680c.accept(call);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        EmptyDisposable.m5607a(new CompositeException(th, th2), maybeObserver);
                        return;
                    }
                }
                EmptyDisposable.m5607a(th, maybeObserver);
                if (!this.f37681d) {
                    try {
                        this.f37680c.accept(call);
                    } catch (Throwable th3) {
                        Exceptions.m5628b(th3);
                        RxJavaPlugins.m4582b(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            Exceptions.m5628b(th4);
            EmptyDisposable.m5607a(th4, maybeObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class UsingObserver<T, D> extends AtomicReference<Object> implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37682a;

        /* renamed from: b */
        public final Consumer<? super D> f37683b;

        /* renamed from: c */
        public final boolean f37684c;

        /* renamed from: d */
        public Disposable f37685d;

        public UsingObserver(MaybeObserver<? super T> maybeObserver, D d, Consumer<? super D> consumer, boolean z) {
            super(d);
            this.f37682a = maybeObserver;
            this.f37683b = consumer;
            this.f37684c = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37685d.mo124a();
            this.f37685d = DisposableHelper.DISPOSED;
            m5200b();
        }

        /* renamed from: b */
        public void m5200b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f37683b.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37685d = DisposableHelper.DISPOSED;
            if (this.f37684c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f37683b.accept(andSet);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f37682a.mo4500a(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f37682a.mo4496c(t);
            if (!this.f37684c) {
                m5200b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37685d.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37685d, disposable)) {
                this.f37685d = disposable;
                this.f37682a.mo4502a(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37685d = DisposableHelper.DISPOSED;
            if (this.f37684c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f37683b.accept(andSet);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        th = new CompositeException(th, th2);
                    }
                } else {
                    return;
                }
            }
            this.f37682a.mo4500a(th);
            if (!this.f37684c) {
                m5200b();
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37685d = DisposableHelper.DISPOSED;
            if (this.f37684c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f37683b.accept(andSet);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f37682a.mo4500a(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f37682a.mo4497c();
            if (!this.f37684c) {
                m5200b();
            }
        }
    }
}
