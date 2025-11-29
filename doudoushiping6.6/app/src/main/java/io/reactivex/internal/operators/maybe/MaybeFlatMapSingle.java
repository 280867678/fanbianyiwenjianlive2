package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeFlatMapSingle<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final AbstractC18587w<T> f57519a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> f57520b;

    public MaybeFlatMapSingle(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        this.f57519a = wVar;
        this.f57520b = hVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        this.f57519a.mo15538a(new FlatMapMaybeObserver(alVar, this.f57520b));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4827726964688405508L;
        final AbstractC17751al<? super R> actual;
        final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> mapper;

        FlatMapMaybeObserver(AbstractC17751al<? super R> alVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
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

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                AbstractC17761ao aoVar = (AbstractC17761ao) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null SingleSource");
                if (!isDisposed()) {
                    aoVar.mo17163a(new C18125a(this, this.actual));
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onError(new NoSuchElementException());
        }
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapSingle$a */
    /* loaded from: classes.dex */
    static final class C18125a<R> implements AbstractC17751al<R> {

        /* renamed from: a */
        final AtomicReference<AbstractC17789b> f57521a;

        /* renamed from: b */
        final AbstractC17751al<? super R> f57522b;

        C18125a(AtomicReference<AbstractC17789b> atomicReference, AbstractC17751al<? super R> alVar) {
            this.f57521a = atomicReference;
            this.f57522b = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f57521a, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(R r) {
            this.f57522b.onSuccess(r);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f57522b.onError(th);
        }
    }
}
