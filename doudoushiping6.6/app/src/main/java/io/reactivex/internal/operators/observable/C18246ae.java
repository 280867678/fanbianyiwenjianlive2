package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.observable.ae */
/* loaded from: classes3.dex */
public final class C18246ae<T> extends AbstractC17748ai<T> implements AbstractC17820d<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58080a;

    /* renamed from: b */
    final long f58081b;

    /* renamed from: c */
    final T f58082c;

    public C18246ae(AbstractC17740ae<T> aeVar, long j, T t) {
        this.f58080a = aeVar;
        this.f58081b = j;
        this.f58082c = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58080a.subscribe(new C18247a(alVar, this.f58081b, this.f58082c));
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<T> mo16682R_() {
        return C17793a.m17093a(new C18242ac(this.f58080a, this.f58081b, this.f58082c, true));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ae$a */
    /* loaded from: classes.dex */
    static final class C18247a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58083a;

        /* renamed from: b */
        final long f58084b;

        /* renamed from: c */
        final T f58085c;

        /* renamed from: d */
        AbstractC17789b f58086d;

        /* renamed from: e */
        long f58087e;

        /* renamed from: f */
        boolean f58088f;

        C18247a(AbstractC17751al<? super T> alVar, long j, T t) {
            this.f58083a = alVar;
            this.f58084b = j;
            this.f58085c = t;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58086d, bVar)) {
                this.f58086d = bVar;
                this.f58083a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58086d.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58086d.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58088f) {
                long j = this.f58087e;
                if (j == this.f58084b) {
                    this.f58088f = true;
                    this.f58086d.dispose();
                    this.f58083a.onSuccess(t);
                    return;
                }
                this.f58087e = j + 1;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58088f) {
                C17793a.m17090a(th);
                return;
            }
            this.f58088f = true;
            this.f58083a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58088f) {
                this.f58088f = true;
                T t = this.f58085c;
                if (t != null) {
                    this.f58083a.onSuccess(t);
                } else {
                    this.f58083a.onError(new NoSuchElementException());
                }
            }
        }
    }
}
