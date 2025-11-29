package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bp */
/* loaded from: classes3.dex */
public final class C18313bp<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f58243b;

    public C18313bp(AbstractC17740ae<T> aeVar, long j) {
        super(aeVar);
        this.f58243b = j;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18314a(agVar, this.f58243b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bp$a */
    /* loaded from: classes.dex */
    static final class C18314a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58244a;

        /* renamed from: b */
        boolean f58245b;

        /* renamed from: c */
        AbstractC17789b f58246c;

        /* renamed from: d */
        long f58247d;

        C18314a(AbstractC17742ag<? super T> agVar, long j) {
            this.f58244a = agVar;
            this.f58247d = j;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58246c, bVar)) {
                this.f58246c = bVar;
                if (this.f58247d == 0) {
                    this.f58245b = true;
                    bVar.dispose();
                    EmptyDisposable.complete(this.f58244a);
                    return;
                }
                this.f58244a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58245b) {
                long j = this.f58247d;
                this.f58247d = j - 1;
                if (j > 0) {
                    boolean z = this.f58247d == 0;
                    this.f58244a.onNext(t);
                    if (z) {
                        onComplete();
                    }
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58245b) {
                C17793a.m17090a(th);
                return;
            }
            this.f58245b = true;
            this.f58246c.dispose();
            this.f58244a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58245b) {
                this.f58245b = true;
                this.f58246c.dispose();
                this.f58244a.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58246c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58246c.isDisposed();
        }
    }
}
