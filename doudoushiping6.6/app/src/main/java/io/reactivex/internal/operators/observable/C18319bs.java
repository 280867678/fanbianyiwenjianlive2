package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bs */
/* loaded from: classes3.dex */
public final class C18319bs<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58256b;

    public C18319bs(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58256b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18320a(agVar, this.f58256b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bs$a */
    /* loaded from: classes.dex */
    static final class C18320a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58257a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58258b;

        /* renamed from: c */
        AbstractC17789b f58259c;

        /* renamed from: d */
        boolean f58260d;

        C18320a(AbstractC17742ag<? super T> agVar, AbstractC17784r<? super T> rVar) {
            this.f58257a = agVar;
            this.f58258b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58259c, bVar)) {
                this.f58259c = bVar;
                this.f58257a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58259c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58259c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58260d) {
                try {
                    if (!this.f58258b.test(t)) {
                        this.f58260d = true;
                        this.f58259c.dispose();
                        this.f58257a.onComplete();
                        return;
                    }
                    this.f58257a.onNext(t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58259c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58260d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58260d = true;
            this.f58257a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58260d) {
                this.f58260d = true;
                this.f58257a.onComplete();
            }
        }
    }
}
