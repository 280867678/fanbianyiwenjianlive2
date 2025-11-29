package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.C18589y;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.v */
/* loaded from: classes3.dex */
public final class C18389v<T> extends AbstractC18238a<C18589y<T>, T> {
    public C18389v(AbstractC17740ae<C18589y<T>> aeVar) {
        super(aeVar);
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18390a(agVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.v$a */
    /* loaded from: classes.dex */
    static final class C18390a<T> implements AbstractC17742ag<C18589y<T>>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58496a;

        /* renamed from: b */
        boolean f58497b;

        /* renamed from: c */
        AbstractC17789b f58498c;

        C18390a(AbstractC17742ag<? super T> agVar) {
            this.f58496a = agVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58498c, bVar)) {
                this.f58498c = bVar;
                this.f58496a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58498c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58498c.isDisposed();
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f58497b) {
                if (yVar.m15534b()) {
                    C17793a.m17090a(yVar.m15531e());
                }
            } else if (yVar.m15534b()) {
                this.f58498c.dispose();
                onError(yVar.m15531e());
            } else if (yVar.m15537a()) {
                this.f58498c.dispose();
                onComplete();
            } else {
                this.f58496a.onNext(yVar.m15532d());
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58497b) {
                C17793a.m17090a(th);
                return;
            }
            this.f58497b = true;
            this.f58496a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58497b) {
                this.f58497b = true;
                this.f58496a.onComplete();
            }
        }
    }
}
