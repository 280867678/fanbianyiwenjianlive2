package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.observable.bq */
/* loaded from: classes3.dex */
public final class C18315bq<T> extends AbstractC18238a<T, T> {
    public C18315bq(AbstractC17740ae<T> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18316a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bq$a */
    /* loaded from: classes.dex */
    static final class C18316a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58248a;

        /* renamed from: b */
        AbstractC17789b f58249b;

        /* renamed from: c */
        T f58250c;

        C18316a(AbstractC17742ag<? super T> agVar) {
            this.f58248a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58249b, bVar)) {
                this.f58249b = bVar;
                this.f58248a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58250c = t;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58250c = null;
            this.f58248a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            m16717a();
        }

        /* renamed from: a */
        void m16717a() {
            T t = this.f58250c;
            if (t != null) {
                this.f58250c = null;
                this.f58248a.onNext(t);
            }
            this.f58248a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58250c = null;
            this.f58249b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58249b.isDisposed();
        }
    }
}
