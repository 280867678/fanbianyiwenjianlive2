package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p487c.QueueDisposable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservableScalarXMap {

    /* loaded from: classes2.dex */
    public static final class ScalarDisposable<T> extends AtomicInteger implements QueueDisposable<T>, Runnable {
        public static final int FUSED = 1;
        public static final int ON_COMPLETE = 3;
        public static final int ON_NEXT = 2;
        public static final int START = 0;
        public static final long serialVersionUID = 3880992722410194083L;
        public final Observer<? super T> observer;
        public final T value;

        public ScalarDisposable(Observer<? super T> rVar, T t) {
            this.observer = rVar;
            this.value = t;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public void clear() {
            lazySet(3);
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            set(3);
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // p481f.p482a.p484b0.p487c.SimpleQueue
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // p481f.p482a.p484b0.p487c.QueueFuseable
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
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

    /* renamed from: io.reactivex.internal.operators.observable.ObservableScalarXMap$a */
    /* loaded from: classes2.dex */
    public static final class C6352a<T, R> extends Observable<R> {

        /* renamed from: b */
        public final T f21216b;

        /* renamed from: c */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f21217c;

        public C6352a(T t, Function<? super T, ? extends ObservableSource<? extends R>> hVar) {
            this.f21216b = t;
            this.f21217c = hVar;
        }

        @Override // p481f.p482a.Observable
        /* renamed from: b */
        public void mo100b(Observer<? super R> rVar) {
            try {
                Object apply = this.f21217c.apply((T) this.f21216b);
                ObjectHelper.m694a(apply, "The mapper returned a null ObservableSource");
                ObservableSource pVar = (ObservableSource) apply;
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
                        Exceptions.m440b(th);
                        EmptyDisposable.error(th, rVar);
                    }
                } else {
                    pVar.mo118a(rVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, rVar);
            }
        }
    }

    /* renamed from: a */
    public static <T, R> boolean m110a(ObservableSource<T> pVar, Observer<? super R> rVar, Function<? super T, ? extends ObservableSource<? extends R>> hVar) {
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
                ObjectHelper.m694a(apply, "The mapper returned a null ObservableSource");
                ObservableSource pVar2 = (ObservableSource) apply;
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
                        Exceptions.m440b(th);
                        EmptyDisposable.error(th, rVar);
                        return true;
                    }
                } else {
                    pVar2.mo118a(rVar);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                EmptyDisposable.error(th2, rVar);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.m440b(th3);
            EmptyDisposable.error(th3, rVar);
            return true;
        }
    }

    /* renamed from: a */
    public static <T, U> Observable<U> m109a(T t, Function<? super T, ? extends ObservableSource<? extends U>> hVar) {
        return RxJavaPlugins.m595a(new C6352a(t, hVar));
    }
}
