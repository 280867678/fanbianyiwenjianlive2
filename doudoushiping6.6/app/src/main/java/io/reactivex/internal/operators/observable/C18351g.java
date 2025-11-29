package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.g */
/* loaded from: classes.dex */
public final class C18351g<T> extends AbstractC18238a<T, Boolean> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58371b;

    public C18351g(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58371b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Boolean> agVar) {
        this.f58049a.subscribe(new C18352a(agVar, this.f58371b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.g$a */
    /* loaded from: classes.dex */
    static final class C18352a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super Boolean> f58372a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58373b;

        /* renamed from: c */
        AbstractC17789b f58374c;

        /* renamed from: d */
        boolean f58375d;

        C18352a(AbstractC17742ag<? super Boolean> agVar, AbstractC17784r<? super T> rVar) {
            this.f58372a = agVar;
            this.f58373b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58374c, bVar)) {
                this.f58374c = bVar;
                this.f58372a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58375d) {
                try {
                    if (this.f58373b.test(t)) {
                        this.f58375d = true;
                        this.f58374c.dispose();
                        this.f58372a.onNext(true);
                        this.f58372a.onComplete();
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58374c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58375d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58375d = true;
            this.f58372a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58375d) {
                this.f58375d = true;
                this.f58372a.onNext(false);
                this.f58372a.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58374c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58374c.isDisposed();
        }
    }
}
