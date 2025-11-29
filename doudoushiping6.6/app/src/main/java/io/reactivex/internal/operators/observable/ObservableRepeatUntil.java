package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17771e;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableRepeatUntil<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17771e f57899b;

    public ObservableRepeatUntil(AbstractC18590z<T> zVar, AbstractC17771e eVar) {
        super(zVar);
        this.f57899b = eVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        agVar.onSubscribe(sequentialDisposable);
        new RepeatUntilObserver(agVar, this.f57899b, sequentialDisposable, this.f58049a).subscribeNext();
    }

    /* loaded from: classes.dex */
    static final class RepeatUntilObserver<T> extends AtomicInteger implements AbstractC17742ag<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: sd */
        final SequentialDisposable f57900sd;
        final AbstractC17740ae<? extends T> source;
        final AbstractC17771e stop;

        RepeatUntilObserver(AbstractC17742ag<? super T> agVar, AbstractC17771e eVar, SequentialDisposable sequentialDisposable, AbstractC17740ae<? extends T> aeVar) {
            this.actual = agVar;
            this.f57900sd = sequentialDisposable;
            this.source = aeVar;
            this.stop = eVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57900sd.replace(bVar);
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
            try {
                if (this.stop.getAsBoolean()) {
                    this.actual.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        void subscribeNext() {
            if (getAndIncrement() == 0) {
                int i = 1;
                do {
                    this.source.subscribe(this);
                    i = addAndGet(-i);
                } while (i != 0);
            }
        }
    }
}
