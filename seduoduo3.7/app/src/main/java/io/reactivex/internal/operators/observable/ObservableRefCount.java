package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableRefCount<T> extends Observable<T> {

    /* renamed from: a */
    public final ConnectableObservable<T> f38643a;

    /* renamed from: b */
    public final int f38644b;

    /* renamed from: c */
    public final long f38645c;

    /* renamed from: d */
    public final TimeUnit f38646d;

    /* renamed from: e */
    public final Scheduler f38647e;

    /* renamed from: f */
    public RefConnection f38648f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {

        /* renamed from: a */
        public final ObservableRefCount<?> f38649a;

        /* renamed from: b */
        public Disposable f38650b;

        /* renamed from: c */
        public long f38651c;

        /* renamed from: d */
        public boolean f38652d;

        /* renamed from: e */
        public boolean f38653e;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
            this.f38649a = observableRefCount;
        }

        /* renamed from: a */
        public void accept(Disposable disposable) throws Exception {
            DisposableHelper.m5616a(this, disposable);
            synchronized (this.f38649a) {
                if (this.f38653e) {
                    ((ResettableConnectable) this.f38649a.f38643a).mo4982b(disposable);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38649a.m4994c(this);
        }
    }

    /* loaded from: classes2.dex */
    static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38654a;

        /* renamed from: b */
        public final ObservableRefCount<T> f38655b;

        /* renamed from: c */
        public final RefConnection f38656c;

        /* renamed from: d */
        public Disposable f38657d;

        public RefCountObserver(Observer<? super T> observer, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.f38654a = observer;
            this.f38655b = observableRefCount;
            this.f38656c = refConnection;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38654a.mo118a((Observer<? super T>) t);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (compareAndSet(false, true)) {
                this.f38655b.m4995b(this.f38656c);
                this.f38654a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38657d.mo123d();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (compareAndSet(false, true)) {
                this.f38655b.m4995b(this.f38656c);
                this.f38654a.mo117a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f38657d.mo124a();
            if (compareAndSet(false, true)) {
                this.f38655b.m4996a(this.f38656c);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38657d, disposable)) {
                this.f38657d = disposable;
                this.f38654a.mo119a((Disposable) this);
            }
        }
    }

    /* renamed from: a */
    public void m4996a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f38648f != null && this.f38648f == refConnection) {
                long j = refConnection.f38651c - 1;
                refConnection.f38651c = j;
                if (j == 0 && refConnection.f38652d) {
                    if (this.f38645c == 0) {
                        m4994c(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.f38650b = sequentialDisposable;
                    sequentialDisposable.m5600a(this.f38647e.mo4750a(refConnection, this.f38645c, this.f38646d));
                }
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f38648f;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f38648f = refConnection;
            }
            long j = refConnection.f38651c;
            if (j == 0 && refConnection.f38650b != null) {
                refConnection.f38650b.mo124a();
            }
            long j2 = j + 1;
            refConnection.f38651c = j2;
            z = true;
            if (refConnection.f38652d || j2 != this.f38644b) {
                z = false;
            } else {
                refConnection.f38652d = true;
            }
        }
        this.f38643a.mo4970a(new RefCountObserver(observer, this, refConnection));
        if (z) {
            this.f38643a.mo4623b((Consumer<? super Disposable>) refConnection);
        }
    }

    /* renamed from: c */
    public void m4994c(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.f38651c == 0 && refConnection == this.f38648f) {
                this.f38648f = null;
                Disposable disposable = refConnection.get();
                DisposableHelper.m5617a(refConnection);
                if (this.f38643a instanceof Disposable) {
                    ((Disposable) this.f38643a).mo124a();
                } else if (this.f38643a instanceof ResettableConnectable) {
                    if (disposable == null) {
                        refConnection.f38653e = true;
                    } else {
                        ((ResettableConnectable) this.f38643a).mo4982b(disposable);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m4995b(RefConnection refConnection) {
        synchronized (this) {
            if (this.f38648f != null && this.f38648f == refConnection) {
                this.f38648f = null;
                if (refConnection.f38650b != null) {
                    refConnection.f38650b.mo124a();
                }
            }
            long j = refConnection.f38651c - 1;
            refConnection.f38651c = j;
            if (j == 0) {
                if (this.f38643a instanceof Disposable) {
                    ((Disposable) this.f38643a).mo124a();
                } else if (this.f38643a instanceof ResettableConnectable) {
                    ((ResettableConnectable) this.f38643a).mo4982b(refConnection.get());
                }
            }
        }
    }
}
