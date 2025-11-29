package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.observable.p */
/* loaded from: classes.dex */
public final class C18373p<T> extends AbstractC18238a<T, Long> {
    public C18373p(AbstractC17740ae<T> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super Long> agVar) {
        this.f58049a.subscribe(new C18374a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.p$a */
    /* loaded from: classes.dex */
    static final class C18374a implements AbstractC17742ag<Object>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super Long> f58454a;

        /* renamed from: b */
        AbstractC17789b f58455b;

        /* renamed from: c */
        long f58456c;

        C18374a(AbstractC17742ag<? super Long> agVar) {
            this.f58454a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58455b, bVar)) {
                this.f58455b = bVar;
                this.f58454a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58455b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58455b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            this.f58456c++;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58454a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58454a.onNext(Long.valueOf(this.f58456c));
            this.f58454a.onComplete();
        }
    }
}
