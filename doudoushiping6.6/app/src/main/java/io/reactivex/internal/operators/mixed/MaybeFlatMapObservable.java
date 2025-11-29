package io.reactivex.internal.operators.mixed;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeFlatMapObservable<T, R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC18587w<T> f57699a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> f57700b;

    public MaybeFlatMapObservable(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        this.f57699a = wVar;
        this.f57700b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(agVar, this.f57700b);
        agVar.onSubscribe(flatMapObserver);
        this.f57699a.mo15538a(flatMapObserver);
    }

    /* loaded from: classes.dex */
    static final class FlatMapObserver<T, R> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<R>, AbstractC17789b, AbstractC18584t<T> {
        private static final long serialVersionUID = -8948264376121066672L;
        final AbstractC17742ag<? super R> downstream;
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> mapper;

        FlatMapObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
            this.downstream = agVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.replace(this, bVar);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                ((AbstractC17740ae) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.downstream.onError(th);
            }
        }
    }
}
