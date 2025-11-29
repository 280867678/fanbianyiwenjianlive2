package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.as */
/* loaded from: classes3.dex */
public final class C18269as<T> extends AbstractC17725a implements AbstractC17820d<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58132a;

    public C18269as(AbstractC17740ae<T> aeVar) {
        this.f58132a = aeVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        this.f58132a.subscribe(new C18270a(dVar));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<T> mo16682R_() {
        return C17793a.m17093a(new C18267ar(this.f58132a));
    }

    /* renamed from: io.reactivex.internal.operators.observable.as$a */
    /* loaded from: classes.dex */
    static final class C18270a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17785d f58133a;

        /* renamed from: b */
        AbstractC17789b f58134b;

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
        }

        C18270a(AbstractC17785d dVar) {
            this.f58133a = dVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58134b = bVar;
            this.f58133a.onSubscribe(this);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58133a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58133a.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58134b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58134b.isDisposed();
        }
    }
}
