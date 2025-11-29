package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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
public final class SingleUsing<T, U> extends Single<T> {

    /* renamed from: a */
    public final Callable<U> f39569a;

    /* renamed from: b */
    public final Function<? super U, ? extends SingleSource<? extends T>> f39570b;

    /* renamed from: c */
    public final Consumer<? super U> f39571c;

    /* renamed from: d */
    public final boolean f39572d;

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super T> singleObserver) {
        try {
            U call = this.f39569a.call();
            try {
                SingleSource<? extends T> apply = this.f39570b.apply(call);
                ObjectHelper.m5573a(apply, "The singleFunction returned a null SingleSource");
                apply.mo5655a(new UsingSingleObserver(singleObserver, call, this.f39572d, this.f39571c));
            } catch (Throwable th) {
                th = th;
                Exceptions.m5628b(th);
                if (this.f39572d) {
                    try {
                        this.f39571c.accept(call);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                EmptyDisposable.m5605a(th, singleObserver);
                if (!this.f39572d) {
                    try {
                        this.f39571c.accept(call);
                    } catch (Throwable th3) {
                        Exceptions.m5628b(th3);
                        RxJavaPlugins.m4582b(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            Exceptions.m5628b(th4);
            EmptyDisposable.m5605a(th4, singleObserver);
        }
    }

    /* loaded from: classes2.dex */
    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements SingleObserver<T>, Disposable {

        /* renamed from: a */
        public final SingleObserver<? super T> f39573a;

        /* renamed from: b */
        public final Consumer<? super U> f39574b;

        /* renamed from: c */
        public final boolean f39575c;

        /* renamed from: d */
        public Disposable f39576d;

        public UsingSingleObserver(SingleObserver<? super T> singleObserver, U u, boolean z, Consumer<? super U> consumer) {
            super(u);
            this.f39573a = singleObserver;
            this.f39575c = z;
            this.f39574b = consumer;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39576d.mo124a();
            this.f39576d = DisposableHelper.DISPOSED;
            m4826b();
        }

        /* renamed from: b */
        public void m4826b() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f39574b.accept(andSet);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: c */
        public void mo4472c(T t) {
            this.f39576d = DisposableHelper.DISPOSED;
            if (this.f39575c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f39574b.accept(andSet);
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        this.f39573a.mo4475a(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f39573a.mo4472c(t);
            if (!this.f39575c) {
                m4826b();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39576d.mo123d();
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4477a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39576d, disposable)) {
                this.f39576d = disposable;
                this.f39573a.mo4477a(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* renamed from: a */
        public void mo4475a(Throwable th) {
            this.f39576d = DisposableHelper.DISPOSED;
            if (this.f39575c) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.f39574b.accept(andSet);
                    } catch (Throwable th2) {
                        Exceptions.m5628b(th2);
                        th = new CompositeException(th, th2);
                    }
                } else {
                    return;
                }
            }
            this.f39573a.mo4475a(th);
            if (!this.f39575c) {
                m4826b();
            }
        }
    }
}
