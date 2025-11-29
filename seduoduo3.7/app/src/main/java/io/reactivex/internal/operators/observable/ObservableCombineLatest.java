package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableCombineLatest<T, R> extends Observable<R> {

    /* renamed from: a */
    public final ObservableSource<? extends T>[] f38091a;

    /* renamed from: b */
    public final Iterable<? extends ObservableSource<? extends T>> f38092b;

    /* renamed from: c */
    public final Function<? super Object[], ? extends R> f38093c;

    /* renamed from: d */
    public final int f38094d;

    /* renamed from: e */
    public final boolean f38095e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {

        /* renamed from: a */
        public final LatestCoordinator<T, R> f38096a;

        /* renamed from: b */
        public final int f38097b;

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.f38096a = latestCoordinator;
            this.f38097b = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38096a.m5108a(this.f38097b);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38096a.m5107a(this.f38097b, (int) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38096a.m5106a(this.f38097b, th);
        }

        /* renamed from: a */
        public void m5109a() {
            DisposableHelper.m5617a(this);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        int i;
        ObservableSource<? extends T>[] observableSourceArr = this.f38091a;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            i = 0;
            for (ObservableSource<? extends T> observableSource : this.f38092b) {
                if (i == observableSourceArr.length) {
                    ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(i >> 2) + i];
                    System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, i);
                    observableSourceArr = observableSourceArr2;
                }
                i++;
                observableSourceArr[i] = observableSource;
            }
        } else {
            i = observableSourceArr.length;
        }
        int i2 = i;
        if (i2 == 0) {
            EmptyDisposable.m5609a(observer);
        } else {
            new LatestCoordinator(observer, this.f38093c, i2, this.f38094d, this.f38095e).m5104a(observableSourceArr);
        }
    }

    /* loaded from: classes2.dex */
    static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final Observer<? super R> f38098a;

        /* renamed from: b */
        public final Function<? super Object[], ? extends R> f38099b;

        /* renamed from: c */
        public final CombinerObserver<T, R>[] f38100c;

        /* renamed from: d */
        public Object[] f38101d;

        /* renamed from: e */
        public final SpscLinkedArrayQueue<Object[]> f38102e;

        /* renamed from: f */
        public final boolean f38103f;

        /* renamed from: g */
        public volatile boolean f38104g;

        /* renamed from: h */
        public volatile boolean f38105h;

        /* renamed from: i */
        public final AtomicThrowable f38106i = new AtomicThrowable();

        /* renamed from: j */
        public int f38107j;

        /* renamed from: k */
        public int f38108k;

        public LatestCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.f38098a = observer;
            this.f38099b = function;
            this.f38103f = z;
            this.f38101d = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.f38100c = combinerObserverArr;
            this.f38102e = new SpscLinkedArrayQueue<>(i2);
        }

        /* renamed from: a */
        public void m5104a(ObservableSource<? extends T>[] observableSourceArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.f38100c;
            int length = combinerObserverArr.length;
            this.f38098a.mo119a((Disposable) this);
            for (int i = 0; i < length && !this.f38105h && !this.f38104g; i++) {
                observableSourceArr[i].mo4970a(combinerObserverArr[i]);
            }
        }

        /* renamed from: b */
        public void m5103b() {
            for (CombinerObserver<T, R> combinerObserver : this.f38100c) {
                combinerObserver.m5109a();
            }
        }

        /* renamed from: c */
        public void m5102c() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object[]> spscLinkedArrayQueue = this.f38102e;
                Observer<? super R> observer = this.f38098a;
                boolean z = this.f38103f;
                int i = 1;
                while (!this.f38104g) {
                    if (z || this.f38106i.get() == null) {
                        boolean z2 = this.f38105h;
                        Object[] poll = spscLinkedArrayQueue.poll();
                        boolean z3 = poll == null;
                        if (z2 && z3) {
                            m5105a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                            Throwable b = this.f38106i.m4695b();
                            if (b == null) {
                                observer.mo115c();
                                return;
                            } else {
                                observer.mo117a(b);
                                return;
                            }
                        } else if (z3) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            try {
                                Object obj = (R) this.f38099b.apply(poll);
                                ObjectHelper.m5573a(obj, "The combiner returned a null value");
                                observer.mo118a((Observer<? super R>) obj);
                            } catch (Throwable th) {
                                Exceptions.m5628b(th);
                                this.f38106i.m4696a(th);
                                m5103b();
                                m5105a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                                observer.mo117a(this.f38106i.m4695b());
                                return;
                            }
                        }
                    } else {
                        m5103b();
                        m5105a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
                        observer.mo117a(this.f38106i.m4695b());
                        return;
                    }
                }
                m5105a((SpscLinkedArrayQueue<?>) spscLinkedArrayQueue);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38104g;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38104g) {
                this.f38104g = true;
                m5103b();
                if (getAndIncrement() == 0) {
                    m5105a((SpscLinkedArrayQueue<?>) this.f38102e);
                }
            }
        }

        /* renamed from: a */
        public void m5105a(SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            synchronized (this) {
                this.f38101d = null;
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m5107a(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.f38101d;
                if (objArr != null) {
                    Object obj = objArr[i];
                    int i2 = this.f38107j;
                    if (obj == null) {
                        i2++;
                        this.f38107j = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.f38102e.offer(objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        m5102c();
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
            if (r1 == r4.length) goto L18;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5106a(int r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                io.reactivex.internal.util.AtomicThrowable r0 = r2.f38106i
                boolean r0 = r0.m4696a(r4)
                if (r0 == 0) goto L36
                boolean r4 = r2.f38103f
                r0 = 1
                if (r4 == 0) goto L2c
                monitor-enter(r2)
                java.lang.Object[] r4 = r2.f38101d     // Catch: java.lang.Throwable -> L29
                if (r4 != 0) goto L14
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
                return
            L14:
                r3 = r4[r3]     // Catch: java.lang.Throwable -> L29
                if (r3 != 0) goto L1a
                r3 = 1
                goto L1b
            L1a:
                r3 = 0
            L1b:
                if (r3 != 0) goto L25
                int r1 = r2.f38108k     // Catch: java.lang.Throwable -> L29
                int r1 = r1 + r0
                r2.f38108k = r1     // Catch: java.lang.Throwable -> L29
                int r4 = r4.length     // Catch: java.lang.Throwable -> L29
                if (r1 != r4) goto L27
            L25:
                r2.f38105h = r0     // Catch: java.lang.Throwable -> L29
            L27:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
                goto L2d
            L29:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L29
                throw r3
            L2c:
                r3 = 1
            L2d:
                if (r3 == 0) goto L32
                r2.m5103b()
            L32:
                r2.m5102c()
                goto L39
            L36:
                io.reactivex.plugins.RxJavaPlugins.m4582b(r4)
            L39:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.m5106a(int, java.lang.Throwable):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
            if (r2 == r0.length) goto L14;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5108a(int r4) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.Object[] r0 = r3.f38101d     // Catch: java.lang.Throwable -> L25
                if (r0 != 0) goto L7
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                return
            L7:
                r4 = r0[r4]     // Catch: java.lang.Throwable -> L25
                r1 = 1
                if (r4 != 0) goto Le
                r4 = 1
                goto Lf
            Le:
                r4 = 0
            Lf:
                if (r4 != 0) goto L19
                int r2 = r3.f38108k     // Catch: java.lang.Throwable -> L25
                int r2 = r2 + r1
                r3.f38108k = r2     // Catch: java.lang.Throwable -> L25
                int r0 = r0.length     // Catch: java.lang.Throwable -> L25
                if (r2 != r0) goto L1b
            L19:
                r3.f38105h = r1     // Catch: java.lang.Throwable -> L25
            L1b:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                if (r4 == 0) goto L21
                r3.m5103b()
            L21:
                r3.m5102c()
                return
            L25:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest.LatestCoordinator.m5108a(int):void");
        }
    }
}
