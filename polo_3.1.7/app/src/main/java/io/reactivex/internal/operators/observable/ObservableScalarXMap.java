package io.reactivex.internal.operators.observable;

import f.a.a0.h;
import f.a.b0.b.b;
import f.a.b0.c.f;
import f.a.m;
import f.a.p;
import f.a.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableScalarXMap {

    /* loaded from: classes2.dex */
    public static final class ScalarDisposable<T> extends AtomicInteger implements f<T>, Runnable {
        public static final int FUSED = 1;
        public static final int ON_COMPLETE = 3;
        public static final int ON_NEXT = 2;
        public static final int START = 0;
        public static final long serialVersionUID = 3880992722410194083L;
        public final r<? super T> observer;
        public final T value;

        public ScalarDisposable(r<? super T> rVar, T t) {
            this.observer = rVar;
            this.value = t;
        }

        @Override // f.a.b0.c.k
        public void clear() {
            lazySet(3);
        }

        @Override // f.a.y.b
        public void dispose() {
            set(3);
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // f.a.b0.c.k
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // f.a.b0.c.k
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // f.a.b0.c.k
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // f.a.b0.c.g
        public int requestFusion(int i2) {
            if ((i2 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext((T) this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    /* loaded from: classes2.dex */
    public static final class a<T, R> extends m<R> {

        /* renamed from: b  reason: collision with root package name */
        public final T f14898b;

        /* renamed from: c  reason: collision with root package name */
        public final h<? super T, ? extends p<? extends R>> f14899c;

        public a(T t, h<? super T, ? extends p<? extends R>> hVar) {
            this.f14898b = t;
            this.f14899c = hVar;
        }

        @Override // f.a.m
        public void b(r<? super R> rVar) {
            try {
                Object apply = this.f14899c.apply((T) this.f14898b);
                b.a(apply, "The mapper returned a null ObservableSource");
                p pVar = (p) apply;
                if (pVar instanceof Callable) {
                    try {
                        Object call = ((Callable) pVar).call();
                        if (call == null) {
                            EmptyDisposable.complete(rVar);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(rVar, call);
                        rVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
                        EmptyDisposable.error(th, rVar);
                    }
                } else {
                    pVar.a(rVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, rVar);
            }
        }
    }

    public static <T, R> boolean a(p<T> pVar, r<? super R> rVar, h<? super T, ? extends p<? extends R>> hVar) {
        if (!(pVar instanceof Callable)) {
            return false;
        }
        try {
            Object obj = (Object) ((Callable) pVar).call();
            if (obj == 0) {
                EmptyDisposable.complete(rVar);
                return true;
            }
            try {
                Object apply = hVar.apply(obj);
                b.a(apply, "The mapper returned a null ObservableSource");
                p pVar2 = (p) apply;
                if (pVar2 instanceof Callable) {
                    try {
                        Object call = ((Callable) pVar2).call();
                        if (call == null) {
                            EmptyDisposable.complete(rVar);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(rVar, call);
                        rVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        f.a.z.a.b(th);
                        EmptyDisposable.error(th, rVar);
                        return true;
                    }
                } else {
                    pVar2.a(rVar);
                }
                return true;
            } catch (Throwable th2) {
                f.a.z.a.b(th2);
                EmptyDisposable.error(th2, rVar);
                return true;
            }
        } catch (Throwable th3) {
            f.a.z.a.b(th3);
            EmptyDisposable.error(th3, rVar);
            return true;
        }
    }

    public static <T, U> m<U> a(T t, h<? super T, ? extends p<? extends U>> hVar) {
        return f.a.e0.a.a(new a(t, hVar));
    }
}
