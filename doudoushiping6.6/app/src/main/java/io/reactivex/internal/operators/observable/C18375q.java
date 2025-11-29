package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.q */
/* loaded from: classes3.dex */
public final class C18375q<T> extends AbstractC17748ai<Long> implements AbstractC17820d<Long> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58457a;

    public C18375q(AbstractC17740ae<T> aeVar) {
        this.f58457a = aeVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super Long> alVar) {
        this.f58457a.subscribe(new C18376a(alVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<Long> mo16682R_() {
        return C17793a.m17093a(new C18373p(this.f58457a));
    }

    /* renamed from: io.reactivex.internal.operators.observable.q$a */
    /* loaded from: classes.dex */
    static final class C18376a implements AbstractC17742ag<Object>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super Long> f58458a;

        /* renamed from: b */
        AbstractC17789b f58459b;

        /* renamed from: c */
        long f58460c;

        C18376a(AbstractC17751al<? super Long> alVar) {
            this.f58458a = alVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58459b, bVar)) {
                this.f58459b = bVar;
                this.f58458a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58459b.dispose();
            this.f58459b = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58459b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            this.f58460c++;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58459b = DisposableHelper.DISPOSED;
            this.f58458a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58459b = DisposableHelper.DISPOSED;
            this.f58458a.onSuccess(Long.valueOf(this.f58460c));
        }
    }
}
