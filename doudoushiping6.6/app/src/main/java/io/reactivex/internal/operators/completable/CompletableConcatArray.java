package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class CompletableConcatArray extends AbstractC17725a {

    /* renamed from: a */
    final AbstractC17814g[] f56581a;

    public CompletableConcatArray(AbstractC17814g[] gVarArr) {
        this.f56581a = gVarArr;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(dVar, this.f56581a);
        dVar.onSubscribe(concatInnerObserver.f56582sd);
        concatInnerObserver.next();
    }

    /* loaded from: classes.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements AbstractC17785d {
        private static final long serialVersionUID = -7965400327305809232L;
        final AbstractC17785d actual;
        int index;

        /* renamed from: sd */
        final SequentialDisposable f56582sd = new SequentialDisposable();
        final AbstractC17814g[] sources;

        ConcatInnerObserver(AbstractC17785d dVar, AbstractC17814g[] gVarArr) {
            this.actual = dVar;
            this.sources = gVarArr;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56582sd.replace(bVar);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17785d
        public void onComplete() {
            next();
        }

        void next() {
            if (!this.f56582sd.isDisposed() && getAndIncrement() == 0) {
                AbstractC17814g[] gVarArr = this.sources;
                while (!this.f56582sd.isDisposed()) {
                    int i = this.index;
                    this.index = i + 1;
                    if (i == gVarArr.length) {
                        this.actual.onComplete();
                        return;
                    }
                    gVarArr[i].mo16999a(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }
}
