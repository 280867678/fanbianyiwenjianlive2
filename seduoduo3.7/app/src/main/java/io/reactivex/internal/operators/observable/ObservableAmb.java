package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableAmb<T> extends Observable<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T>[] f37948a;

    /* renamed from: b */
    public final Iterable<? extends ObservableSource<? extends T>> f37949b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class AmbInnerObserver<T> extends AtomicReference<Disposable> implements Observer<T> {

        /* renamed from: a */
        public final AmbCoordinator<T> f37953a;

        /* renamed from: b */
        public final int f37954b;

        /* renamed from: c */
        public final Observer<? super T> f37955c;

        /* renamed from: d */
        public boolean f37956d;

        public AmbInnerObserver(AmbCoordinator<T> ambCoordinator, int i, Observer<? super T> observer) {
            this.f37953a = ambCoordinator;
            this.f37954b = i;
            this.f37955c = observer;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (this.f37956d) {
                this.f37955c.mo115c();
            } else if (this.f37953a.m5132a(this.f37954b)) {
                this.f37956d = true;
                this.f37955c.mo115c();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f37956d) {
                this.f37955c.mo118a((Observer<? super T>) t);
            } else if (this.f37953a.m5132a(this.f37954b)) {
                this.f37956d = true;
                this.f37955c.mo118a((Observer<? super T>) t);
            } else {
                get().mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f37956d) {
                this.f37955c.mo117a(th);
            } else if (this.f37953a.m5132a(this.f37954b)) {
                this.f37956d = true;
                this.f37955c.mo117a(th);
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* renamed from: a */
        public void m5130a() {
            DisposableHelper.m5617a(this);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        int i;
        ObservableSource<? extends T>[] observableSourceArr = this.f37948a;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            try {
                i = 0;
                for (ObservableSource<? extends T> observableSource : this.f37949b) {
                    if (observableSource == null) {
                        EmptyDisposable.m5606a(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (i == observableSourceArr.length) {
                        ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(i >> 2) + i];
                        System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, i);
                        observableSourceArr = observableSourceArr2;
                    }
                    i++;
                    observableSourceArr[i] = observableSource;
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                EmptyDisposable.m5606a(th, observer);
                return;
            }
        } else {
            i = observableSourceArr.length;
        }
        if (i == 0) {
            EmptyDisposable.m5609a(observer);
        } else if (i == 1) {
            observableSourceArr[0].mo4970a(observer);
        } else {
            new AmbCoordinator(observer, i).m5131a(observableSourceArr);
        }
    }

    /* loaded from: classes2.dex */
    static final class AmbCoordinator<T> implements Disposable {

        /* renamed from: a */
        public final Observer<? super T> f37950a;

        /* renamed from: b */
        public final AmbInnerObserver<T>[] f37951b;

        /* renamed from: c */
        public final AtomicInteger f37952c = new AtomicInteger();

        public AmbCoordinator(Observer<? super T> observer, int i) {
            this.f37950a = observer;
            this.f37951b = new AmbInnerObserver[i];
        }

        /* renamed from: a */
        public void m5131a(ObservableSource<? extends T>[] observableSourceArr) {
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f37951b;
            int length = ambInnerObserverArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerObserverArr[i] = new AmbInnerObserver<>(this, i2, this.f37950a);
                i = i2;
            }
            this.f37952c.lazySet(0);
            this.f37950a.mo119a((Disposable) this);
            for (int i3 = 0; i3 < length && this.f37952c.get() == 0; i3++) {
                observableSourceArr[i3].mo4970a(ambInnerObserverArr[i3]);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37952c.get() == -1;
        }

        /* renamed from: a */
        public boolean m5132a(int i) {
            int i2 = this.f37952c.get();
            int i3 = 0;
            if (i2 != 0) {
                return i2 == i;
            }
            if (!this.f37952c.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerObserver<T>[] ambInnerObserverArr = this.f37951b;
            int length = ambInnerObserverArr.length;
            while (i3 < length) {
                int i4 = i3 + 1;
                if (i4 != i) {
                    ambInnerObserverArr[i3].m5130a();
                }
                i3 = i4;
            }
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (this.f37952c.get() != -1) {
                this.f37952c.lazySet(-1);
                for (AmbInnerObserver<T> ambInnerObserver : this.f37951b) {
                    ambInnerObserver.m5130a();
                }
            }
        }
    }
}
