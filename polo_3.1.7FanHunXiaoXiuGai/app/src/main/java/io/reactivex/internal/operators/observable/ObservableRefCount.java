package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p485a.ResettableConnectable;
import io1.reactivex.p484b0.p489e.p493d.ObservablePublishClassic;
import io1.reactivex.p498c0.ConnectableObservable;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* loaded from: classes2.dex */
public final class ObservableRefCount<T> extends Observable<T> {

    /* renamed from: b */
    public final ConnectableObservable<T> f21208b;

    /* renamed from: c */
    public final int f21209c;

    /* renamed from: d */
    public final long f21210d;

    /* renamed from: e */
    public final TimeUnit f21211e;

    /* renamed from: f */
    public final AbstractC6211s f21212f;

    /* renamed from: g */
    public RefConnection f21213g;

    /* loaded from: classes2.dex */
    public static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {
        public static final long serialVersionUID = -4552101107598366241L;
        public boolean connected;
        public boolean disconnectedEarly;
        public final ObservableRefCount<?> parent;
        public long subscriberCount;
        public Disposable timer;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.m111e(this);
        }

        public void accept(Disposable bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
            synchronized (this.parent) {
                if (this.disconnectedEarly) {
                    ((ResettableConnectable) this.parent.f21208b).mo117a(bVar);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
        public static final long serialVersionUID = -7419642935409022375L;
        public final RefConnection connection;
        public final Observer<? super T> downstream;
        public final ObservableRefCount<T> parent;
        public Disposable upstream;

        public RefCountObserver(Observer<? super T> rVar, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = rVar;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.m115a(this.connection);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.m112d(this.connection);
                this.downstream.onComplete();
            }
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.m112d(this.connection);
                this.downstream.onError(th);
                return;
            }
            RxJavaPlugins.m586b(th);
        }

        @Override // p481f.p482a.Observer
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableRefCount(ConnectableObservable<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    /* renamed from: a */
    public void m115a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f21213g != null && this.f21213g == refConnection) {
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0 && refConnection.connected) {
                    if (this.f21210d == 0) {
                        m111e(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.timer = sequentialDisposable;
                    sequentialDisposable.replace(this.f21212f.mo451a(refConnection, this.f21210d, this.f21211e));
                }
            }
        }
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f21213g;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f21213g = refConnection;
            }
            long j = refConnection.subscriberCount;
            if (j == 0 && refConnection.timer != null) {
                refConnection.timer.dispose();
            }
            long j2 = j + 1;
            refConnection.subscriberCount = j2;
            z = true;
            if (refConnection.connected || j2 != this.f21209c) {
                z = false;
            } else {
                refConnection.connected = true;
            }
        }
        this.f21208b.mo118a((Observer) new RefCountObserver(rVar, this, refConnection));
        if (z) {
            this.f21208b.mo116c(refConnection);
        }
    }

    /* renamed from: c */
    public void m113c(RefConnection refConnection) {
        ConnectableObservable<T> aVar = this.f21208b;
        if (aVar instanceof Disposable) {
            ((Disposable) aVar).dispose();
        } else if (aVar instanceof ResettableConnectable) {
            ((ResettableConnectable) aVar).mo117a(refConnection.get());
        }
    }

    /* renamed from: d */
    public void m112d(RefConnection refConnection) {
        synchronized (this) {
            if (this.f21208b instanceof ObservablePublishClassic) {
                if (this.f21213g != null && this.f21213g == refConnection) {
                    this.f21213g = null;
                    m114b(refConnection);
                }
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0) {
                    m113c(refConnection);
                }
            } else if (this.f21213g != null && this.f21213g == refConnection) {
                m114b(refConnection);
                long j2 = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j2;
                if (j2 == 0) {
                    this.f21213g = null;
                    m113c(refConnection);
                }
            }
        }
    }

    /* renamed from: e */
    public void m111e(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f21213g) {
                this.f21213g = null;
                Disposable bVar = refConnection.get();
                DisposableHelper.dispose(refConnection);
                if (this.f21208b instanceof Disposable) {
                    ((Disposable) this.f21208b).dispose();
                } else if (this.f21208b instanceof ResettableConnectable) {
                    if (bVar == null) {
                        refConnection.disconnectedEarly = true;
                    } else {
                        ((ResettableConnectable) this.f21208b).mo117a(bVar);
                    }
                }
            }
        }
    }

    public ObservableRefCount(ConnectableObservable<T> aVar, int i, long j, TimeUnit timeUnit, AbstractC6211s sVar) {
        this.f21208b = aVar;
        this.f21209c = i;
        this.f21210d = j;
        this.f21211e = timeUnit;
        this.f21212f = sVar;
    }

    /* renamed from: b */
    public void m114b(RefConnection refConnection) {
        Disposable bVar = refConnection.timer;
        if (bVar != null) {
            bVar.dispose();
            refConnection.timer = null;
        }
    }
}
