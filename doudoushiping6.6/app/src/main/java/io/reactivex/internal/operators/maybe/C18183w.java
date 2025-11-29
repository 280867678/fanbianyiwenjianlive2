package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.maybe.w */
/* loaded from: classes.dex */
public final class C18183w<T> extends AbstractC18134a<T, Boolean> {
    public C18183w(AbstractC18587w<T> wVar) {
        super(wVar);
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super Boolean> tVar) {
        this.f57570a.mo15538a(new C18184a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.maybe.w$a */
    /* loaded from: classes.dex */
    static final class C18184a<T> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC18584t<? super Boolean> f57659a;

        /* renamed from: b */
        AbstractC17789b f57660b;

        C18184a(AbstractC18584t<? super Boolean> tVar) {
            this.f57659a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57660b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57660b.isDisposed();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57660b, bVar)) {
                this.f57660b = bVar;
                this.f57659a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.f57659a.onSuccess(false);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57659a.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57659a.onSuccess(true);
        }
    }
}
