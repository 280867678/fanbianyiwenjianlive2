package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.bu */
/* loaded from: classes3.dex */
public final class C18323bu<T, U extends Collection<? super T>> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final Callable<U> f58268b;

    public C18323bu(AbstractC17740ae<T> aeVar, int i) {
        super(aeVar);
        this.f58268b = Functions.m16991a(i);
    }

    public C18323bu(AbstractC17740ae<T> aeVar, Callable<U> callable) {
        super(aeVar);
        this.f58268b = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super U> agVar) {
        try {
            this.f58049a.subscribe(new C18324a(agVar, (Collection) C17871a.m16931a(this.f58268b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.bu$a */
    /* loaded from: classes.dex */
    static final class C18324a<T, U extends Collection<? super T>> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        U f58269a;

        /* renamed from: b */
        final AbstractC17742ag<? super U> f58270b;

        /* renamed from: c */
        AbstractC17789b f58271c;

        C18324a(AbstractC17742ag<? super U> agVar, U u) {
            this.f58270b = agVar;
            this.f58269a = u;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58271c, bVar)) {
                this.f58271c = bVar;
                this.f58270b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58271c.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58271c.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f58269a.add(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f58269a = null;
            this.f58270b.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            U u = this.f58269a;
            this.f58269a = null;
            this.f58270b.onNext(u);
            this.f58270b.onComplete();
        }
    }
}
