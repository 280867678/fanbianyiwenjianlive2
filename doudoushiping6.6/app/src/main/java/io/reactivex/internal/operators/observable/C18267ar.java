package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;

/* renamed from: io.reactivex.internal.operators.observable.ar */
/* loaded from: classes3.dex */
public final class C18267ar<T> extends AbstractC18238a<T, T> {
    public C18267ar(AbstractC17740ae<T> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18268a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ar$a */
    /* loaded from: classes.dex */
    static final class C18268a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58130a;

        /* renamed from: b */
        AbstractC17789b f58131b;

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
        }

        C18268a(AbstractC17742ag<? super T> agVar) {
            this.f58130a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58131b = bVar;
            this.f58130a.onSubscribe(this);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58130a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58130a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58131b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58131b.isDisposed();
        }
    }
}
