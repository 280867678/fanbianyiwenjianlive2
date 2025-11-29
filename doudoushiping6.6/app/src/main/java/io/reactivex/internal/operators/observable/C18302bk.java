package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.observable.bk */
/* loaded from: classes3.dex */
public final class C18302bk<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T> f58211a;

    /* renamed from: b */
    final T f58212b;

    public C18302bk(AbstractC17740ae<? extends T> aeVar, T t) {
        this.f58211a = aeVar;
        this.f58212b = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58211a.subscribe(new C18303a(alVar, this.f58212b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bk$a */
    /* loaded from: classes.dex */
    static final class C18303a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58213a;

        /* renamed from: b */
        final T f58214b;

        /* renamed from: c */
        AbstractC17789b f58215c;

        /* renamed from: d */
        T f58216d;

        /* renamed from: e */
        boolean f58217e;

        C18303a(AbstractC17751al<? super T> alVar, T t) {
            this.f58213a = alVar;
            this.f58214b = t;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58215c, bVar)) {
                this.f58215c = bVar;
                this.f58213a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58215c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58215c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58217e) {
                if (this.f58216d != null) {
                    this.f58217e = true;
                    this.f58215c.dispose();
                    this.f58213a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                    return;
                }
                this.f58216d = t;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58217e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58217e = true;
            this.f58213a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58217e) {
                this.f58217e = true;
                T t = this.f58216d;
                this.f58216d = null;
                if (t == null) {
                    t = this.f58214b;
                }
                if (t != null) {
                    this.f58213a.onSuccess(t);
                } else {
                    this.f58213a.onError(new NoSuchElementException());
                }
            }
        }
    }
}
