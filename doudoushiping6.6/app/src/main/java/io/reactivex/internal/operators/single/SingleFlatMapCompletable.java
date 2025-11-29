package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleFlatMapCompletable<T> extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17761ao<T> f58648a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17814g> f58649b;

    public SingleFlatMapCompletable(AbstractC17761ao<T> aoVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
        this.f58648a = aoVar;
        this.f58649b = hVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(dVar, this.f58649b);
        dVar.onSubscribe(flatMapCompletableObserver);
        this.f58648a.mo17163a(flatMapCompletableObserver);
    }

    /* loaded from: classes.dex */
    static final class FlatMapCompletableObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17785d, AbstractC17789b {
        private static final long serialVersionUID = -2177128922851101253L;
        final AbstractC17785d actual;
        final AbstractC17774h<? super T, ? extends AbstractC17814g> mapper;

        FlatMapCompletableObserver(AbstractC17785d dVar, AbstractC17774h<? super T, ? extends AbstractC17814g> hVar) {
            this.actual = dVar;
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
            DisposableHelper.replace(this, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                AbstractC17814g gVar = (AbstractC17814g) C17871a.m16931a(this.mapper.apply(t), "The mapper returned a null CompletableSource");
                if (!isDisposed()) {
                    gVar.mo16999a(this);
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

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
