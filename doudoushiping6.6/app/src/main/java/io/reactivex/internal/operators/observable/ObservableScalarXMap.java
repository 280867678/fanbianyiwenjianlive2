package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableScalarXMap {
    private ObservableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, R> boolean m16726a(AbstractC17740ae<T> aeVar, AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
        if (!(aeVar instanceof Callable)) {
            return false;
        }
        try {
            Object obj = (Object) ((Callable) aeVar).call();
            if (obj == 0) {
                EmptyDisposable.complete(agVar);
                return true;
            }
            try {
                AbstractC17740ae aeVar2 = (AbstractC17740ae) C17871a.m16931a(hVar.apply(obj), "The mapper returned a null ObservableSource");
                if (aeVar2 instanceof Callable) {
                    try {
                        Object call = ((Callable) aeVar2).call();
                        if (call == null) {
                            EmptyDisposable.complete(agVar);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(agVar, call);
                        agVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        EmptyDisposable.error(th, agVar);
                        return true;
                    }
                } else {
                    aeVar2.subscribe(agVar);
                }
                return true;
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                EmptyDisposable.error(th2, agVar);
                return true;
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            EmptyDisposable.error(th3, agVar);
            return true;
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC18590z<U> m16725a(T t, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar) {
        return C17793a.m17093a(new C18224a(t, hVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableScalarXMap$a */
    /* loaded from: classes.dex */
    public static final class C18224a<T, R> extends AbstractC18590z<R> {

        /* renamed from: a */
        final T f57936a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> f57937b;

        C18224a(T t, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar) {
            this.f57936a = t;
            this.f57937b = hVar;
        }

        @Override // io.reactivex.AbstractC18590z
        /* renamed from: a */
        public void mo409a(AbstractC17742ag<? super R> agVar) {
            try {
                AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f57937b.apply((T) this.f57936a), "The mapper returned a null ObservableSource");
                if (aeVar instanceof Callable) {
                    try {
                        Object call = ((Callable) aeVar).call();
                        if (call == null) {
                            EmptyDisposable.complete(agVar);
                            return;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(agVar, call);
                        agVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        EmptyDisposable.error(th, agVar);
                    }
                } else {
                    aeVar.subscribe(agVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, agVar);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class ScalarDisposable<T> extends AtomicInteger implements AbstractC17826j<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final AbstractC17742ag<? super T> observer;
        final T value;

        public ScalarDisposable(AbstractC17742ag<? super T> agVar, T t) {
            this.observer = agVar;
            this.value = t;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            set(3);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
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
    }
}
