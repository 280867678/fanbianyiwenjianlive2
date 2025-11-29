package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p494f.SpscLinkedArrayQueue;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p507y.Disposable;
import io1.reactivex.p508z.Exceptions;

/* loaded from: classes2.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {

    /* renamed from: b */
    public final ObservableSource<? extends T>[] f21164b;

    /* renamed from: c */
    public final Iterable<? extends ObservableSource<? extends T>> f21165c;

    /* renamed from: d */
    public final Function<? super Object[], ? extends R> f21166d;

    /* renamed from: e */
    public final int f21167e;

    /* renamed from: f */
    public final boolean f21168f;

    /* loaded from: classes2.dex */
    public static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {
        public static final long serialVersionUID = -4823716997131257941L;
        public final int index;
        public final LatestCoordinator<T, R> parent;

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.parent = latestCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.parent.innerNext(this.index, t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* loaded from: classes2.dex */
    public static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 8567835998786448817L;
        public int active;
        public volatile boolean cancelled;
        public final Function<? super Object[], ? extends R> combiner;
        public int complete;
        public final boolean delayError;
        public volatile boolean done;
        public final Observer<? super R> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public Object[] latest;
        public final CombinerObserver<T, R>[] observers;
        public final SpscLinkedArrayQueue<Object[]> queue;

        public LatestCoordinator(Observer<? super R> rVar, Function<? super Object[], ? extends R> hVar, int i, int i2, boolean z) {
            this.downstream = rVar;
            this.combiner = hVar;
            this.delayError = z;
            this.latest = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.observers = combinerObserverArr;
            this.queue = new SpscLinkedArrayQueue<>(i2);
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        public void clear(SpscLinkedArrayQueue<?> aVar) {
            synchronized (this) {
                this.latest = null;
            }
            aVar.clear();
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear(this.queue);
                }
            }
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object[]> aVar = this.queue;
                Observer<? super R> rVar = this.downstream;
                boolean z = this.delayError;
                int i = 1;
                while (!this.cancelled) {
                    if (z || this.errors.get() == null) {
                        boolean z2 = this.done;
                        Object[] poll = aVar.poll();
                        boolean z3 = poll == null;
                        if (z2 && z3) {
                            clear(aVar);
                            Throwable terminate = this.errors.terminate();
                            if (terminate == null) {
                                rVar.onComplete();
                                return;
                            } else {
                                rVar.onError(terminate);
                                return;
                            }
                        } else if (z3) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            try {
                                Object obj = (Object) this.combiner.apply(poll);
                                ObjectHelper.m694a(obj, "The combiner returned a null value");
                                rVar.onNext(obj);
                            } catch (Throwable th) {
                                Exceptions.m440b(th);
                                this.errors.addThrowable(th);
                                cancelSources();
                                clear(aVar);
                                rVar.onError(this.errors.terminate());
                                return;
                            }
                        }
                    } else {
                        cancelSources();
                        clear(aVar);
                        rVar.onError(this.errors.terminate());
                        return;
                    }
                }
                clear(aVar);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L_0x0019;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerComplete(int i) {
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr != null) {
                    boolean z = objArr[i] == null;
                    if (!z) {
                        int i2 = this.complete + 1;
                        this.complete = i2;
                    }
                    this.done = true;
                    if (z) {
                        cancelSources();
                    }
                    drain();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L_0x0025;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerError(int i, Throwable th) {
            boolean z;
            if (this.errors.addThrowable(th)) {
                if (this.delayError) {
                    synchronized (this) {
                        Object[] objArr = this.latest;
                        if (objArr != null) {
                            z = objArr[i] == null;
                            if (!z) {
                                int i2 = this.complete + 1;
                                this.complete = i2;
                            }
                            this.done = true;
                        } else {
                            return;
                        }
                    }
                } else {
                    z = true;
                }
                if (z) {
                    cancelSources();
                }
                drain();
                return;
            }
            RxJavaPlugins.m586b(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void innerNext(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr != null) {
                    Object obj = objArr[i];
                    int i2 = this.active;
                    if (obj == null) {
                        i2++;
                        this.active = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.queue.offer(objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        drain();
                    }
                }
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(ObservableSource<? extends T>[] pVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
                pVarArr[i].mo118a(combinerObserverArr[i]);
            }
        }
    }

    public ObservableCombineLatest(ObservableSource<? extends T>[] pVarArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f21164b = pVarArr;
        this.f21165c = iterable;
        this.f21166d = hVar;
        this.f21167e = i;
        this.f21168f = z;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super R> rVar) {
        int i;
        ObservableSource<? extends T>[] pVarArr = this.f21164b;
        if (pVarArr == null) {
            pVarArr = new ObservableSource[8];
            i = 0;
            for (ObservableSource<? extends T> pVar : this.f21165c) {
                if (i == pVarArr.length) {
                    ObservableSource<? extends T>[] pVarArr2 = new ObservableSource[(i >> 2) + i];
                    System.arraycopy(pVarArr, 0, pVarArr2, 0, i);
                    pVarArr = pVarArr2;
                }
                i++;
                pVarArr[i] = pVar;
            }
        } else {
            i = pVarArr.length;
        }
        if (i == 0) {
            EmptyDisposable.complete(rVar);
        } else {
            new LatestCoordinator(rVar, this.f21166d, i, this.f21167e, this.f21168f).subscribe(pVarArr);
        }
    }
}
