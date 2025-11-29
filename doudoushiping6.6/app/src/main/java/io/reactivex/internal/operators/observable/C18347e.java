package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.e */
/* loaded from: classes.dex */
public final class C18347e<T> extends AbstractC18238a<T, Boolean> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58360b;

    public C18347e(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58360b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Boolean> agVar) {
        this.f58049a.subscribe(new C18348a(agVar, this.f58360b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.e$a */
    /* loaded from: classes.dex */
    static final class C18348a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super Boolean> f58361a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58362b;

        /* renamed from: c */
        AbstractC17789b f58363c;

        /* renamed from: d */
        boolean f58364d;

        C18348a(AbstractC17742ag<? super Boolean> agVar, AbstractC17784r<? super T> rVar) {
            this.f58361a = agVar;
            this.f58362b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58363c, bVar)) {
                this.f58363c = bVar;
                this.f58361a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58364d) {
                try {
                    if (!this.f58362b.test(t)) {
                        this.f58364d = true;
                        this.f58363c.dispose();
                        this.f58361a.onNext(false);
                        this.f58361a.onComplete();
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58363c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58364d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58364d = true;
            this.f58361a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58364d) {
                this.f58364d = true;
                this.f58361a.onNext(true);
                this.f58361a.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58363c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58363c.isDisposed();
        }
    }
}
