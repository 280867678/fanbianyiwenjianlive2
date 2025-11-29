package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;

/* renamed from: io.reactivex.internal.operators.observable.bm */
/* loaded from: classes3.dex */
public final class C18306bm<T, U> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17740ae<U> f58222b;

    public C18306bm(AbstractC17740ae<T> aeVar, AbstractC17740ae<U> aeVar2) {
        super(aeVar);
        this.f58222b = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18560l lVar = new C18560l(agVar);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        lVar.onSubscribe(arrayCompositeDisposable);
        C18308b bVar = new C18308b(lVar, arrayCompositeDisposable);
        this.f58222b.subscribe(new C18307a(arrayCompositeDisposable, bVar, lVar));
        this.f58049a.subscribe(bVar);
    }

    /* renamed from: io.reactivex.internal.operators.observable.bm$b */
    /* loaded from: classes.dex */
    static final class C18308b<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58228a;

        /* renamed from: b */
        final ArrayCompositeDisposable f58229b;

        /* renamed from: c */
        AbstractC17789b f58230c;

        /* renamed from: d */
        volatile boolean f58231d;

        /* renamed from: e */
        boolean f58232e;

        C18308b(AbstractC17742ag<? super T> agVar, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.f58228a = agVar;
            this.f58229b = arrayCompositeDisposable;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58230c, bVar)) {
                this.f58230c = bVar;
                this.f58229b.setResource(0, bVar);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.f58232e) {
                this.f58228a.onNext(t);
            } else if (this.f58231d) {
                this.f58232e = true;
                this.f58228a.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58229b.dispose();
            this.f58228a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58229b.dispose();
            this.f58228a.onComplete();
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bm$a */
    /* loaded from: classes.dex */
    final class C18307a implements AbstractC17742ag<U> {

        /* renamed from: a */
        AbstractC17789b f58223a;

        /* renamed from: c */
        private final ArrayCompositeDisposable f58225c;

        /* renamed from: d */
        private final C18308b<T> f58226d;

        /* renamed from: e */
        private final C18560l<T> f58227e;

        C18307a(ArrayCompositeDisposable arrayCompositeDisposable, C18308b<T> bVar, C18560l<T> lVar) {
            this.f58225c = arrayCompositeDisposable;
            this.f58226d = bVar;
            this.f58227e = lVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58223a, bVar)) {
                this.f58223a = bVar;
                this.f58225c.setResource(1, bVar);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(U u) {
            this.f58223a.dispose();
            this.f58226d.f58231d = true;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58225c.dispose();
            this.f58227e.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58226d.f58231d = true;
        }
    }
}
