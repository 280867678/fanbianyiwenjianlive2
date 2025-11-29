package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class ObservableSkipLast<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final int f57960b;

    public ObservableSkipLast(AbstractC17740ae<T> aeVar, int i) {
        super(aeVar);
        this.f57960b = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new SkipLastObserver(agVar, this.f57960b));
    }

    /* loaded from: classes.dex */
    static final class SkipLastObserver<T> extends ArrayDeque<T> implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -3807491841935125653L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: s */
        AbstractC17789b f57961s;
        final int skip;

        SkipLastObserver(AbstractC17742ag<? super T> agVar, int i) {
            super(i);
            this.actual = agVar;
            this.skip = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57961s, bVar)) {
                this.f57961s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57961s.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57961s.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.skip == size()) {
                this.actual.onNext((T) poll());
            }
            offer(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
