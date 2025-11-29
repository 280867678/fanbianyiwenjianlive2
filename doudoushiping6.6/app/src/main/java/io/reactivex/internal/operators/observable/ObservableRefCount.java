package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p469d.AbstractC17786a;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ObservableRefCount<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final AbstractC17786a<T> f57891a;

    /* renamed from: b */
    final int f57892b;

    /* renamed from: c */
    final long f57893c;

    /* renamed from: d */
    final TimeUnit f57894d;

    /* renamed from: e */
    final AbstractC17743ah f57895e;

    /* renamed from: f */
    RefConnection f57896f;

    public ObservableRefCount(AbstractC17786a<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, C17800b.m17019c());
    }

    public ObservableRefCount(AbstractC17786a<T> aVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f57891a = aVar;
        this.f57892b = i;
        this.f57893c = j;
        this.f57894d = timeUnit;
        this.f57895e = ahVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f57896f;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f57896f = refConnection;
            }
            long j = refConnection.subscriberCount;
            if (j == 0 && refConnection.timer != null) {
                refConnection.timer.dispose();
            }
            long j2 = j + 1;
            refConnection.subscriberCount = j2;
            z = true;
            if (refConnection.connected || j2 != this.f57892b) {
                z = false;
            } else {
                refConnection.connected = true;
            }
        }
        this.f57891a.subscribe(new RefCountObserver(agVar, this, refConnection));
        if (z) {
            this.f57891a.mo16728k((AbstractC17773g<? super AbstractC17789b>) refConnection);
        }
    }

    /* renamed from: a */
    void m16739a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f57896f != null) {
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0 && refConnection.connected) {
                    if (this.f57893c == 0) {
                        m16737c(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.timer = sequentialDisposable;
                    sequentialDisposable.replace(this.f57895e.mo16609a(refConnection, this.f57893c, this.f57894d));
                }
            }
        }
    }

    /* renamed from: b */
    void m16738b(RefConnection refConnection) {
        synchronized (this) {
            if (this.f57896f != null) {
                this.f57896f = null;
                if (refConnection.timer != null) {
                    refConnection.timer.dispose();
                }
                if (this.f57891a instanceof AbstractC17789b) {
                    ((AbstractC17789b) this.f57891a).dispose();
                }
            }
        }
    }

    /* renamed from: c */
    void m16737c(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f57896f) {
                this.f57896f = null;
                DisposableHelper.dispose(refConnection);
                if (this.f57891a instanceof AbstractC17789b) {
                    ((AbstractC17789b) this.f57891a).dispose();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class RefConnection extends AtomicReference<AbstractC17789b> implements AbstractC17773g<AbstractC17789b>, Runnable {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        final ObservableRefCount<?> parent;
        long subscriberCount;
        AbstractC17789b timer;

        RefConnection(ObservableRefCount<?> observableRefCount) {
            this.parent = observableRefCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.m16737c(this);
        }

        public void accept(AbstractC17789b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
        }
    }

    /* loaded from: classes.dex */
    static final class RefCountObserver<T> extends AtomicBoolean implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -7419642935409022375L;
        final AbstractC17742ag<? super T> actual;
        final RefConnection connection;
        final ObservableRefCount<T> parent;
        AbstractC17789b upstream;

        RefCountObserver(AbstractC17742ag<? super T> agVar, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.actual = agVar;
            this.parent = observableRefCount;
            this.connection = refConnection;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.m16738b(this.connection);
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.m16738b(this.connection);
                this.actual.onComplete();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.parent.m16739a(this.connection);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.actual.onSubscribe(this);
            }
        }
    }
}
