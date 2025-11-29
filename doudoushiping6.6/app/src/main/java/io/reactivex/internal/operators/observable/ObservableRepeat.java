package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableRepeat<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57897b;

    public ObservableRepeat(AbstractC18590z<T> zVar, long j) {
        super(zVar);
        this.f57897b = j;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        agVar.onSubscribe(sequentialDisposable);
        long j = this.f57897b;
        long j2 = Long.MAX_VALUE;
        if (j != Long.MAX_VALUE) {
            j2 = j - 1;
        }
        new RepeatObserver(agVar, j2, sequentialDisposable, this.f58049a).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RepeatObserver<T> extends AtomicInteger implements AbstractC17742ag<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC17742ag<? super T> actual;
        long remaining;

        /* renamed from: sd */
        final SequentialDisposable f57898sd;
        final AbstractC17740ae<? extends T> source;

        RepeatObserver(AbstractC17742ag<? super T> agVar, long j, SequentialDisposable sequentialDisposable, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.f57898sd = sequentialDisposable;
            this.source = aeVar;
            this.remaining = j;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57898sd.replace(bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            long j = this.remaining;
            if (j != Long.MAX_VALUE) {
                this.remaining = j - 1;
            }
            if (j != 0) {
                subscribeNext();
            } else {
                this.actual.onComplete();
            }
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                while (!this.f57898sd.isDisposed()) {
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
