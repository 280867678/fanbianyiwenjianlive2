package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class ObservableTakeLast<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final int f57976b;

    public ObservableTakeLast(AbstractC17740ae<T> aeVar, int i) {
        super(aeVar);
        this.f57976b = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new TakeLastObserver(agVar, this.f57976b));
    }

    /* loaded from: classes.dex */
    static final class TakeLastObserver<T> extends ArrayDeque<T> implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = 7240042530241604978L;
        final AbstractC17742ag<? super T> actual;
        volatile boolean cancelled;
        final int count;

        /* renamed from: s */
        AbstractC17789b f57977s;

        TakeLastObserver(AbstractC17742ag<? super T> agVar, int i) {
            this.actual = agVar;
            this.count = i;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57977s, bVar)) {
                this.f57977s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (this.count == size()) {
                poll();
            }
            offer(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            AbstractC17742ag<? super T> agVar = this.actual;
            while (!this.cancelled) {
                Object obj = (T) poll();
                if (obj != null) {
                    agVar.onNext(obj);
                } else if (!this.cancelled) {
                    agVar.onComplete();
                    return;
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.f57977s.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }
    }
}
