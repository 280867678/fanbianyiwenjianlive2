package io.reactivex.internal.operators.completable;

import io.reactivex.AbstractC17725a;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC17814g;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class CompletableConcatIterable extends AbstractC17725a {

    /* renamed from: a */
    final Iterable<? extends AbstractC17814g> f56583a;

    public CompletableConcatIterable(Iterable<? extends AbstractC17814g> iterable) {
        this.f56583a = iterable;
    }

    @Override // io.reactivex.AbstractC17725a
    /* renamed from: b */
    public void mo15648b(AbstractC17785d dVar) {
        try {
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(dVar, (Iterator) C17871a.m16931a(this.f56583a.iterator(), "The iterator returned is null"));
            dVar.onSubscribe(concatInnerObserver.f56584sd);
            concatInnerObserver.next();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, dVar);
        }
    }

    /* loaded from: classes.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements AbstractC17785d {
        private static final long serialVersionUID = -7965400327305809232L;
        final AbstractC17785d actual;

        /* renamed from: sd */
        final SequentialDisposable f56584sd = new SequentialDisposable();
        final Iterator<? extends AbstractC17814g> sources;

        ConcatInnerObserver(AbstractC17785d dVar, Iterator<? extends AbstractC17814g> it2) {
            this.actual = dVar;
            this.sources = it2;
        }

        @Override // io.reactivex.AbstractC17785d
        public void onSubscribe(AbstractC17789b bVar) {
            this.f56584sd.replace(bVar);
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
            if (!this.f56584sd.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends AbstractC17814g> it2 = this.sources;
                while (!this.f56584sd.isDisposed()) {
                    try {
                        if (!it2.hasNext()) {
                            this.actual.onComplete();
                            return;
                        }
                        try {
                            ((AbstractC17814g) C17871a.m16931a(it2.next(), "The CompletableSource returned is null")).mo16999a(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            this.actual.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        this.actual.onError(th2);
                        return;
                    }
                }
            }
        }
    }
}
