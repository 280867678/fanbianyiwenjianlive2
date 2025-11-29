package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleFlatMapMaybe<T, R> extends AbstractC18571q<R> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58658a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> f58659b;

    public SingleFlatMapMaybe(AbstractC17761ao<? extends T> aoVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
        this.f58659b = hVar;
        this.f58658a = aoVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f58658a.mo17163a(new FlatMapSingleObserver(tVar, this.f58659b));
    }

    /* loaded from: classes.dex */
    static final class FlatMapSingleObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b {
        private static final long serialVersionUID = -5843758257109742742L;
        final AbstractC18584t<? super R> actual;
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> mapper;

        FlatMapSingleObserver(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends R>> hVar) {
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

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null MaybeSource");
                if (!isDisposed()) {
                    wVar.mo15538a(new C18427a(this, this.actual));
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.actual.onError(th);
        }
    }

    /* renamed from: io.reactivex.internal.operators.single.SingleFlatMapMaybe$a */
    /* loaded from: classes.dex */
    static final class C18427a<R> implements AbstractC18584t<R> {

        /* renamed from: a */
        final AtomicReference<AbstractC17789b> f58660a;

        /* renamed from: b */
        final AbstractC18584t<? super R> f58661b;

        C18427a(AtomicReference<AbstractC17789b> atomicReference, AbstractC18584t<? super R> tVar) {
            this.f58660a = atomicReference;
            this.f58661b = tVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this.f58660a, bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(R r) {
            this.f58661b.onSuccess(r);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f58661b.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f58661b.onComplete();
        }
    }
}
