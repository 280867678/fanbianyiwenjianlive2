package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17822f;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeSwitchIfEmptySingle<T> extends AbstractC17748ai<T> implements AbstractC17822f<T> {

    /* renamed from: a */
    final AbstractC18587w<T> f57542a;

    /* renamed from: b */
    final AbstractC17761ao<? extends T> f57543b;

    public MaybeSwitchIfEmptySingle(AbstractC18587w<T> wVar, AbstractC17761ao<? extends T> aoVar) {
        this.f57542a = wVar;
        this.f57543b = aoVar;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17822f
    /* renamed from: N_ */
    public AbstractC18587w<T> mo16795N_() {
        return this.f57542a;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f57542a.mo15538a(new SwitchIfEmptyMaybeObserver(alVar, this.f57543b));
    }

    /* loaded from: classes.dex */
    static final class SwitchIfEmptyMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4603919676453758899L;
        final AbstractC17751al<? super T> actual;
        final AbstractC17761ao<? extends T> other;

        SwitchIfEmptyMaybeObserver(AbstractC17751al<? super T> alVar, AbstractC17761ao<? extends T> aoVar) {
            this.actual = alVar;
            this.other = aoVar;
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
                this.other.mo17163a(new C18132a(this.actual, this));
            }
        }

        /* renamed from: io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver$a */
        /* loaded from: classes.dex */
        static final class C18132a<T> implements AbstractC17751al<T> {

            /* renamed from: a */
            final AbstractC17751al<? super T> f57544a;

            /* renamed from: b */
            final AtomicReference<AbstractC17789b> f57545b;

            C18132a(AbstractC17751al<? super T> alVar, AtomicReference<AbstractC17789b> atomicReference) {
                this.f57544a = alVar;
                this.f57545b = atomicReference;
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this.f57545b, bVar);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSuccess(T t) {
                this.f57544a.onSuccess(t);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onError(Throwable th) {
                this.f57544a.onError(th);
            }
        }
    }
}
