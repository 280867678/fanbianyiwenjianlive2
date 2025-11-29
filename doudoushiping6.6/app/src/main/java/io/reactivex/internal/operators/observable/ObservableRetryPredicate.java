package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableRetryPredicate<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17784r<? super Throwable> f57922b;

    /* renamed from: c */
    final long f57923c;

    public ObservableRetryPredicate(AbstractC18590z<T> zVar, long j, AbstractC17784r<? super Throwable> rVar) {
        super(zVar);
        this.f57922b = rVar;
        this.f57923c = j;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        agVar.onSubscribe(sequentialDisposable);
        new RepeatObserver(agVar, this.f57923c, this.f57922b, sequentialDisposable, this.f58049a).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements AbstractC17742ag<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC17742ag<? super T> actual;
        final AbstractC17784r<? super Throwable> predicate;
        long remaining;

        /* renamed from: sa */
        final SequentialDisposable f57924sa;
        final AbstractC17740ae<? extends T> source;

        RepeatObserver(AbstractC17742ag<? super T> agVar, long j, AbstractC17784r<? super Throwable> rVar, SequentialDisposable sequentialDisposable, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.f57924sa = sequentialDisposable;
            this.source = aeVar;
            this.predicate = rVar;
            this.remaining = j;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57924sa.update(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j == 0) {
                this.actual.onError(th);
                return;
            }
            try {
                if (!this.predicate.test(th)) {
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
                while (!this.f57924sa.isDisposed()) {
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
