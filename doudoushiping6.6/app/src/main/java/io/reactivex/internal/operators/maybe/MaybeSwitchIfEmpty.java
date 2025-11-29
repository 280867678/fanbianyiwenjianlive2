package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeSwitchIfEmpty<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final AbstractC18587w<? extends T> f57539b;

    public MaybeSwitchIfEmpty(AbstractC18587w<T> wVar, AbstractC18587w<? extends T> wVar2) {
        super(wVar);
        this.f57539b = wVar2;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new SwitchIfEmptyMaybeObserver(tVar, this.f57539b));
    }

    /* loaded from: classes.dex */
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = -2223459372976438024L;
        final AbstractC18584t<? super T> actual;
        final AbstractC18587w<? extends T> other;

        SwitchIfEmptyMaybeObserver(AbstractC18584t<? super T> tVar, AbstractC18587w<? extends T> wVar) {
            this.actual = tVar;
            this.other = wVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.actual.onSuccess(t);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            AbstractC17789b bVar = get();
            if (bVar != DisposableHelper.DISPOSED && compareAndSet(bVar, null)) {
                this.other.mo15538a(new C18131a(this.actual, this));
            }
        }

        /* renamed from: io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty$SwitchIfEmptyMaybeObserver$a */
        /* loaded from: classes.dex */
        static final class C18131a<T> implements AbstractC18584t<T> {

            /* renamed from: a */
            final AbstractC18584t<? super T> f57540a;

            /* renamed from: b */
            final AtomicReference<AbstractC17789b> f57541b;

            C18131a(AbstractC18584t<? super T> tVar, AtomicReference<AbstractC17789b> atomicReference) {
                this.f57540a = tVar;
                this.f57541b = atomicReference;
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this.f57541b, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(T t) {
                this.f57540a.onSuccess(t);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onError(Throwable th) {
                this.f57540a.onError(th);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onComplete() {
                this.f57540a.onComplete();
            }
        }
    }
}
