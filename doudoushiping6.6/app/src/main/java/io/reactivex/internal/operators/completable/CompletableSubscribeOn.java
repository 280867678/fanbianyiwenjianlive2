package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class CompletableSubscribeOn extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g f56602a;

    /* renamed from: b */
    final AbstractC17743ah f56603b;

    public CompletableSubscribeOn(AbstractC17814g gVar, AbstractC17743ah ahVar) {
        this.f56602a = gVar;
        this.f56603b = ahVar;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    protected void mo15648b(AbstractC17785d dVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(dVar, this.f56602a);
        dVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.f56603b.mo16610a(subscribeOnObserver));
    }

    /* loaded from: classes.dex */
    static final class SubscribeOnObserver extends AtomicReference<AbstractC17789b> implements AbstractC17785d, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final AbstractC17785d actual;
        final AbstractC17814g source;
        final SequentialDisposable task = new SequentialDisposable();

        SubscribeOnObserver(AbstractC17785d dVar, AbstractC17814g gVar) {
            this.actual = dVar;
            this.source = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.mo16999a(this);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
