package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.h */
/* loaded from: classes3.dex */
public final class C18353h<T> extends AbstractC17748ai<Boolean> implements AbstractC17820d<Boolean> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58376a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f58377b;

    public C18353h(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        this.f58376a = aeVar;
        this.f58377b = rVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f58376a.subscribe(new C18354a(alVar, this.f58377b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<Boolean> mo16682R_() {
        return C17793a.m17093a(new C18351g(this.f58376a, this.f58377b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.h$a */
    /* loaded from: classes.dex */
    static final class C18354a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f58378a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58379b;

        /* renamed from: c */
        AbstractC17789b f58380c;

        /* renamed from: d */
        boolean f58381d;

        C18354a(AbstractC17751al<? super Boolean> alVar, AbstractC17784r<? super T> rVar) {
            this.f58378a = alVar;
            this.f58379b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58380c, bVar)) {
                this.f58380c = bVar;
                this.f58378a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58381d) {
                try {
                    if (this.f58379b.test(t)) {
                        this.f58381d = true;
                        this.f58380c.dispose();
                        this.f58378a.onSuccess(true);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58380c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58381d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58381d = true;
            this.f58378a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58381d) {
                this.f58381d = true;
                this.f58378a.onSuccess(false);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58380c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58380c.isDisposed();
        }
    }
}
