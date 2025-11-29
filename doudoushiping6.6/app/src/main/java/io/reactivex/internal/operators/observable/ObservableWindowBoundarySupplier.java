package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p470e.C17793a;
import io.reactivex.subjects.UnicastSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableWindowBoundarySupplier<T, B> extends AbstractC18238a<T, AbstractC18590z<T>> {

    /* renamed from: b */
    final Callable<? extends AbstractC17740ae<B>> f58025b;

    /* renamed from: c */
    final int f58026c;

    public ObservableWindowBoundarySupplier(AbstractC17740ae<T> aeVar, Callable<? extends AbstractC17740ae<B>> callable, int i) {
        super(aeVar);
        this.f58025b = callable;
        this.f58026c = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super AbstractC18590z<T>> agVar) {
        this.f58049a.subscribe(new WindowBoundaryMainObserver(agVar, this.f58026c, this.f58025b));
    }

    /* loaded from: classes.dex */
    static final class WindowBoundaryMainObserver<T, B> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b, Runnable {
        static final C18234a<Object, Object> BOUNDARY_DISPOSED = new C18234a<>(null);
        static final Object NEXT_WINDOW = new Object();
        private static final long serialVersionUID = 2233020065421370272L;
        final int capacityHint;
        volatile boolean done;
        final AbstractC17742ag<? super AbstractC18590z<T>> downstream;
        final Callable<? extends AbstractC17740ae<B>> other;
        AbstractC17789b upstream;
        UnicastSubject<T> window;
        final AtomicReference<C18234a<T, B>> boundaryObserver = new AtomicReference<>();
        final AtomicInteger windows = new AtomicInteger(1);
        final MpscLinkedQueue<Object> queue = new MpscLinkedQueue<>();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicBoolean stopWindows = new AtomicBoolean();

        WindowBoundaryMainObserver(AbstractC17742ag<? super AbstractC18590z<T>> agVar, int i, Callable<? extends AbstractC17740ae<B>> callable) {
            this.downstream = agVar;
            this.capacityHint = i;
            this.other = callable;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
                this.queue.offer(NEXT_WINDOW);
                drain();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            disposeBoundary();
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            disposeBoundary();
            this.done = true;
            drain();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.stopWindows.compareAndSet(false, true)) {
                disposeBoundary();
                if (this.windows.decrementAndGet() == 0) {
                    this.upstream.dispose();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void disposeBoundary() {
            AbstractC17789b bVar = (AbstractC17789b) this.boundaryObserver.getAndSet(BOUNDARY_DISPOSED);
            if (bVar != null && bVar != BOUNDARY_DISPOSED) {
                bVar.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.stopWindows.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.windows.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        void innerNext(C18234a<T, B> aVar) {
            this.boundaryObserver.compareAndSet(aVar, null);
            this.queue.offer(NEXT_WINDOW);
            drain();
        }

        void innerError(Throwable th) {
            this.upstream.dispose();
            if (this.errors.addThrowable(th)) {
                this.done = true;
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        void innerComplete() {
            this.upstream.dispose();
            this.done = true;
            drain();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC17742ag<? super AbstractC18590z<T>> agVar = this.downstream;
                MpscLinkedQueue<Object> mpscLinkedQueue = this.queue;
                AtomicThrowable atomicThrowable = this.errors;
                int i = 1;
                while (this.windows.get() != 0) {
                    UnicastSubject<T> unicastSubject = this.window;
                    boolean z = this.done;
                    if (!z || atomicThrowable.get() == null) {
                        Object poll = mpscLinkedQueue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable terminate = atomicThrowable.terminate();
                            if (terminate == null) {
                                if (unicastSubject != 0) {
                                    this.window = null;
                                    unicastSubject.onComplete();
                                }
                                agVar.onComplete();
                                return;
                            }
                            if (unicastSubject != 0) {
                                this.window = null;
                                unicastSubject.onError(terminate);
                            }
                            agVar.onError(terminate);
                            return;
                        } else if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else if (poll != NEXT_WINDOW) {
                            unicastSubject.onNext(poll);
                        } else {
                            if (unicastSubject != 0) {
                                this.window = null;
                                unicastSubject.onComplete();
                            }
                            if (!this.stopWindows.get()) {
                                UnicastSubject<T> a = UnicastSubject.m15597a(this.capacityHint, (Runnable) this);
                                this.window = a;
                                this.windows.getAndIncrement();
                                try {
                                    AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.other.call(), "The other Callable returned a null ObservableSource");
                                    C18234a<T, B> aVar = new C18234a<>(this);
                                    if (this.boundaryObserver.compareAndSet(null, aVar)) {
                                        aeVar.subscribe(aVar);
                                        agVar.onNext(a);
                                    }
                                } catch (Throwable th) {
                                    C17797a.m17024b(th);
                                    atomicThrowable.addThrowable(th);
                                    this.done = true;
                                }
                            }
                        }
                    } else {
                        mpscLinkedQueue.clear();
                        Throwable terminate2 = atomicThrowable.terminate();
                        if (unicastSubject != 0) {
                            this.window = null;
                            unicastSubject.onError(terminate2);
                        }
                        agVar.onError(terminate2);
                        return;
                    }
                }
                mpscLinkedQueue.clear();
                this.window = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier$a */
    /* loaded from: classes.dex */
    public static final class C18234a<T, B> extends AbstractC18552d<B> {

        /* renamed from: a */
        final WindowBoundaryMainObserver<T, B> f58027a;

        /* renamed from: b */
        boolean f58028b;

        C18234a(WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
            this.f58027a = windowBoundaryMainObserver;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(B b) {
            if (!this.f58028b) {
                this.f58028b = true;
                dispose();
                this.f58027a.innerNext(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58028b) {
                C17793a.m17090a(th);
                return;
            }
            this.f58028b = true;
            this.f58027a.innerError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58028b) {
                this.f58028b = true;
                this.f58027a.innerComplete();
            }
        }
    }
}
