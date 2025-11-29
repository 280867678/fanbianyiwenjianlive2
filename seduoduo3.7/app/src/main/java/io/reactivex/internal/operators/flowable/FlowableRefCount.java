package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableRefCount<T> extends Flowable<T> {

    /* renamed from: b */
    public final ConnectableFlowable<T> f36783b;

    /* renamed from: c */
    public final int f36784c;

    /* renamed from: d */
    public final long f36785d;

    /* renamed from: e */
    public final TimeUnit f36786e;

    /* renamed from: f */
    public final Scheduler f36787f;

    /* renamed from: g */
    public RefConnection f36788g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {

        /* renamed from: a */
        public final FlowableRefCount<?> f36789a;

        /* renamed from: b */
        public Disposable f36790b;

        /* renamed from: c */
        public long f36791c;

        /* renamed from: d */
        public boolean f36792d;

        /* renamed from: e */
        public boolean f36793e;

        public RefConnection(FlowableRefCount<?> flowableRefCount) {
            this.f36789a = flowableRefCount;
        }

        /* renamed from: a */
        public void accept(Disposable disposable) throws Exception {
            DisposableHelper.m5616a(this, disposable);
            synchronized (this.f36789a) {
                if (this.f36793e) {
                    ((ResettableConnectable) this.f36789a.f36783b).mo4982b(disposable);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f36789a.m5346c(this);
        }
    }

    /* loaded from: classes2.dex */
    static final class RefCountSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36794a;

        /* renamed from: b */
        public final FlowableRefCount<T> f36795b;

        /* renamed from: c */
        public final RefConnection f36796c;

        /* renamed from: d */
        public Subscription f36797d;

        public RefCountSubscriber(Subscriber<? super T> subscriber, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.f36794a = subscriber;
            this.f36795b = flowableRefCount;
            this.f36796c = refConnection;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36794a.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (compareAndSet(false, true)) {
                this.f36795b.m5347b(this.f36796c);
                this.f36794a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36797d.cancel();
            if (compareAndSet(false, true)) {
                this.f36795b.m5348a(this.f36796c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (compareAndSet(false, true)) {
                this.f36795b.m5347b(this.f36796c);
                this.f36794a.mo290a(th);
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36797d.mo287c(j);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36797d, subscription)) {
                this.f36797d = subscription;
                this.f36794a.mo289a((Subscription) this);
            }
        }
    }

    /* renamed from: a */
    public void m5348a(RefConnection refConnection) {
        synchronized (this) {
            if (this.f36788g != null && this.f36788g == refConnection) {
                long j = refConnection.f36791c - 1;
                refConnection.f36791c = j;
                if (j == 0 && refConnection.f36792d) {
                    if (this.f36785d == 0) {
                        m5346c(refConnection);
                        return;
                    }
                    SequentialDisposable sequentialDisposable = new SequentialDisposable();
                    refConnection.f36790b = sequentialDisposable;
                    sequentialDisposable.m5600a(this.f36787f.mo4750a(refConnection, this.f36785d, this.f36786e));
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.f36788g;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.f36788g = refConnection;
            }
            long j = refConnection.f36791c;
            if (j == 0 && refConnection.f36790b != null) {
                refConnection.f36790b.mo124a();
            }
            long j2 = j + 1;
            refConnection.f36791c = j2;
            z = true;
            if (refConnection.f36792d || j2 != this.f36784c) {
                z = false;
            } else {
                refConnection.f36792d = true;
            }
        }
        this.f36783b.m5745a((FlowableSubscriber) new RefCountSubscriber(subscriber, this, refConnection));
        if (z) {
            this.f36783b.mo5332a(refConnection);
        }
    }

    /* renamed from: c */
    public void m5346c(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.f36791c == 0 && refConnection == this.f36788g) {
                this.f36788g = null;
                Disposable disposable = refConnection.get();
                DisposableHelper.m5617a(refConnection);
                if (this.f36783b instanceof Disposable) {
                    ((Disposable) this.f36783b).mo124a();
                } else if (this.f36783b instanceof ResettableConnectable) {
                    if (disposable == null) {
                        refConnection.f36793e = true;
                    } else {
                        ((ResettableConnectable) this.f36783b).mo4982b(disposable);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m5347b(RefConnection refConnection) {
        synchronized (this) {
            if (this.f36788g != null && this.f36788g == refConnection) {
                this.f36788g = null;
                if (refConnection.f36790b != null) {
                    refConnection.f36790b.mo124a();
                }
            }
            long j = refConnection.f36791c - 1;
            refConnection.f36791c = j;
            if (j == 0) {
                if (this.f36783b instanceof Disposable) {
                    ((Disposable) this.f36783b).mo124a();
                } else if (this.f36783b instanceof ResettableConnectable) {
                    ((ResettableConnectable) this.f36783b).mo4982b(refConnection.get());
                }
            }
        }
    }
}
