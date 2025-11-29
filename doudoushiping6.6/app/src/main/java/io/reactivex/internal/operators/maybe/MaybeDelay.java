package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class MaybeDelay<T> extends AbstractC18134a<T, T> {

    /* renamed from: b */
    final long f57484b;

    /* renamed from: c */
    final TimeUnit f57485c;

    /* renamed from: d */
    final AbstractC17743ah f57486d;

    public MaybeDelay(AbstractC18587w<T> wVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        super(wVar);
        this.f57484b = j;
        this.f57485c = timeUnit;
        this.f57486d = ahVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super T> tVar) {
        this.f57570a.mo15538a(new DelayMaybeObserver(tVar, this.f57484b, this.f57485c, this.f57486d));
    }

    /* loaded from: classes.dex */
    static final class DelayMaybeObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17789b, AbstractC18584t<T>, Runnable {
        private static final long serialVersionUID = 5566860102500855068L;
        final AbstractC18584t<? super T> actual;
        final long delay;
        Throwable error;
        final AbstractC17743ah scheduler;
        final TimeUnit unit;
        T value;

        DelayMaybeObserver(AbstractC18584t<? super T> tVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.actual = tVar;
            this.delay = j;
            this.unit = timeUnit;
            this.scheduler = ahVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.actual.onError(th);
                return;
            }
            T t = this.value;
            if (t != null) {
                this.actual.onSuccess(t);
            } else {
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            this.value = t;
            schedule();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.error = th;
            schedule();
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            schedule();
        }

        void schedule() {
            DisposableHelper.replace(this, this.scheduler.mo16609a(this, this.delay, this.unit));
        }
    }
}
