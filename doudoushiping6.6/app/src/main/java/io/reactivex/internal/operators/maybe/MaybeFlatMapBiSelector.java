package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractC18134a<T, R> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends U>> f57504b;

    /* renamed from: c */
    final AbstractC17769c<? super T, ? super U, ? extends R> f57505c;

    public MaybeFlatMapBiSelector(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        super(wVar);
        this.f57504b = hVar;
        this.f57505c = cVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        this.f57570a.mo15538a(new FlatMapBiMainObserver(tVar, this.f57504b, this.f57505c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapBiMainObserver<T, U, R> implements AbstractC17789b, AbstractC18584t<T> {

        /* renamed from: a */
        final AbstractC17774h<? super T, ? extends AbstractC18587w<? extends U>> f57506a;

        /* renamed from: b */
        final InnerObserver<T, U, R> f57507b;

        FlatMapBiMainObserver(AbstractC18584t<? super R> tVar, AbstractC17774h<? super T, ? extends AbstractC18587w<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
            this.f57507b = new InnerObserver<>(tVar, cVar);
            this.f57506a = hVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this.f57507b);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.f57507b.get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this.f57507b, bVar)) {
                this.f57507b.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                AbstractC18587w wVar = (AbstractC18587w) C17871a.m16931a(this.f57506a.apply(t), "The mapper returned a null MaybeSource");
                if (DisposableHelper.replace(this.f57507b, null)) {
                    InnerObserver<T, U, R> innerObserver = this.f57507b;
                    innerObserver.value = t;
                    wVar.mo15538a(innerObserver);
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57507b.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57507b.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.f57507b.actual.onComplete();
        }

        /* loaded from: classes.dex */
        static final class InnerObserver<T, U, R> extends AtomicReference<AbstractC17789b> implements AbstractC18584t<U> {
            private static final long serialVersionUID = -2897979525538174559L;
            final AbstractC18584t<? super R> actual;
            final AbstractC17769c<? super T, ? super U, ? extends R> resultSelector;
            T value;

            InnerObserver(AbstractC18584t<? super R> tVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
                this.actual = tVar;
                this.resultSelector = cVar;
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC18584t
            public void onSuccess(U u) {
                T t = this.value;
                this.value = null;
                try {
                    this.actual.onSuccess(C17871a.m16931a(this.resultSelector.apply(t, u), "The resultSelector returned a null value"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.actual.onError(th);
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
    }
}
