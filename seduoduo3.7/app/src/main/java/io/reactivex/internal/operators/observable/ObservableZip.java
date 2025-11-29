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
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableZip<T, R> extends Observable<R> {

    /* renamed from: a */
    public final ObservableSource<? extends T>[] f39158a;

    /* renamed from: b */
    public final Iterable<? extends ObservableSource<? extends T>> f39159b;

    /* renamed from: c */
    public final Function<? super Object[], ? extends R> f39160c;

    /* renamed from: d */
    public final int f39161d;

    /* renamed from: e */
    public final boolean f39162e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ZipObserver<T, R> implements Observer<T> {

        /* renamed from: a */
        public final ZipCoordinator<T, R> f39169a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f39170b;

        /* renamed from: c */
        public volatile boolean f39171c;

        /* renamed from: d */
        public Throwable f39172d;

        /* renamed from: e */
        public final AtomicReference<Disposable> f39173e = new AtomicReference<>();

        public ZipObserver(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.f39169a = zipCoordinator;
            this.f39170b = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this.f39173e, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f39171c = true;
            this.f39169a.m4880f();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f39170b.offer(t);
            this.f39169a.m4880f();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f39172d = th;
            this.f39171c = true;
            this.f39169a.m4880f();
        }

        /* renamed from: a */
        public void m4879a() {
            DisposableHelper.m5617a(this.f39173e);
        }
    }

    public ObservableZip(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.f39158a = observableSourceArr;
        this.f39159b = iterable;
        this.f39160c = function;
        this.f39161d = i;
        this.f39162e = z;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        int i;
        ObservableSource<? extends T>[] observableSourceArr = this.f39158a;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            i = 0;
            for (ObservableSource<? extends T> observableSource : this.f39159b) {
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
        if (i == 0) {
            EmptyDisposable.m5609a(observer);
        } else {
            new ZipCoordinator(observer, this.f39160c, i, this.f39162e).m4884a(observableSourceArr, this.f39161d);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final Observer<? super R> f39163a;

        /* renamed from: b */
        public final Function<? super Object[], ? extends R> f39164b;

        /* renamed from: c */
        public final ZipObserver<T, R>[] f39165c;

        /* renamed from: d */
        public final T[] f39166d;

        /* renamed from: e */
        public final boolean f39167e;

        /* renamed from: f */
        public volatile boolean f39168f;

        public ZipCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, boolean z) {
            this.f39163a = observer;
            this.f39164b = function;
            this.f39165c = new ZipObserver[i];
            this.f39166d = (T[]) new Object[i];
            this.f39167e = z;
        }

        /* renamed from: a */
        public void m4884a(ObservableSource<? extends T>[] observableSourceArr, int i) {
            ZipObserver<T, R>[] zipObserverArr = this.f39165c;
            int length = zipObserverArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                zipObserverArr[i2] = new ZipObserver<>(this, i);
            }
            lazySet(0);
            this.f39163a.mo119a((Disposable) this);
            for (int i3 = 0; i3 < length && !this.f39168f; i3++) {
                observableSourceArr[i3].mo4970a(zipObserverArr[i3]);
            }
        }

        /* renamed from: b */
        public void m4883b() {
            m4881e();
            m4882c();
        }

        /* renamed from: c */
        public void m4882c() {
            for (ZipObserver<T, R> zipObserver : this.f39165c) {
                zipObserver.m4879a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39168f;
        }

        /* renamed from: e */
        public void m4881e() {
            for (ZipObserver<T, R> zipObserver : this.f39165c) {
                zipObserver.f39170b.clear();
            }
        }

        /* renamed from: f */
        public void m4880f() {
            Throwable th;
            if (getAndIncrement() == 0) {
                ZipObserver<T, R>[] zipObserverArr = this.f39165c;
                Observer<? super R> observer = this.f39163a;
                T[] tArr = this.f39166d;
                boolean z = this.f39167e;
                int i = 1;
                while (true) {
                    int i2 = 0;
                    int i3 = 0;
                    for (ZipObserver<T, R> zipObserver : zipObserverArr) {
                        if (tArr[i3] == null) {
                            boolean z2 = zipObserver.f39171c;
                            T poll = zipObserver.f39170b.poll();
                            boolean z3 = poll == null;
                            if (m4885a(z2, z3, observer, z, zipObserver)) {
                                return;
                            }
                            if (!z3) {
                                tArr[i3] = poll;
                            } else {
                                i2++;
                            }
                        } else if (zipObserver.f39171c && !z && (th = zipObserver.f39172d) != null) {
                            this.f39168f = true;
                            m4883b();
                            observer.mo117a(th);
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
                            Object obj = (R) this.f39164b.apply(tArr.clone());
                            ObjectHelper.m5573a(obj, "The zipper returned a null value");
                            observer.mo118a((Observer<? super R>) obj);
                            Arrays.fill(tArr, (Object) null);
                        } catch (Throwable th2) {
                            Exceptions.m5628b(th2);
                            m4883b();
                            observer.mo117a(th2);
                            return;
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f39168f) {
                this.f39168f = true;
                m4882c();
                if (getAndIncrement() == 0) {
                    m4881e();
                }
            }
        }

        /* renamed from: a */
        public boolean m4885a(boolean z, boolean z2, Observer<? super R> observer, boolean z3, ZipObserver<?, ?> zipObserver) {
            if (this.f39168f) {
                m4883b();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = zipObserver.f39172d;
                    if (th != null) {
                        this.f39168f = true;
                        m4883b();
                        observer.mo117a(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.f39168f = true;
                        m4883b();
                        observer.mo115c();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = zipObserver.f39172d;
                    this.f39168f = true;
                    m4883b();
                    if (th2 != null) {
                        observer.mo117a(th2);
                    } else {
                        observer.mo115c();
                    }
                    return true;
                }
            }
        }
    }
}
