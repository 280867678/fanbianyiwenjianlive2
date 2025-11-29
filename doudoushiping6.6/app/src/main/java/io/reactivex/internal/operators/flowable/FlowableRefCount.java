package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableRefCount<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC17764a<T> f56932b;

    /* renamed from: c */
    final int f56933c;

    /* renamed from: d */
    final long f56934d;

    /* renamed from: e */
    final TimeUnit f56935e;

    /* renamed from: f */
    final AbstractC17743ah f56936f;

    /* renamed from: g */
    RefConnection f56937g;

    public FlowableRefCount(AbstractC17764a<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, C17800b.m17019c());
    }

    public FlowableRefCount(AbstractC17764a<T> aVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        this.f56932b = aVar;
        this.f56933c = i;
        this.f56934d = j;
        this.f56935e = timeUnit;
        this.f56936f = ahVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f56937g;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f56937g = refConnection;
            }
            long j = refConnection.subscriberCount;
            if (j == 0 && refConnection.timer != null) {
                refConnection.timer.dispose();
            }
            long j2 = j + 1;
            refConnection.subscriberCount = j2;
            z = true;
            if (refConnection.connected || j2 != this.f56933c) {
                z = false;
            } else {
                refConnection.connected = true;
            }
        }
        this.f56932b.m16385a((AbstractC18541o) new RefCountSubscriber(cVar, this, refConnection));
        if (z) {
            this.f56932b.mo16848l((AbstractC17773g<? super AbstractC17789b>) refConnection);
        }
    }

    /* renamed from: a */
    void m16858a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f56937g != null) {
                long j = refConnection.subscriberCount - 1;
                refConnection.subscriberCount = j;
                if (j == 0 && refConnection.connected) {
                    if (this.f56934d == 0) {
                        m16856c(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.timer = sequentialDisposable;
                    sequentialDisposable.replace(this.f56936f.mo16609a(refConnection, this.f56934d, this.f56935e));
                }
            }
        }
    }

    /* renamed from: b */
    void m16857b(RefConnection refConnection) {
        synchronized (this) {
            if (this.f56937g != null) {
                this.f56937g = null;
                if (refConnection.timer != null) {
                    refConnection.timer.dispose();
                }
                if (this.f56932b instanceof AbstractC17789b) {
                    ((AbstractC17789b) this.f56932b).dispose();
                }
            }
        }
    }

    /* renamed from: c */
    void m16856c(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.subscriberCount == 0 && refConnection == this.f56937g) {
                this.f56937g = null;
                DisposableHelper.dispose(refConnection);
                if (this.f56932b instanceof AbstractC17789b) {
                    ((AbstractC17789b) this.f56932b).dispose();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class RefConnection extends AtomicReference<AbstractC17789b> implements AbstractC17773g<AbstractC17789b>, Runnable {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        final FlowableRefCount<?> parent;
        long subscriberCount;
        AbstractC17789b timer;

        RefConnection(FlowableRefCount<?> flowableRefCount) {
            this.parent = flowableRefCount;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.parent.m16856c(this);
        }

        public void accept(AbstractC17789b bVar) throws Exception {
            DisposableHelper.replace(this, bVar);
        }
    }

    /* loaded from: classes.dex */
    static final class RefCountSubscriber<T> extends AtomicBoolean implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -7419642935409022375L;
        final AbstractC20360c<? super T> actual;
        final RefConnection connection;
        final FlowableRefCount<T> parent;
        AbstractC20361d upstream;

        RefCountSubscriber(AbstractC20360c<? super T> cVar, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.actual = cVar;
            this.parent = flowableRefCount;
            this.connection = refConnection;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.parent.m16857b(this.connection);
                this.actual.onError(th);
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.parent.m16857b(this.connection);
                this.actual.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.upstream.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.upstream.cancel();
            if (compareAndSet(false, true)) {
                this.parent.m16858a(this.connection);
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.upstream, dVar)) {
                this.upstream = dVar;
                this.actual.onSubscribe(this);
            }
        }
    }
}
