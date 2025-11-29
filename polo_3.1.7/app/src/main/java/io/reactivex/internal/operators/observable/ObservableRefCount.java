package io.reactivex.internal.operators.observable;

import f.a.a0.e;
import f.a.b0.a.c;
import f.a.c0.a;
import f.a.m;
import f.a.r;
import f.a.s;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableRefCount<T> extends m<T> {

    /* renamed from: b  reason: collision with root package name */
    public final a<T> f14890b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14891c;

    /* renamed from: d  reason: collision with root package name */
    public final long f14892d;

    /* renamed from: e  reason: collision with root package name */
    public final TimeUnit f14893e;

    /* renamed from: f  reason: collision with root package name */
    public final s f14894f;

    /* renamed from: g  reason: collision with root package name */
    public RefConnection f14895g;

    /* loaded from: classes2.dex */
    public static final class RefConnection extends AtomicReference<b> implements Runnable, e<b> {
        public static final long serialVersionUID = -4552101107598366241L;
        public boolean connected;
        public boolean disconnectedEarly;
        public final ObservableRefCount<?> parent;
        public long subscriberCount;
        public b timer;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.e(this);
        }

        public void accept(b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
            synchronized (this.parent) {
                if (this.disconnectedEarly) {
                    ((c) this.parent.f14890b).a(bVar);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static final class RefCountObserver<T> extends AtomicBoolean implements r<T>, b {
        public static final long serialVersionUID = -7419642935409022375L;
        public final RefConnection connection;
        public final r<? super T> downstream;
        public final ObservableRefCount<T> parent;
        public b upstream;

        public RefCountObserver(r<? super T> rVar, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = rVar;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        @Override // f.a.y.b
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.a(this.connection);
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // f.a.r
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.d(this.connection);
                this.downstream.onComplete();
            }
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.d(this.connection);
                this.downstream.onError(th);
                return;
            }
            f.a.e0.a.b(th);
        }

        @Override // f.a.r
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // f.a.r
        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableRefCount(a<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    public void a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f14895g != null && this.f14895g == refConnection) {
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0 && refConnection.connected) {
                    if (this.f14892d == 0) {
                        e(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.timer = sequentialDisposable;
                    sequentialDisposable.replace(this.f14894f.a(refConnection, this.f14892d, this.f14893e));
                }
            }
        }
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f14895g;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f14895g = refConnection;
            }
            long j = refConnection.subscriberCount;
            if (j == 0 && refConnection.timer != null) {
                refConnection.timer.dispose();
            }
            long j2 = j + 1;
            refConnection.subscriberCount = j2;
            z = true;
            if (refConnection.connected || j2 != this.f14891c) {
                z = false;
            } else {
                refConnection.connected = true;
            }
        }
        this.f14890b.a((r) new RefCountObserver(rVar, this, refConnection));
        if (z) {
            this.f14890b.c(refConnection);
        }
    }

    public void c(RefConnection refConnection) {
        a<T> aVar = this.f14890b;
        if (aVar instanceof b) {
            ((b) aVar).dispose();
        } else if (aVar instanceof c) {
            ((c) aVar).a(refConnection.get());
        }
    }

    public void d(RefConnection refConnection) {
        synchronized (this) {
            if (this.f14890b instanceof f.a.b0.e.d.s) {
                if (this.f14895g != null && this.f14895g == refConnection) {
                    this.f14895g = null;
                    b(refConnection);
                }
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0) {
                    c(refConnection);
                }
            } else if (this.f14895g != null && this.f14895g == refConnection) {
                b(refConnection);
                long j2 = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j2;
                if (j2 == 0) {
                    this.f14895g = null;
                    c(refConnection);
                }
            }
        }
    }

    public void e(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f14895g) {
                this.f14895g = null;
                b bVar = refConnection.get();
                DisposableHelper.dispose(refConnection);
                if (this.f14890b instanceof b) {
                    ((b) this.f14890b).dispose();
                } else if (this.f14890b instanceof c) {
                    if (bVar == null) {
                        refConnection.disconnectedEarly = true;
                    } else {
                        ((c) this.f14890b).a(bVar);
                    }
                }
            }
        }
    }

    public ObservableRefCount(a<T> aVar, int i2, long j, TimeUnit timeUnit, s sVar) {
        this.f14890b = aVar;
        this.f14891c = i2;
        this.f14892d = j;
        this.f14893e = timeUnit;
        this.f14894f = sVar;
    }

    public void b(RefConnection refConnection) {
        b bVar = refConnection.timer;
        if (bVar != null) {
            bVar.dispose();
            refConnection.timer = null;
        }
    }
}
