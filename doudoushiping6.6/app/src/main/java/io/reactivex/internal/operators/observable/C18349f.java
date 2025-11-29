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

/* renamed from: io.reactivex.internal.operators.observable.f */
/* loaded from: classes3.dex */
public final class C18349f<T> extends AbstractC17748ai<Boolean> implements AbstractC17820d<Boolean> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58365a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f58366b;

    public C18349f(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        this.f58365a = aeVar;
        this.f58366b = rVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        this.f58365a.subscribe(new C18350a(alVar, this.f58366b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<Boolean> mo16682R_() {
        return C17793a.m17093a(new C18347e(this.f58365a, this.f58366b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.f$a */
    /* loaded from: classes.dex */
    static final class C18350a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super Boolean> f58367a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58368b;

        /* renamed from: c */
        AbstractC17789b f58369c;

        /* renamed from: d */
        boolean f58370d;

        C18350a(AbstractC17751al<? super Boolean> alVar, AbstractC17784r<? super T> rVar) {
            this.f58367a = alVar;
            this.f58368b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58369c, bVar)) {
                this.f58369c = bVar;
                this.f58367a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58370d) {
                try {
                    if (!this.f58368b.test(t)) {
                        this.f58370d = true;
                        this.f58369c.dispose();
                        this.f58367a.onSuccess(false);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58369c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58370d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58370d = true;
            this.f58367a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58370d) {
                this.f58370d = true;
                this.f58367a.onSuccess(true);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58369c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58369c.isDisposed();
        }
    }
}
