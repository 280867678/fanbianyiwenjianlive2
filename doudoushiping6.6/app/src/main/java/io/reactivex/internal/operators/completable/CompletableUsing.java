package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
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
public final class CompletableUsing<R> extends AbstractC17725a {

    /* renamed from: a */
    final Callable<R> f56609a;

    /* renamed from: b */
    final AbstractC17774h<? super R, ? extends AbstractC17814g> f56610b;

    /* renamed from: c */
    final AbstractC17773g<? super R> f56611c;

    /* renamed from: d */
    final boolean f56612d;

    public CompletableUsing(Callable<R> callable, AbstractC17774h<? super R, ? extends AbstractC17814g> hVar, AbstractC17773g<? super R> gVar, boolean z) {
        this.f56609a = callable;
        this.f56610b = hVar;
        this.f56611c = gVar;
        this.f56612d = z;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        try {
            R call = this.f56609a.call();
            try {
                ((AbstractC17814g) C17871a.m16931a(this.f56610b.apply(call), "The completableFunction returned a null CompletableSource")).mo16999a(new UsingObserver(dVar, call, this.f56611c, this.f56612d));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                if (this.f56612d) {
                    try {
                        this.f56611c.accept(call);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        EmptyDisposable.error(new CompositeException(th, th2), dVar);
                        return;
                    }
                }
                EmptyDisposable.error(th, dVar);
                if (!this.f56612d) {
                    try {
                        this.f56611c.accept(call);
                    } catch (Throwable th3) {
                        C17797a.m17024b(th3);
                        C17793a.m17090a(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            C17797a.m17024b(th4);
            EmptyDisposable.error(th4, dVar);
        }
    }

    /* loaded from: classes.dex */
    static final class UsingObserver<R> extends AtomicReference<Object> implements AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = -674404550052917487L;
        final AbstractC17785d actual;

        /* renamed from: d */
        AbstractC17789b f56613d;
        final AbstractC17773g<? super R> disposer;
        final boolean eager;

        UsingObserver(AbstractC17785d dVar, R r, AbstractC17773g<? super R> gVar, boolean z) {
            super(r);
            this.actual = dVar;
            this.disposer = gVar;
            this.eager = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56613d.dispose();
            this.f56613d = DisposableHelper.DISPOSED;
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
            return this.f56613d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f56613d, bVar)) {
                this.f56613d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.f56613d = DisposableHelper.DISPOSED;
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

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.f56613d = DisposableHelper.DISPOSED;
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
