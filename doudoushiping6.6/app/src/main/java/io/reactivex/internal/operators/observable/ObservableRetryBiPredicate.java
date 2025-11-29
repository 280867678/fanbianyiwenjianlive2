package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17770d;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableRetryBiPredicate<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17770d<? super Integer, ? super Throwable> f57920b;

    public ObservableRetryBiPredicate(AbstractC18590z<T> zVar, AbstractC17770d<? super Integer, ? super Throwable> dVar) {
        super(zVar);
        this.f57920b = dVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        agVar.onSubscribe(sequentialDisposable);
        new RetryBiObserver(agVar, this.f57920b, sequentialDisposable, this.f58049a).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RetryBiObserver<T> extends AtomicInteger implements AbstractC17742ag<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC17742ag<? super T> actual;
        final AbstractC17770d<? super Integer, ? super Throwable> predicate;
        int retries;

        /* renamed from: sa */
        final SequentialDisposable f57921sa;
        final AbstractC17740ae<? extends T> source;

        RetryBiObserver(AbstractC17742ag<? super T> agVar, AbstractC17770d<? super Integer, ? super Throwable> dVar, SequentialDisposable sequentialDisposable, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.f57921sa = sequentialDisposable;
            this.source = aeVar;
            this.predicate = dVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57921sa.update(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            try {
                AbstractC17770d<? super Integer, ? super Throwable> dVar = this.predicate;
                int i = this.retries + 1;
                this.retries = i;
                if (!dVar.mo16929a(Integer.valueOf(i), th)) {
                    this.actual.onError(th);
                } else {
                    subscribeNext();
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.actual.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.actual.onComplete();
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f57921sa.isDisposed()) {
                    this.source.subscribe(this);
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            }
        }
    }
}
