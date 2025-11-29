package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.observable.au */
/* loaded from: classes3.dex */
public final class C18272au<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58136a;

    public C18272au(AbstractC17740ae<T> aeVar) {
        this.f58136a = aeVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f58136a.subscribe(new C18273a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.au$a */
    /* loaded from: classes.dex */
    static final class C18273a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f58137a;

        /* renamed from: b */
        AbstractC17789b f58138b;

        /* renamed from: c */
        T f58139c;

        C18273a(AbstractC18584t<? super T> tVar) {
            this.f58137a = tVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58138b.dispose();
            this.f58138b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58138b == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58138b, bVar)) {
                this.f58138b = bVar;
                this.f58137a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58139c = t;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58138b = DisposableHelper.DISPOSED;
            this.f58139c = null;
            this.f58137a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58138b = DisposableHelper.DISPOSED;
            T t = this.f58139c;
            if (t != null) {
                this.f58139c = null;
                this.f58137a.onSuccess(t);
                return;
            }
            this.f58137a.onComplete();
        }
    }
}
