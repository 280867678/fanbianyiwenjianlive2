package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: io.reactivex.internal.operators.observable.bl */
/* loaded from: classes3.dex */
public final class C18304bl<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f58218b;

    public C18304bl(AbstractC17740ae<T> aeVar, long j) {
        super(aeVar);
        this.f58218b = j;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18305a(agVar, this.f58218b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bl$a */
    /* loaded from: classes.dex */
    static final class C18305a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58219a;

        /* renamed from: b */
        long f58220b;

        /* renamed from: c */
        AbstractC17789b f58221c;

        C18305a(AbstractC17742ag<? super T> agVar, long j) {
            this.f58219a = agVar;
            this.f58220b = j;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58221c, bVar)) {
                this.f58221c = bVar;
                this.f58219a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            long j = this.f58220b;
            if (j != 0) {
                this.f58220b = j - 1;
            } else {
                this.f58219a.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58219a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58219a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58221c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58221c.isDisposed();
        }
    }
}
