package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.observable.av */
/* loaded from: classes3.dex */
public final class C18274av<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58140a;

    /* renamed from: b */
    final T f58141b;

    public C18274av(AbstractC17740ae<T> aeVar, T t) {
        this.f58140a = aeVar;
        this.f58141b = t;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58140a.subscribe(new C18275a(alVar, this.f58141b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.av$a */
    /* loaded from: classes.dex */
    static final class C18275a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58142a;

        /* renamed from: b */
        final T f58143b;

        /* renamed from: c */
        AbstractC17789b f58144c;

        /* renamed from: d */
        T f58145d;

        C18275a(AbstractC17751al<? super T> alVar, T t) {
            this.f58142a = alVar;
            this.f58143b = t;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58144c.dispose();
            this.f58144c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58144c == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58144c, bVar)) {
                this.f58144c = bVar;
                this.f58142a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58145d = t;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58144c = DisposableHelper.DISPOSED;
            this.f58145d = null;
            this.f58142a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f58144c = DisposableHelper.DISPOSED;
            T t = this.f58145d;
            if (t != null) {
                this.f58145d = null;
                this.f58142a.onSuccess(t);
                return;
            }
            T t2 = this.f58143b;
            if (t2 != null) {
                this.f58142a.onSuccess(t2);
            } else {
                this.f58142a.onError(new NoSuchElementException());
            }
        }
    }
}
