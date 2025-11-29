package io.reactivex.internal.operators.observable;

import f.a.a0.d;
import f.a.e0.a;
import f.a.m;
import f.a.n;
import f.a.o;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableCreate<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final o<T> f14855b;

    /* loaded from: classes2.dex */
    public static final class CreateEmitter<T> extends AtomicReference<b> implements n<T>, b {
        public static final long serialVersionUID = -3434801548987643227L;
        public final r<? super T> observer;

        public CreateEmitter(r<? super T> rVar) {
            this.observer = rVar;
        }

        @Override // f.a.y.b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // f.a.n, f.a.y.b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // f.a.e
        public void onComplete() {
            if (!isDisposed()) {
                try {
                    this.observer.onComplete();
                } finally {
                    dispose();
                }
            }
        }

        @Override // f.a.e
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                a.b(th);
            }
        }

        @Override // f.a.e
        public void onNext(T t) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (!isDisposed()) {
                this.observer.onNext(t);
            }
        }

        public n<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // f.a.n
        public void setCancellable(d dVar) {
            setDisposable(new CancellableDisposable(dVar));
        }

        @Override // f.a.n
        public void setDisposable(b bVar) {
            DisposableHelper.set(this, bVar);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", CreateEmitter.class.getSimpleName(), super.toString());
        }

        /* JADX WARN: Finally extract failed */
        public boolean tryOnError(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.observer.onError(th);
                dispose();
                return true;
            } catch (Throwable th2) {
                dispose();
                throw th2;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class SerializedEmitter<T> extends AtomicInteger implements n<T> {
        public static final long serialVersionUID = 4883307006032401862L;
        public volatile boolean done;
        public final n<T> emitter;
        public final AtomicThrowable error = new AtomicThrowable();
        public final f.a.b0.f.a<T> queue = new f.a.b0.f.a<>(16);

        public SerializedEmitter(n<T> nVar) {
            this.emitter = nVar;
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            n<T> nVar = this.emitter;
            f.a.b0.f.a<T> aVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int i2 = 1;
            while (!nVar.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    aVar.clear();
                    nVar.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z = this.done;
                T poll = aVar.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    nVar.onComplete();
                    return;
                } else if (z2) {
                    i2 = addAndGet(-i2);
                    if (i2 == 0) {
                        return;
                    }
                } else {
                    nVar.onNext(poll);
                }
            }
            aVar.clear();
        }

        @Override // f.a.n, f.a.y.b
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // f.a.e
        public void onComplete() {
            if (!this.emitter.isDisposed() && !this.done) {
                this.done = true;
                drain();
            }
        }

        @Override // f.a.e
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                a.b(th);
            }
        }

        @Override // f.a.e
        public void onNext(T t) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (t == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    f.a.b0.f.a<T> aVar = this.queue;
                    synchronized (aVar) {
                        aVar.offer(t);
                    }
                    if (getAndIncrement() != 0) {
                        return;
                    }
                } else {
                    this.emitter.onNext(t);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                drainLoop();
            }
        }

        public n<T> serialize() {
            return this;
        }

        @Override // f.a.n
        public void setCancellable(d dVar) {
            this.emitter.setCancellable(dVar);
        }

        @Override // f.a.n
        public void setDisposable(b bVar) {
            this.emitter.setDisposable(bVar);
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }

        public boolean tryOnError(Throwable th) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                if (this.error.addThrowable(th)) {
                    this.done = true;
                    drain();
                    return true;
                }
            }
            return false;
        }
    }

    public ObservableCreate(o<T> oVar) {
        this.f14855b = oVar;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        CreateEmitter createEmitter = new CreateEmitter(rVar);
        rVar.onSubscribe(createEmitter);
        try {
            this.f14855b.subscribe(createEmitter);
        } catch (Throwable th) {
            f.a.z.a.b(th);
            createEmitter.onError(th);
        }
    }
}
