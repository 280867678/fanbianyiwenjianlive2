package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.maybe.e */
/* loaded from: classes.dex */
public final class C18154e<T> extends AbstractC18134a<T, T> {
    public C18154e(AbstractC18587w<T> wVar) {
        super(wVar);
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18155a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.e$a */
    /* loaded from: classes.dex */
    static final class C18155a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        AbstractC18584t<? super T> f57610a;

        /* renamed from: b */
        AbstractC17789b f57611b;

        C18155a(AbstractC18584t<? super T> tVar) {
            this.f57610a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57610a = null;
            this.f57611b.dispose();
            this.f57611b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57611b.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57611b, bVar)) {
                this.f57611b = bVar;
                this.f57610a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57611b = DisposableHelper.DISPOSED;
            AbstractC18584t<? super T> tVar = this.f57610a;
            if (tVar != null) {
                this.f57610a = null;
                tVar.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57611b = DisposableHelper.DISPOSED;
            AbstractC18584t<? super T> tVar = this.f57610a;
            if (tVar != null) {
                this.f57610a = null;
                tVar.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57611b = DisposableHelper.DISPOSED;
            AbstractC18584t<? super T> tVar = this.f57610a;
            if (tVar != null) {
                this.f57610a = null;
                tVar.onComplete();
            }
        }
    }
}
