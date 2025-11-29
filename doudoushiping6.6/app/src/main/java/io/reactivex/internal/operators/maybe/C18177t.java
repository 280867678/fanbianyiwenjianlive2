package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.maybe.t */
/* loaded from: classes.dex */
public final class C18177t<T> extends AbstractC18134a<T, T> {
    public C18177t(AbstractC18587w<T> wVar) {
        super(wVar);
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new C18178a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.t$a */
    /* loaded from: classes.dex */
    static final class C18178a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super T> f57652a;

        /* renamed from: b */
        AbstractC17789b f57653b;

        C18178a(AbstractC18584t<? super T> tVar) {
            this.f57652a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57653b.dispose();
            this.f57653b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57653b.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57653b, bVar)) {
                this.f57653b = bVar;
                this.f57652a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57652a.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57652a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57652a.onComplete();
        }
    }
}
