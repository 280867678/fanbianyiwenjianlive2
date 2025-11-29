package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.p470e.C17793a;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.bv */
/* loaded from: classes3.dex */
public final class C18325bv<T, U extends Collection<? super T>> extends AbstractC17748ai<U> implements AbstractC17820d<U> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58272a;

    /* renamed from: b */
    final Callable<U> f58273b;

    public C18325bv(AbstractC17740ae<T> aeVar, int i) {
        this.f58272a = aeVar;
        this.f58273b = Functions.m16991a(i);
    }

    public C18325bv(AbstractC17740ae<T> aeVar, Callable<U> callable) {
        this.f58272a = aeVar;
        this.f58273b = callable;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super U> alVar) {
        try {
            this.f58272a.subscribe(new C18326a(alVar, (Collection) C17871a.m16931a(this.f58273b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<U> mo16682R_() {
        return C17793a.m17093a(new C18323bu(this.f58272a, this.f58273b));
    }

    /* renamed from: io.reactivex.internal.operators.observable.bv$a */
    /* loaded from: classes.dex */
    static final class C18326a<T, U extends Collection<? super T>> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17751al<? super U> f58274a;

        /* renamed from: b */
        U f58275b;

        /* renamed from: c */
        AbstractC17789b f58276c;

        C18326a(AbstractC17751al<? super U> alVar, U u) {
            this.f58274a = alVar;
            this.f58275b = u;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58276c, bVar)) {
                this.f58276c = bVar;
                this.f58274a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58276c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58276c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58275b.add(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58275b = null;
            this.f58274a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            U u = this.f58275b;
            this.f58275b = null;
            this.f58274a.onSuccess(u);
        }
    }
}
