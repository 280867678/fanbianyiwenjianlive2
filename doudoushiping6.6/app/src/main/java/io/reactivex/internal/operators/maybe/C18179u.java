package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.maybe.u */
/* loaded from: classes.dex */
public final class C18179u<T> extends AbstractC18134a<T, T> {
    public C18179u(AbstractC18587w<T> wVar) {
        super(wVar);
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18180a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.u$a */
    /* loaded from: classes.dex */
    static final class C18180a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57654a;

        /* renamed from: b */
        AbstractC17789b f57655b;

        C18180a(AbstractC18584t<? super T> tVar) {
            this.f57654a = tVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57655b, bVar)) {
                this.f57655b = bVar;
                this.f57654a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57655b = DisposableHelper.DISPOSED;
            this.f57654a.onComplete();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57655b = DisposableHelper.DISPOSED;
            this.f57654a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57655b = DisposableHelper.DISPOSED;
            this.f57654a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57655b.isDisposed();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57655b.dispose();
            this.f57655b = DisposableHelper.DISPOSED;
        }
    }
}
