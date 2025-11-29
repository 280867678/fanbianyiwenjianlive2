package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.ad */
/* loaded from: classes3.dex */
public final class C18244ad<T> extends AbstractC18571q<T> implements AbstractC17820d<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58073a;

    /* renamed from: b */
    final long f58074b;

    public C18244ad(AbstractC17740ae<T> aeVar, long j) {
        this.f58073a = aeVar;
        this.f58074b = j;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    public void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f58073a.subscribe(new C18245a(tVar, this.f58074b));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<T> mo16682R_() {
        return C17793a.m17093a(new C18242ac(this.f58073a, this.f58074b, null, false));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ad$a */
    /* loaded from: classes.dex */
    static final class C18245a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f58075a;

        /* renamed from: b */
        final long f58076b;

        /* renamed from: c */
        AbstractC17789b f58077c;

        /* renamed from: d */
        long f58078d;

        /* renamed from: e */
        boolean f58079e;

        C18245a(AbstractC18584t<? super T> tVar, long j) {
            this.f58075a = tVar;
            this.f58076b = j;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58077c, bVar)) {
                this.f58077c = bVar;
                this.f58075a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58077c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58077c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58079e) {
                long j = this.f58078d;
                if (j == this.f58076b) {
                    this.f58079e = true;
                    this.f58077c.dispose();
                    this.f58075a.onSuccess(t);
                    return;
                }
                this.f58078d = j + 1;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58079e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58079e = true;
            this.f58075a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58079e) {
                this.f58079e = true;
                this.f58075a.onComplete();
            }
        }
    }
}
