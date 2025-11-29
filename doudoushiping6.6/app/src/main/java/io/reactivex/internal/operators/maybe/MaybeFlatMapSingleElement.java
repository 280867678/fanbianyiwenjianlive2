package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

@AbstractC17757d
/* loaded from: classes.dex */
public final class MaybeFlatMapSingleElement<T, R> extends AbstractC18571q<R> {

    /* renamed from: a */
    final AbstractC18587w<T> f57523a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> f57524b;

    public MaybeFlatMapSingleElement(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
        this.f57523a = wVar;
        this.f57524b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f57523a.mo15538a(new FlatMapMaybeObserver(tVar, this.f57524b));
    }

    /* loaded from: classes.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = 4827726964688405508L;
        final AbstractC18584t<? super R> actual;
        final AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> mapper;

        FlatMapMaybeObserver(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends AbstractC17761ao<? extends R>> hVar) {
            this.actual = tVar;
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
                ((AbstractC17761ao) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null SingleSource")).mo17163a(new C18126a(this, this.actual));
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
            this.actual.onComplete();
        }
    }

    /* renamed from: io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement$a */
    /* loaded from: classes.dex */
    static final class C18126a<R> implements AbstractC17751al<R> {

        /* renamed from: a */
        final AtomicReference<AbstractC17789b> f57525a;

        /* renamed from: b */
        final AbstractC18584t<? super R> f57526b;

        C18126a(AtomicReference<AbstractC17789b> atomicReference, AbstractC18584t<? super R> tVar) {
            this.f57525a = atomicReference;
            this.f57526b = tVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f57525a, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(R r) {
            this.f57526b.onSuccess(r);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f57526b.onError(th);
        }
    }
}
