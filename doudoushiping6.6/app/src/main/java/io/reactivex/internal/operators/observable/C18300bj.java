package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.operators.observable.bj */
/* loaded from: classes3.dex */
public final class C18300bj<T> extends AbstractC18571q<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58206a;

    public C18300bj(AbstractC17740ae<T> aeVar) {
        this.f58206a = aeVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    public void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f58206a.subscribe(new C18301a(tVar));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bj$a */
    /* loaded from: classes.dex */
    static final class C18301a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC18584t<? super T> f58207a;

        /* renamed from: b */
        AbstractC17789b f58208b;

        /* renamed from: c */
        T f58209c;

        /* renamed from: d */
        boolean f58210d;

        C18301a(AbstractC18584t<? super T> tVar) {
            this.f58207a = tVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58208b, bVar)) {
                this.f58208b = bVar;
                this.f58207a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58208b.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58208b.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58210d) {
                if (this.f58209c != null) {
                    this.f58210d = true;
                    this.f58208b.dispose();
                    this.f58207a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f58209c = t;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58210d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58210d = true;
            this.f58207a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58210d) {
                this.f58210d = true;
                T t = this.f58209c;
                this.f58209c = null;
                if (t == null) {
                    this.f58207a.onComplete();
                } else {
                    this.f58207a.onSuccess(t);
                }
            }
        }
    }
}
