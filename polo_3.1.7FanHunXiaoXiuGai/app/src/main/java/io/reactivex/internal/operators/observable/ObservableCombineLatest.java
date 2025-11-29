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
import io1.reactivex.disposables.Disposable;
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
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void innerComplete(int r4) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.Object[] r0 = r3.latest     // Catch: all -> 0x0025
                if (r0 != 0) goto L_0x0007
                monitor-exit(r3)     // Catch: all -> 0x0025
                return
            L_0x0007:
                r4 = r0[r4]     // Catch: all -> 0x0025
                r1 = 1
                if (r4 != 0) goto L_0x000e
                r4 = 1
                goto L_0x000f
            L_0x000e:
                r4 = 0
            L_0x000f:
                if (r4 != 0) goto L_0x0019
                int r2 = r3.complete     // Catch: all -> 0x0025
                int r2 = r2 + r1
                r3.complete = r2     // Catch: all -> 0x0025
                int r0 = r0.length     // Catch: all -> 0x0025
                if (r2 != r0) goto L_0x001b
            L_0x0019:
                r3.done = r1     // Catch: all -> 0x0025
            L_0x001b:
                monitor-exit(r3)     // Catch: all -> 0x0025
                if (r4 == 0) goto L_0x0021
                r3.cancelSources()
            L_0x0021:
                r3.drain()
                return
            L_0x0025:
                r4 = move-exception
                monitor-exit(r3)     // Catch: all -> 0x0025
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerComplete(int):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L_0x0025;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void innerError(int r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                io.reactivex.internal.util.AtomicThrowable r0 = r2.errors
                boolean r0 = r0.addThrowable(r4)
                if (r0 == 0) goto L_0x0036
                boolean r4 = r2.delayError
                r0 = 1
                if (r4 == 0) goto L_0x002c
                monitor-enter(r2)
                java.lang.Object[] r4 = r2.latest     // Catch: all -> 0x0029
                if (r4 != 0) goto L_0x0014
                monitor-exit(r2)     // Catch: all -> 0x0029
                return
            L_0x0014:
                r3 = r4[r3]     // Catch: all -> 0x0029
                if (r3 != 0) goto L_0x001a
                r3 = 1
                goto L_0x001b
            L_0x001a:
                r3 = 0
            L_0x001b:
                if (r3 != 0) goto L_0x0025
                int r1 = r2.complete     // Catch: all -> 0x0029
                int r1 = r1 + r0
                r2.complete = r1     // Catch: all -> 0x0029
                int r4 = r4.length     // Catch: all -> 0x0029
                if (r1 != r4) goto L_0x0027
            L_0x0025:
                r2.done = r0     // Catch: all -> 0x0029
            L_0x0027:
                monitor-exit(r2)     // Catch: all -> 0x0029
                goto L_0x002d
            L_0x0029:
                r3 = move-exception
                monitor-exit(r2)     // Catch: all -> 0x0029
                throw r3
            L_0x002c:
                r3 = 1
            L_0x002d:
                if (r3 == 0) goto L_0x0032
                r2.cancelSources()
            L_0x0032:
                r2.drain()
                goto L_0x0039
            L_0x0036:
                p481f.p482a.p500e0.RxJavaPlugins.m586b(r4)
            L_0x0039:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.innerError(int, java.lang.Throwable):void");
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
