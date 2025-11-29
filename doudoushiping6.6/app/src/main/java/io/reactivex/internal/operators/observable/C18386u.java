package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.u */
/* loaded from: classes3.dex */
public final class C18386u<T, U> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T> f58489a;

    /* renamed from: b */
    final AbstractC17740ae<U> f58490b;

    public C18386u(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<U> aeVar2) {
        this.f58489a = aeVar;
        this.f58490b = aeVar2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        agVar.onSubscribe(sequentialDisposable);
        this.f58490b.subscribe(new C18387a(sequentialDisposable, agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.u$a */
    /* loaded from: classes.dex */
    final class C18387a implements AbstractC17742ag<U> {

        /* renamed from: a */
        final SequentialDisposable f58491a;

        /* renamed from: b */
        final AbstractC17742ag<? super T> f58492b;

        /* renamed from: c */
        boolean f58493c;

        C18387a(SequentialDisposable sequentialDisposable, AbstractC17742ag<? super T> agVar) {
            this.f58491a = sequentialDisposable;
            this.f58492b = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58491a.update(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(U u) {
            onComplete();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58493c) {
                C17793a.m17090a(th);
                return;
            }
            this.f58493c = true;
            this.f58492b.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58493c) {
                this.f58493c = true;
                C18386u.this.f58489a.subscribe(new C18388a());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.operators.observable.u$a$a */
        /* loaded from: classes.dex */
        public final class C18388a implements AbstractC17742ag<T> {
            C18388a() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                C18387a.this.f58491a.update(bVar);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(T t) {
                C18387a.this.f58492b.onNext(t);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                C18387a.this.f58492b.onError(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                C18387a.this.f58492b.onComplete();
            }
        }
    }
}
