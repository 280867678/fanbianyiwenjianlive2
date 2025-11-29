package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleFlatMap<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58644a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> f58645b;

    public SingleFlatMap(AbstractC17761ao<? extends T> aoVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        this.f58645b = hVar;
        this.f58644a = aoVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        this.f58644a.mo17163a(new SingleFlatMapCallback(alVar, this.f58645b));
    }

    /* loaded from: classes.dex */
    static final class SingleFlatMapCallback<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = 3258103020495908596L;
        final AbstractC17751al<? super R> actual;
        final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> mapper;

        SingleFlatMapCallback(AbstractC17751al<? super R> alVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
            this.actual = alVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                AbstractC17761ao aoVar = (AbstractC17761ao) C17871a.m16931a(this.mapper.apply(t), "The single returned by the mapper is null");
                if (!isDisposed()) {
                    aoVar.mo17163a(new C18426a(this, this.actual));
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        /* renamed from: io.reactivex.internal.operators.single.SingleFlatMap$SingleFlatMapCallback$a */
        /* loaded from: classes.dex */
        static final class C18426a<R> implements AbstractC17751al<R> {

            /* renamed from: a */
            final AtomicReference<AbstractC17789b> f58646a;

            /* renamed from: b */
            final AbstractC17751al<? super R> f58647b;

            C18426a(AtomicReference<AbstractC17789b> atomicReference, AbstractC17751al<? super R> alVar) {
                this.f58646a = atomicReference;
                this.f58647b = alVar;
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.replace(this.f58646a, bVar);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSuccess(R r) {
                this.f58647b.onSuccess(r);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onError(Throwable th) {
                this.f58647b.onError(th);
            }
        }
    }
}
