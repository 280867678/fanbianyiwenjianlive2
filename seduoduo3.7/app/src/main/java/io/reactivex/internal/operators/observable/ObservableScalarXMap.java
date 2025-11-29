package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableScalarXMap {

    /* loaded from: classes2.dex */
    public static final class ScalarDisposable<T> extends AtomicInteger implements QueueDisposable<T>, Runnable {

        /* renamed from: a */
        public final Observer<? super T> f38755a;

        /* renamed from: b */
        public final T f38756b;

        public ScalarDisposable(Observer<? super T> observer, T t) {
            this.f38755a = observer;
            this.f38756b = t;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            set(3);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == 3;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f38756b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f38755a.mo118a((Observer<? super T>) ((T) this.f38756b));
                if (get() == 2) {
                    lazySet(3);
                    this.f38755a.mo115c();
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ScalarXMapObservable<T, R> extends Observable<R> {

        /* renamed from: a */
        public final T f38757a;

        /* renamed from: b */
        public final Function<? super T, ? extends ObservableSource<? extends R>> f38758b;

        public ScalarXMapObservable(T t, Function<? super T, ? extends ObservableSource<? extends R>> function) {
            this.f38757a = t;
            this.f38758b = function;
        }

        @Override // io.reactivex.Observable
        /* renamed from: b */
        public void mo120b(Observer<? super R> observer) {
            try {
                ObservableSource<? extends R> apply = this.f38758b.apply((T) this.f38757a);
                ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                ObservableSource<? extends R> observableSource = apply;
                if (observableSource instanceof Callable) {
                    try {
                        Object call = ((Callable) observableSource).call();
                        if (call == null) {
                            EmptyDisposable.m5609a(observer);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(observer, call);
                        observer.mo119a((Disposable) scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        EmptyDisposable.m5606a(th, observer);
                    }
                } else {
                    observableSource.mo4970a(observer);
                }
            } catch (Throwable th2) {
                EmptyDisposable.m5606a(th2, observer);
            }
        }
    }

    public ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, R> boolean m4945a(ObservableSource<T> observableSource, Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function) {
        if (!(observableSource instanceof Callable)) {
            return false;
        }
        try {
            Object obj = (Object) ((Callable) observableSource).call();
            if (obj == 0) {
                EmptyDisposable.m5609a(observer);
                return true;
            }
            try {
                ObservableSource<? extends R> apply = function.apply(obj);
                ObjectHelper.m5573a(apply, "The mapper returned a null ObservableSource");
                ObservableSource<? extends R> observableSource2 = apply;
                if (observableSource2 instanceof Callable) {
                    try {
                        Object call = ((Callable) observableSource2).call();
                        if (call == null) {
                            EmptyDisposable.m5609a(observer);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(observer, call);
                        observer.mo119a((Disposable) scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        Exceptions.m5628b(th);
                        EmptyDisposable.m5606a(th, observer);
                        return true;
                    }
                } else {
                    observableSource2.mo4970a(observer);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                EmptyDisposable.m5606a(th2, observer);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.m5628b(th3);
            EmptyDisposable.m5606a(th3, observer);
            return true;
        }
    }

    /* renamed from: a */
    public static <T, U> Observable<U> m4944a(T t, Function<? super T, ? extends ObservableSource<? extends U>> function) {
        return RxJavaPlugins.m4598a(new ScalarXMapObservable(t, function));
    }
}
