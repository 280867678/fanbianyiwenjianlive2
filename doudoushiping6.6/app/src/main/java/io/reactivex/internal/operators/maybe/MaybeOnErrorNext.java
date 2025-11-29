package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeOnErrorNext<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends T>> f57532b;

    /* renamed from: c */
    final boolean f57533c;

    public MaybeOnErrorNext(AbstractC18587w<T> wVar, AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends T>> hVar, boolean z) {
        super(wVar);
        this.f57532b = hVar;
        this.f57533c = z;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new OnErrorNextMaybeObserver(tVar, this.f57532b, this.f57533c));
    }

    /* loaded from: classes.dex */
    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 2026620218879969836L;
        final AbstractC18584t<? super T> actual;
        final boolean allowFatal;
        final AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends T>> resumeFunction;

        OnErrorNextMaybeObserver(AbstractC18584t<? super T> tVar, AbstractC17774h<? super Throwable, ? extends AbstractC18587w<? extends T>> hVar, boolean z) {
            this.actual = tVar;
            this.resumeFunction = hVar;
            this.allowFatal = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            if (this.allowFatal || (th instanceof Exception)) {
                try {
                    AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.resumeFunction.apply(th), "The resumeFunction returned a null MaybeSource");
                    DisposableHelper.replace(this, null);
                    wVar.mo15538a(new C18129a(this.actual, this));
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.actual.onError(new CompositeException(th, th2));
                }
            } else {
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
        }

        /* renamed from: io.reactivex.internal.operators.maybe.MaybeOnErrorNext$OnErrorNextMaybeObserver$a */
        /* loaded from: classes.dex */
        static final class C18129a<T> implements AbstractC18584t<T> {

            /* renamed from: a */
            final AbstractC18584t<? super T> f57534a;

            /* renamed from: b */
            final AtomicReference<AbstractC17789b> f57535b;

            C18129a(AbstractC18584t<? super T> tVar, AtomicReference<AbstractC17789b> atomicReference) {
                this.f57534a = tVar;
                this.f57535b = atomicReference;
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this.f57535b, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(T t) {
                this.f57534a.onSuccess(t);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                this.f57534a.onError(th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                this.f57534a.onComplete();
            }
        }
    }
}
