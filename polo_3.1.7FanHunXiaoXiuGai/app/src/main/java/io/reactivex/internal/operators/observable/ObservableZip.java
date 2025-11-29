package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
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
public final class ObservableZip<T, R> extends Observable<R> {

    /* renamed from: b */
    public final ObservableSource<? extends T>[] f21228b;

    /* renamed from: c */
    public final Iterable<? extends ObservableSource<? extends T>> f21229c;

    /* renamed from: d */
    public final Function<? super Object[], ? extends R> f21230d;

    /* renamed from: e */
    public final int f21231e;

    /* renamed from: f */
    public final boolean f21232f;

    /* loaded from: classes2.dex */
    public static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 2983708048395377667L;
        public volatile boolean cancelled;
        public final boolean delayError;
        public final Observer<? super R> downstream;
        public final C6354a<T, R>[] observers;
        public final T[] row;
        public final Function<? super Object[], ? extends R> zipper;

        public ZipCoordinator(Observer<? super R> rVar, Function<? super Object[], ? extends R> hVar, int i, boolean z) {
            this.downstream = rVar;
            this.zipper = hVar;
            this.observers = new C6354a[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (C6354a<T, R> aVar : this.observers) {
                aVar.m108a();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, Observer<? super R> rVar, boolean z3, C6354a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = aVar.f21236e;
                    if (th != null) {
                        this.cancelled = true;
                        cancel();
                        rVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.cancelled = true;
                        cancel();
                        rVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = aVar.f21236e;
                    this.cancelled = true;
                    cancel();
                    if (th2 != null) {
                        rVar.onError(th2);
                    } else {
                        rVar.onComplete();
                    }
                    return true;
                }
            }
        }

        public void clear() {
            for (C6354a<T, R> aVar : this.observers) {
                aVar.f21234c.clear();
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelSources();
                if (getAndIncrement() == 0) {
                    clear();
                }
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() == 0) {
                C6354a<T, R>[] aVarArr = this.observers;
                Observer<? super R> rVar = this.downstream;
                T[] tArr = this.row;
                boolean z = this.delayError;
                int i = 1;
                while (true) {
                    int i2 = 0;
                    int i3 = 0;
                    for (C6354a<T, R> aVar : aVarArr) {
                        if (tArr[i3] == null) {
                            boolean z2 = aVar.f21235d;
                            T poll = aVar.f21234c.poll();
                            boolean z3 = poll == null;
                            if (checkTerminated(z2, z3, rVar, z, aVar)) {
                                return;
                            }
                            if (!z3) {
                                tArr[i3] = poll;
                            } else {
                                i2++;
                            }
                        } else if (aVar.f21235d && !z && (th = aVar.f21236e) != null) {
                            this.cancelled = true;
                            cancel();
                            rVar.onError(th);
                            return;
                        }
                        i3++;
                    }
                    if (i2 != 0) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            Object obj = (Object) this.zipper.apply(tArr.clone());
                            ObjectHelper.m694a(obj, "The zipper returned a null value");
                            rVar.onNext(obj);
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th2) {
                            Exceptions.m440b(th2);
                            cancel();
                            rVar.onError(th2);
                            return;
                        }
                    }
                }
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(ObservableSource<? extends T>[] pVarArr, int i) {
            C6354a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                aVarArr[i2] = new C6354a<>(this, i);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                pVarArr[i3].mo118a(aVarArr[i3]);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableZip$a */
    /* loaded from: classes2.dex */
    public static final class C6354a<T, R> implements Observer<T> {

        /* renamed from: b */
        public final ZipCoordinator<T, R> f21233b;

        /* renamed from: c */
        public final SpscLinkedArrayQueue<T> f21234c;

        /* renamed from: d */
        public volatile boolean f21235d;

        /* renamed from: e */
        public Throwable f21236e;

        /* renamed from: f */
        public final AtomicReference<Disposable> f21237f = new AtomicReference<>();

        public C6354a(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.f21233b = zipCoordinator;
            this.f21234c = new SpscLinkedArrayQueue<>(i);
        }

        /* renamed from: a */
        public void m108a() {
            DisposableHelper.dispose(this.f21237f);
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            this.f21235d = true;
            this.f21233b.drain();
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            this.f21236e = th;
            this.f21235d = true;
            this.f21233b.drain();
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.f21234c.offer(t);
            this.f21233b.drain();
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            DisposableHelper.setOnce(this.f21237f, bVar);
        }
    }

    public ObservableZip(ObservableSource<? extends T>[] pVarArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f21228b = pVarArr;
        this.f21229c = iterable;
        this.f21230d = hVar;
        this.f21231e = i;
        this.f21232f = z;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super R> rVar) {
        int i;
        ObservableSource<? extends T>[] pVarArr = this.f21228b;
        if (pVarArr == null) {
            pVarArr = new ObservableSource[8];
            i = 0;
            for (ObservableSource<? extends T> pVar : this.f21229c) {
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
            new ZipCoordinator(rVar, this.f21230d, i, this.f21232f).subscribe(pVarArr, this.f21231e);
        }
    }
}
