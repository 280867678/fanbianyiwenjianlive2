package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeUsing<T, D> extends AbstractC18571q<T> {

    /* renamed from: a */
    final Callable<? extends D> f57562a;

    /* renamed from: b */
    final AbstractC17774h<? super D, ? extends AbstractC18587w<? extends T>> f57563b;

    /* renamed from: c */
    final AbstractC17773g<? super D> f57564c;

    /* renamed from: d */
    final boolean f57565d;

    public MaybeUsing(Callable<? extends D> callable, AbstractC17774h<? super D, ? extends AbstractC18587w<? extends T>> hVar, AbstractC17773g<? super D> gVar, boolean z) {
        this.f57562a = callable;
        this.f57563b = hVar;
        this.f57564c = gVar;
        this.f57565d = z;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        try {
            D call = this.f57562a.call();
            try {
                ((AbstractC18587w) C17871a.m16931a(this.f57563b.apply(call), "The sourceSupplier returned a null MaybeSource")).mo15538a(new UsingObserver(tVar, call, this.f57564c, this.f57565d));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (this.f57565d) {
                    try {
                        this.f57564c.accept(call);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        EmptyDisposable.error(new CompositeException(th, th2), tVar);
                        return;
                    }
                }
                EmptyDisposable.error(th, tVar);
                if (!this.f57565d) {
                    try {
                        this.f57564c.accept(call);
                    } catch (Throwable th3) {
                        C17797a.m17024b(th3);
                        C17793a.m17090a(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            C17797a.m17024b(th4);
            EmptyDisposable.error(th4, tVar);
        }
    }

    /* loaded from: classes.dex */
    static final class UsingObserver<T, D> extends AtomicReference<Object> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = -674404550052917487L;
        final AbstractC18584t<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f57566d;
        final AbstractC17773g<? super D> disposer;
        final boolean eager;

        UsingObserver(AbstractC18584t<? super T> tVar, D d, AbstractC17773g<? super D> gVar, boolean z) {
            super(d);
            this.actual = tVar;
            this.disposer = gVar;
            this.eager = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57566d.dispose();
            this.f57566d = DisposableHelper.DISPOSED;
            disposeResourceAfter();
        }

        void disposeResourceAfter() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57566d.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57566d, bVar)) {
                this.f57566d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57566d = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.actual.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.actual.onSuccess(t);
            if (!this.eager) {
                disposeResourceAfter();
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57566d = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        th = new CompositeException(th, th2);
                    }
                } else {
                    return;
                }
            }
            this.actual.onError(th);
            if (!this.eager) {
                disposeResourceAfter();
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57566d = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.actual.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.actual.onComplete();
            if (!this.eager) {
                disposeResourceAfter();
            }
        }
    }
}
