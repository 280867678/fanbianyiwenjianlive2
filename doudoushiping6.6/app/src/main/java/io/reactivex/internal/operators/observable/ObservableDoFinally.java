package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class ObservableDoFinally<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17767a f57793b;

    public ObservableDoFinally(AbstractC17740ae<T> aeVar, AbstractC17767a aVar) {
        super(aeVar);
        this.f57793b = aVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new DoFinallyObserver(agVar, this.f57793b));
    }

    /* loaded from: classes.dex */
    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements AbstractC17742ag<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC17742ag<? super T> actual;

        /* renamed from: d */
        AbstractC17789b f57794d;
        final AbstractC17767a onFinally;

        /* renamed from: qd */
        AbstractC17826j<T> f57795qd;
        boolean syncFused;

        DoFinallyObserver(AbstractC17742ag<? super T> agVar, AbstractC17767a aVar) {
            this.actual = agVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57794d, bVar)) {
                this.f57794d = bVar;
                if (bVar instanceof AbstractC17826j) {
                    this.f57795qd = (AbstractC17826j) bVar;
                }
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.actual.onComplete();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57794d.dispose();
            runFinally();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57794d.isDisposed();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            AbstractC17826j<T> jVar = this.f57795qd;
            if (jVar == null || (i & 4) != 0) {
                return 0;
            }
            int requestFusion = jVar.requestFusion(i);
            if (requestFusion != 0) {
                boolean z = true;
                if (requestFusion != 1) {
                    z = false;
                }
                this.syncFused = z;
            }
            return requestFusion;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f57795qd.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f57795qd.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll = this.f57795qd.poll();
            if (poll == null && this.syncFused) {
                runFinally();
            }
            return poll;
        }

        void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
