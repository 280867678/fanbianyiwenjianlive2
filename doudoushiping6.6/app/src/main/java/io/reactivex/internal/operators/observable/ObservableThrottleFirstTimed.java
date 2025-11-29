package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.C18560l;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableThrottleFirstTimed<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f57986b;

    /* renamed from: c */
    final TimeUnit f57987c;

    /* renamed from: d */
    final AbstractC17743ah f57988d;

    public ObservableThrottleFirstTimed(AbstractC17740ae<T> aeVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(aeVar);
        this.f57986b = j;
        this.f57987c = timeUnit;
        this.f57988d = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new DebounceTimedObserver(new C18560l(agVar), this.f57986b, this.f57987c, this.f57988d.mo16608b()));
    }

    /* loaded from: classes.dex */
    static final class DebounceTimedObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 786994795061867455L;
        final AbstractC17742ag<? super T> actual;
        boolean done;
        volatile boolean gate;

        /* renamed from: s */
        AbstractC17789b f57989s;
        final long timeout;
        final TimeUnit unit;
        final AbstractC17743ah.AbstractC17746c worker;

        DebounceTimedObserver(AbstractC17742ag<? super T> agVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar) {
            this.actual = agVar;
            this.timeout = j;
            this.unit = timeUnit;
            this.worker = cVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57989s, bVar)) {
                this.f57989s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.gate && !this.done) {
                this.gate = true;
                this.actual.onNext(t);
                AbstractC17789b bVar = get();
                if (bVar != null) {
                    bVar.dispose();
                }
                DisposableHelper.replace(this, this.worker.mo16603a(this, this.timeout, this.unit));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.gate = false;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
            this.worker.dispose();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.actual.onComplete();
                this.worker.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57989s.dispose();
            this.worker.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.worker.isDisposed();
        }
    }
}
