package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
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
public final class SingleUsing<T, U> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final Callable<U> f58692a;

    /* renamed from: b */
    final AbstractC17774h<? super U, ? extends AbstractC17761ao<? extends T>> f58693b;

    /* renamed from: c */
    final AbstractC17773g<? super U> f58694c;

    /* renamed from: d */
    final boolean f58695d;

    public SingleUsing(Callable<U> callable, AbstractC17774h<? super U, ? extends AbstractC17761ao<? extends T>> hVar, AbstractC17773g<? super U> gVar, boolean z) {
        this.f58692a = callable;
        this.f58693b = hVar;
        this.f58694c = gVar;
        this.f58695d = z;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        try {
            U call = this.f58692a.call();
            try {
                ((AbstractC17761ao) C17871a.m16931a(this.f58693b.apply(call), "The singleFunction returned a null SingleSource")).mo17163a(new UsingSingleObserver(alVar, call, this.f58695d, this.f58694c));
            } catch (Throwable th) {
                th = th;
                C17797a.m17024b(th);
                if (this.f58695d) {
                    try {
                        this.f58694c.accept(call);
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                EmptyDisposable.error(th, alVar);
                if (!this.f58695d) {
                    try {
                        this.f58694c.accept(call);
                    } catch (Throwable th3) {
                        C17797a.m17024b(th3);
                        C17793a.m17090a(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            C17797a.m17024b(th4);
            EmptyDisposable.error(th4, alVar);
        }
    }

    /* loaded from: classes.dex */
    static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = -5331524057054083935L;
        final AbstractC17751al<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f58696d;
        final AbstractC17773g<? super U> disposer;
        final boolean eager;

        UsingSingleObserver(AbstractC17751al<? super T> alVar, U u, boolean z, AbstractC17773g<? super U> gVar) {
            super(u);
            this.actual = alVar;
            this.eager = z;
            this.disposer = gVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58696d.dispose();
            this.f58696d = DisposableHelper.DISPOSED;
            disposeAfter();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58696d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58696d, bVar)) {
                this.f58696d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58696d = DisposableHelper.DISPOSED;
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
                disposeAfter();
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58696d = DisposableHelper.DISPOSED;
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
                disposeAfter();
            }
        }

        void disposeAfter() {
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
    }
}
