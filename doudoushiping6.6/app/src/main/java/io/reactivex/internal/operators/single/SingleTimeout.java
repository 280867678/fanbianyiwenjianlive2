package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class SingleTimeout<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58677a;

    /* renamed from: b */
    final long f58678b;

    /* renamed from: c */
    final TimeUnit f58679c;

    /* renamed from: d */
    final AbstractC17743ah f58680d;

    /* renamed from: e */
    final AbstractC17761ao<? extends T> f58681e;

    public SingleTimeout(AbstractC17761ao<T> aoVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, AbstractC17761ao<? extends T> aoVar2) {
        this.f58677a = aoVar;
        this.f58678b = j;
        this.f58679c = timeUnit;
        this.f58680d = ahVar;
        this.f58681e = aoVar2;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(alVar, this.f58681e);
        alVar.onSubscribe(timeoutMainObserver);
        DisposableHelper.replace(timeoutMainObserver.task, this.f58680d.mo16609a(timeoutMainObserver, this.f58678b, this.f58679c));
        this.f58677a.mo17163a(timeoutMainObserver);
    }

    /* loaded from: classes.dex */
    static final class TimeoutMainObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T>, AbstractC17789b, Runnable {
        private static final long serialVersionUID = 37497744973048446L;
        final AbstractC17751al<? super T> actual;
        final TimeoutFallbackObserver<T> fallback;
        AbstractC17761ao<? extends T> other;
        final AtomicReference<AbstractC17789b> task = new AtomicReference<>();

        /* loaded from: classes.dex */
        static final class TimeoutFallbackObserver<T> extends AtomicReference<AbstractC17789b> implements AbstractC17751al<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            final AbstractC17751al<? super T> actual;

            TimeoutFallbackObserver(AbstractC17751al<? super T> alVar) {
                this.actual = alVar;
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSubscribe(AbstractC17789b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onSuccess(T t) {
                this.actual.onSuccess(t);
            }

            @Override // io.reactivex.AbstractC17751al
            public void onError(Throwable th) {
                this.actual.onError(th);
            }
        }

        TimeoutMainObserver(AbstractC17751al<? super T> alVar, AbstractC17761ao<? extends T> aoVar) {
            this.actual = alVar;
            this.other = aoVar;
            if (aoVar != null) {
                this.fallback = new TimeoutFallbackObserver<>(alVar);
            } else {
                this.fallback = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC17789b bVar = get();
            if (bVar != DisposableHelper.DISPOSED && compareAndSet(bVar, DisposableHelper.DISPOSED)) {
                if (bVar != null) {
                    bVar.dispose();
                }
                AbstractC17761ao<? extends T> aoVar = this.other;
                if (aoVar == null) {
                    this.actual.onError(new TimeoutException());
                    return;
                }
                this.other = null;
                aoVar.mo17163a(this.fallback);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            AbstractC17789b bVar = get();
            if (bVar != DisposableHelper.DISPOSED && compareAndSet(bVar, DisposableHelper.DISPOSED)) {
                DisposableHelper.dispose(this.task);
                this.actual.onSuccess(t);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            AbstractC17789b bVar = get();
            if (bVar == DisposableHelper.DISPOSED || !compareAndSet(bVar, DisposableHelper.DISPOSED)) {
                C17793a.m17090a(th);
                return;
            }
            DisposableHelper.dispose(this.task);
            this.actual.onError(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.task);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.dispose(timeoutFallbackObserver);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }
    }
}
