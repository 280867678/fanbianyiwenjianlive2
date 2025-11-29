package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.br */
/* loaded from: classes3.dex */
public final class C18317br<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super T> f58251b;

    public C18317br(AbstractC17740ae<T> aeVar, AbstractC17784r<? super T> rVar) {
        super(aeVar);
        this.f58251b = rVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18318a(agVar, this.f58251b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.br$a */
    /* loaded from: classes.dex */
    static final class C18318a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58252a;

        /* renamed from: b */
        final AbstractC17784r<? super T> f58253b;

        /* renamed from: c */
        AbstractC17789b f58254c;

        /* renamed from: d */
        boolean f58255d;

        C18318a(AbstractC17742ag<? super T> agVar, AbstractC17784r<? super T> rVar) {
            this.f58252a = agVar;
            this.f58253b = rVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58254c, bVar)) {
                this.f58254c = bVar;
                this.f58252a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58254c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58254c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58255d) {
                this.f58252a.onNext(t);
                try {
                    if (this.f58253b.test(t)) {
                        this.f58255d = true;
                        this.f58254c.dispose();
                        this.f58252a.onComplete();
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58254c.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (!this.f58255d) {
                this.f58255d = true;
                this.f58252a.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58255d) {
                this.f58255d = true;
                this.f58252a.onComplete();
            }
        }
    }
}
