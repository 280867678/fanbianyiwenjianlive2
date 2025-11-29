package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17737ab;
import io.reactivex.AbstractC17738ac;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17772f;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableCreate<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17738ac<T> f57781a;

    public ObservableCreate(AbstractC17738ac<T> acVar) {
        this.f57781a = acVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        CreateEmitter createEmitter = new CreateEmitter(agVar);
        agVar.onSubscribe(createEmitter);
        try {
            this.f57781a.subscribe(createEmitter);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            createEmitter.onError(th);
        }
    }

    /* loaded from: classes.dex */
    static final class CreateEmitter<T> extends AtomicReference<AbstractC17789b> implements AbstractC17737ab<T>, AbstractC17789b {
        private static final long serialVersionUID = -3434801548987643227L;
        final AbstractC17742ag<? super T> observer;

        CreateEmitter(AbstractC17742ag<? super T> agVar) {
            this.observer = agVar;
        }

        @Override // io.reactivex.AbstractC17816i
        public void onNext(T t) {
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (!isDisposed()) {
                this.observer.onNext(t);
            }
        }

        @Override // io.reactivex.AbstractC17816i
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                C17793a.m17090a(th);
            }
        }

        /* JADX WARN: Finally extract failed */
        @Override // io.reactivex.AbstractC17737ab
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

        @Override // io.reactivex.AbstractC17816i
        public void onComplete() {
            if (!isDisposed()) {
                try {
                    this.observer.onComplete();
                } finally {
                    dispose();
                }
            }
        }

        @Override // io.reactivex.AbstractC17737ab
        public void setDisposable(AbstractC17789b bVar) {
            DisposableHelper.set(this, bVar);
        }

        @Override // io.reactivex.AbstractC17737ab
        public void setCancellable(AbstractC17772f fVar) {
            setDisposable(new CancellableDisposable(fVar));
        }

        @Override // io.reactivex.AbstractC17737ab
        public AbstractC17737ab<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.AbstractC17737ab, io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    /* loaded from: classes.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements AbstractC17737ab<T> {
        private static final long serialVersionUID = 4883307006032401862L;
        volatile boolean done;
        final AbstractC17737ab<T> emitter;
        final AtomicThrowable error = new AtomicThrowable();
        final C18470a<T> queue = new C18470a<>(16);

        @Override // io.reactivex.AbstractC17737ab
        public AbstractC17737ab<T> serialize() {
            return this;
        }

        SerializedEmitter(AbstractC17737ab<T> abVar) {
            this.emitter = abVar;
        }

        @Override // io.reactivex.AbstractC17816i
        public void onNext(T t) {
            if (!this.emitter.isDisposed() && !this.done) {
                if (t == null) {
                    onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    return;
                }
                if (get() != 0 || !compareAndSet(0, 1)) {
                    C18470a<T> aVar = this.queue;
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

        @Override // io.reactivex.AbstractC17816i
        public void onError(Throwable th) {
            if (!tryOnError(th)) {
                C17793a.m17090a(th);
            }
        }

        @Override // io.reactivex.AbstractC17737ab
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

        @Override // io.reactivex.AbstractC17816i
        public void onComplete() {
            if (!this.emitter.isDisposed() && !this.done) {
                this.done = true;
                drain();
            }
        }

        void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        void drainLoop() {
            AbstractC17737ab<T> abVar = this.emitter;
            C18470a<T> aVar = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            int i = 1;
            while (!abVar.isDisposed()) {
                if (atomicThrowable.get() != null) {
                    aVar.clear();
                    abVar.onError(atomicThrowable.terminate());
                    return;
                }
                boolean z = this.done;
                T poll = aVar.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    abVar.onComplete();
                    return;
                } else if (z2) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    abVar.onNext(poll);
                }
            }
            aVar.clear();
        }

        @Override // io.reactivex.AbstractC17737ab
        public void setDisposable(AbstractC17789b bVar) {
            this.emitter.setDisposable(bVar);
        }

        @Override // io.reactivex.AbstractC17737ab
        public void setCancellable(AbstractC17772f fVar) {
            this.emitter.setCancellable(fVar);
        }

        @Override // io.reactivex.AbstractC17737ab, io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.emitter.isDisposed();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.emitter.toString();
        }
    }
}
